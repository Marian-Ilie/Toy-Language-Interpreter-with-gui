package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyIHeap;
import model.adt.MyIDictionary;
import model.expression.IExp;
import model.type.IType;
import model.value.IValue;
import model.value.RefValue;
import model.type.RefType;

public class WriteHeapStmt implements IStmt{
    private final String varName;
    private final IExp exp;

    public WriteHeapStmt(String varName, IExp exp) {
        this.varName = varName;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();

        if(!symTable.isDefined(varName))
            throw new MyException("WriteHeapStatement error: Variable " + varName + " is not defined");

        IValue varVal= symTable.lookup(varName);
        if(!(varVal instanceof RefValue))
            throw new MyException("WriteHeapStatement error: Variable " + varName + " is not a ref value");

        int addr = ((RefValue)varVal).getAddress();
        if(!heap.containsKey(addr))
            throw new MyException("WriteHeapStatement error: Variable " + varName + " does not exist in heap");

        IValue evaluated = exp.eval(symTable, heap);
        RefType refType = (RefType) varVal.getType();
        if(!evaluated.getType().equals(refType.getInner()))
            throw new MyException("WriteHeapStatement error: type of expression does not match heap location type");

        heap.update(addr, evaluated);
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new WriteHeapStmt(varName, exp.deepCopy());
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typeVar = typeEnv.lookup(varName);

        if (!(typeVar instanceof RefType refType))
            throw new MyException("wH stmt error: variable is not RefType");

        IType typeExp = exp.typecheck(typeEnv);

        if (!refType.getInner().equals(typeExp))
            throw new MyException("wH stmt error: inner type and expression type mismatch");

        return typeEnv;
    }

    @Override
    public String toString() {
        return "wH(" + varName + ", " + exp + ")";
    }
}
