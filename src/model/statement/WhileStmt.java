package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyIStack;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.expression.IExp;
import model.type.IType;
import model.value.IValue;
import model.value.BoolValue;
import model.type.BoolType;

public class WhileStmt implements IStmt {
    private final IExp exp;
    private final IStmt stmt;

    public WhileStmt(IExp exp, IStmt stmt) {
        this.exp = exp;
        this.stmt = stmt;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIStack<IStmt> stk = state.getExeStack();
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();
        IValue v = exp.eval(symTable, heap);
        if(!(v.getType() instanceof BoolType))
            throw new MyException("WhileStatement error: condition of WHILE is not a boolean.");

        boolean condition = ((BoolValue) v).getVal();
        if(condition){
            stk.push(this.deepCopy());
            stk.push(this.stmt);
        }

        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new WhileStmt(exp.deepCopy(), stmt.deepCopy());
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType condType = exp.typecheck(typeEnv);

        if (!condType.equals(new BoolType()))
            throw new MyException("WHILE: condition not boolean");

        stmt.typecheck(typeEnv.deepCopy());

        return typeEnv;
    }

    @Override
    public String toString() {
        return "while(" + exp + ") " + stmt;
    }

}
