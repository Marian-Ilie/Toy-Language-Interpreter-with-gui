package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyIHeap;
import model.expression.IExp;
import model.type.BoolType;
import model.type.IType;
import model.value.BoolValue;
import model.value.IValue;
import model.adt.MyIDictionary;
import model.adt.MyIStack;

public class IfStmt implements IStmt {
    private final IExp exp;
    private final IStmt thenS;
    private final IStmt elseS;

    public IfStmt(IExp exp, IStmt thenS, IStmt elseS) {
        this.exp = exp;
        this.thenS = thenS;
        this.elseS = elseS;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();
        IValue val = exp.eval(symTable, heap);
        if (!(val instanceof BoolValue)) throw new MyException("Invalid expression");
        boolean b = ((BoolValue) val).getVal();
        MyIStack<IStmt> stack = state.getExeStack();
        if (b) stack.push(thenS);
        else stack.push(elseS);
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new IfStmt(exp.deepCopy(), thenS.deepCopy(), elseS.deepCopy());
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType condType = exp.typecheck(typeEnv);

        if (!condType.equals(new BoolType()))
            throw new MyException("IF stmt error: condition not boolean");

        thenS.typecheck(typeEnv.deepCopy());
        elseS.typecheck(typeEnv.deepCopy());

        return typeEnv;

}

    @Override
    public String toString() {
        return "if(" + exp.toString() + "){" + thenS.toString() + "}else{" + elseS.toString() + "}";
    }
}
