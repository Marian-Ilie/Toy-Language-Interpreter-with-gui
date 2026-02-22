package model.expression;

import exception.ExpressionException;
import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.type.IType;
import model.type.IntType;
import model.value.IntValue;
import model.value.IValue;

public class ArithmeticalExpression implements IExp {
    private final IExp left;
    private final IExp right;
    private final char operator;

    public ArithmeticalExpression(char operator, IExp left, IExp right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }
    @Override
    public IValue eval(MyIDictionary<String, IValue> table, MyIHeap heap) throws MyException {
        IValue val1, val2;
        val1 = left.eval(table, heap);
        val2 = right.eval(table, heap);
        if(!val1.getType().equals(new IntType())) throw new ExpressionException("LHS operator is not an integer");
        if(!val2.getType().equals(new IntType())) throw new ExpressionException("RHS operator is not an integer");

        int n1=((IntValue)val1).getVal();
        int n2=((IntValue)val2).getVal();
        return switch (operator) {
            case '+' -> new IntValue(n1 + n2);
            case '-' -> new IntValue(n1 - n2);
            case '*' -> new IntValue(n1 * n2);
            case '/' -> {
                if (n2 == 0)
                    throw new ExpressionException("Division by zero.");
                yield new IntValue(n1 / n2);
            }
            default -> throw new ExpressionException("Invalid arithmetic operator" + operator);
        };
    }

    @Override
    public IExp deepCopy() {
        return new ArithmeticalExpression(operator, left.deepCopy(), right.deepCopy());
    }

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
       IType typ1, typ2;
       typ1 = left.typecheck(typeEnv);
       typ2 = right.typecheck(typeEnv);

       if(typ1.equals(new IntType())) {
           if(typ2.equals(new IntType())) {
               return new IntType();
           }
           else
               throw new ExpressionException("Arithmetical expressions error: Second operand is not an integer");
       }
       else
           throw new ExpressionException("Arithmetical expressions error: First operand is not an integer");

    }

    @Override
    public String toString() {
        return left.toString() + " " + operator + " " + right.toString() ;
    }

}
