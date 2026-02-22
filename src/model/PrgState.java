package model;

import exception.MyException;
import exception.StatementException;
import model.adt.*;
import model.statement.IStmt;
import model.value.IValue;

public class PrgState {
    private final MyIStack<IStmt> exeStack;
    private final MyIDictionary<String, IValue> symTable;
    private final MyIList<IValue> out;
    private final MyIFileTable fileTable;
    private final IStmt originalProgram;
    private MyIHeap heap;
    private final MyILockTable lockTable;
    private static int lastId = 0;
    private final int id;

    private static synchronized int getNewId() {
        lastId++;
        return lastId;
    }

    public PrgState(MyIStack<IStmt> stk, MyIDictionary<String, IValue> table, MyIList<IValue> ot, IStmt prg, MyIFileTable ft, MyIHeap h, MyILockTable lt) {
        this.exeStack = stk;
        this.symTable = table;
        this.out = ot;
        this.fileTable = ft;
        this.heap = h;
        this.lockTable=lt;
        this.originalProgram = prg.deepCopy();
        this.exeStack.push(prg);
        this.id=getNewId();
    }
    public int getId() {return id;}

    public MyIList<IValue> getOut() {
        return out;
    }

    public MyIDictionary<String, IValue> getSymTable() {
        return symTable;
    }

    public MyIStack<IStmt> getExeStack() {
        return exeStack;
    }

    public IStmt getOriginalProgram() {
        return originalProgram;
    }

    public MyIFileTable getFileTable() {return fileTable;}

    public MyIHeap getHeap() {
        return heap;
    }

    public void setHeap(MyIHeap h) {
        heap = h;
    }

    public MyILockTable getLockTable() {return lockTable;}

    public boolean isNotCompleted(){
        if(exeStack.isEmpty())
            return false;
        else
            return true;
    }

    public PrgState oneStep() throws MyException {
        if (exeStack.isEmpty()) throw new StatementException("Execution stack is empty.");
        IStmt currentStmt = exeStack.pop();
        return currentStmt.execute(this);
    }

    @Override
    public String toString() {
        return  "PrgState id="+ id + "\n" +
                "ExeStack:\n" + exeStack.toString() + "\n" +
                "SymTable:\n" + symTable.toString() + "\n" +
                "Output:\n" + out.toString() + "\n" +
                "FileTable:\n" + fileTable.toString() + "\n" +
                "Heap:\n" + heap.toString() + "\n"+
                "LockTable:\n" + lockTable.toString() + "\n" +
                "--------------------------------------\n";
    }

}
