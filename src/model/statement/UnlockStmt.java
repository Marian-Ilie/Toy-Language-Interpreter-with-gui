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

public class UnlockStmt implements IStmt{

    private final String var;
    private static final Lock lock = new ReentrantLock();

    public UnlockStmt(String var) {
        this.var = var;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        lock.lock();
        try{
            MyIDictionary<String, IValue> symTable = state.getSymTable();
            MyILockTable lockTable = state.getLockTable();

            if(!symTable.isDefined(var)) throw new MyException("UNLOCK ERROR: Variable " + var + " is not defined");
            int foundIndex = ((IntValue) symTable.lookup(var)).getVal();

            if(!lockTable.contains(foundIndex)) throw new MyException("UNLOCK ERROR: Index " + foundIndex + " is not found");

            if(lockTable.get(foundIndex)== state.getId()){
                lockTable.update(foundIndex, -1);
            }

        }
        finally{
            lock.unlock();
        }
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new UnlockStmt(var);
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        if (!typeEnv.lookup(var).equals(new IntType())) throw new MyException("Unlock: Var not int!");
        return typeEnv;
    }
    @Override
    public String toString() { return "unlock(" + var + ")"; }
}
