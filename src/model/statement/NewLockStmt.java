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

public class NewLockStmt implements IStmt {
    private final String var;
    private static final Lock lock = new ReentrantLock();

    public NewLockStmt(String var) {
        this.var = var;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        lock.lock();
        try{
            MyILockTable lockTable=state.getLockTable();
            MyIDictionary <String, IValue> symTable=state.getSymTable();

            int freeLoc = lockTable.getFreeValue();
            lockTable.put(freeLoc, -1);

            if (symTable.isDefined(var) && symTable.lookup(var).getType().equals(new IntType())) {
                symTable.update(var, new IntValue(freeLoc));
            } else {
                throw new MyException("Variable not declared or not int!");
            }
        } finally {
            lock.unlock();
        }
        return null;

    }

    @Override
    public IStmt deepCopy() {
        return new NewLockStmt(var);
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        if (!typeEnv.lookup(var).equals(new IntType()))
            throw new MyException("NewLock: Variable is not int!");
        return typeEnv;
    }
    @Override
    public String toString(){
        return "newLock(" + var + ")";
    }
}
