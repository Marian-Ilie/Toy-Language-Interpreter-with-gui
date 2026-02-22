package model.expression;

import exception.ExpressionException;
import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.type.BoolType;
import model.type.IType;
import model.type.IntType;
import model.value.IValue;
import model.value.BoolValue;

public class LogicalExpression implements IExp {
    private final IExp left;
    private final IExp right;
    private final char operator;

    public LogicalExpression(char operator, IExp left, IExp right) {
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> table, MyIHeap heap) throws MyException {
        IValue exp1 = left.eval(table, heap);
        IValue exp2 = right.eval(table, heap);
        if(!exp1.getType().equals(new BoolType())) throw new ExpressionException("LHS operator is not a boolean");
        if(!exp2.getType().equals(new BoolType())) throw new ExpressionException("RHS operator is not a boolean");
        boolean b1 = ((BoolValue)exp1).getVal();
        boolean b2 = ((BoolValue)exp2).getVal();

        return switch (operator) {
            case '&' -> new BoolValue(b1 && b2);
            case '|' -> new BoolValue(b1 || b2);
            default -> throw new ExpressionException("Invalid logical operator " + operator);
        };

    }

    @Override
    public IExp deepCopy() {
        return new LogicalExpression(operator, left.deepCopy(), right.deepCopy());
    }

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typ1, typ2;
        typ1=left.typecheck(typeEnv);
        typ2=right.typecheck(typeEnv);

        if(typ1.equals(new BoolType()))  {
            if(typ2.equals(new BoolType())) {
                return new BoolType();
            }
            else
                throw new ExpressionException("Logical expressions error: Second operand is not a boolean");
        }
        else
            throw new ExpressionException("Logical expressions error: First operand is not a boolean");

    }

    @Override
    public String toString() {
        return "LogicalExpression{" +
                "left=" + left.toString() +
                ", right=" + right.toString() +
                ", op=" + operator +
                '}';
    }
}


