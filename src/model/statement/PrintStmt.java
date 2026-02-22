package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyIList;
import model.adt.MyIDictionary;
import model.expression.IExp;
import model.type.IType;
import model.value.IValue;
import model.adt.MyIHeap;

public class PrintStmt implements IStmt{
    private final IExp exp;
    public PrintStmt(IExp exp) {
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIList<IValue> out = state.getOut();
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();
        IValue value =exp.eval(symTable, heap);
        out.add(value);
        return null;

    }

    @Override
    public IStmt deepCopy() {
        return new PrintStmt(exp.deepCopy());
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        exp.typecheck(typeEnv);
        return typeEnv;
    }

    @Override
    public String toString() {
        return "print(" + exp.toString() + ");";
    }
}
