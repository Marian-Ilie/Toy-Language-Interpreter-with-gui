package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyILockTable;
import model.adt.MyIDictionary;
import model.type.IType;
import model.type.IntType;
import model.value.IntValue;
import model.value.IValue;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockStmt implements IStmt {

    private final String var;
    private static final Lock lock = new ReentrantLock();

    public LockStmt(String var) {
        this.var = var;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        lock.lock();
        try{
            MyIDictionary<String, IValue> symTable = state.getSymTable();
            MyILockTable lockTable = state.getLockTable();

            if(!symTable.isDefined(var)) throw new MyException("LOCKTABLE ERROR: Variable " + var + " is not defined");
            IValue val = symTable.lookup(var);

            if(!val.getType().equals(new IntType())) throw new MyException("LOCKTABLE ERROR: Variable " + var + " is not a int");

            int foundIndex = ((IntValue) val).getVal();

            if(!lockTable.contains(foundIndex))
                throw new MyException("LOCKTABLE ERROR: Index " + foundIndex + " not found");

            if (lockTable.get(foundIndex) == -1) {
                lockTable.update(foundIndex, state.getId());
            } else {
                state.getExeStack().push(this);
            }
        } finally {
            lock.unlock();
        }
        return null;

    }

    @Override
    public IStmt deepCopy() {
        return new LockStmt(var);
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        if (!typeEnv.lookup(var).equals(new IntType())) throw new MyException("Lock: Var not int!");
        return typeEnv;
    }
    @Override
    public String toString() { return "lock(" + var + ")"; }
}
