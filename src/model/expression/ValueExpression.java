package model.expression;

import exception.ExpressionException;
import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.type.IType;
import model.value.IValue;

public class ValueExpression implements IExp{
    private final IValue val;
    public ValueExpression(IValue val) {
        this.val = val;
    }
    public IValue eval(MyIDictionary<String, IValue> table, MyIHeap heap) throws ExpressionException {
        return val;
    }

    @Override
    public IExp deepCopy() {
        return new ValueExpression(val);
    }

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        return val.getType();
    }

    @Override
    public String toString() {
        return val.toString();
    }
}
