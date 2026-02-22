package model.expression;

import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.type.IType;
import model.value.IValue;

public class VariableExpression implements IExp{
    private final String id;
    public VariableExpression(String id) {
        this.id = id;
    }
    public IValue eval(MyIDictionary<String, IValue> table, MyIHeap heap) throws MyException {
        if (!table.isDefined(id))
            throw new MyException("Variable " + id + " is not defined.");
        return table.lookup(id);
    }

    @Override
    public IExp deepCopy() {
        return new VariableExpression(id);
    }

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        return typeEnv.lookup(id);
    }

    @Override
    public String toString() {
        return  id;
    }
}
