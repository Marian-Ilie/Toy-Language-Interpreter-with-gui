package model.expression;

import exception.ExpressionException;
import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.value.IValue;
import model.type.IType;

public interface IExp {
    IValue eval(MyIDictionary<String, IValue> table, MyIHeap heap) throws ExpressionException, MyException;
    IExp deepCopy();
    IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException;
}
