package model.expression;

import exception.ExpressionException;
import exception.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.type.BoolType;
import model.type.IType;
import model.value.BoolValue;
import model.value.IValue;
import model.value.IntValue;
import model.type.IntType;

public class RelationalExpression implements IExp {
    private final String operator;
    private final IExp left;
    private final IExp right;
    public RelationalExpression(String operator, IExp left, IExp right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> table, MyIHeap heap) throws ExpressionException, MyException {
        IValue v1 = left.eval(table, heap);
        IValue v2 = right.eval(table, heap);

        if (!(v1.getType() instanceof IntType) || !(v2.getType() instanceof IntType))
            throw new ExpressionException("Relational operands must be integers.");

        int n1 = ((IntValue) v1).getVal();
        int n2 = ((IntValue) v2).getVal();

        return switch (operator) {
            case "<"  -> new BoolValue(n1 < n2);
            case "<=" -> new BoolValue(n1 <= n2);
            case "==" -> new BoolValue(n1 == n2);
            case "!=" -> new BoolValue(n1 != n2);
            case ">"  -> new BoolValue(n1 > n2);
            case ">=" -> new BoolValue(n1 >= n2);
            default -> throw new ExpressionException("Invalid relational operator: " + operator);
        };
    }

    @Override
    public String toString() {
        return left + " " + operator + " " + right;
    }

    @Override
    public IExp deepCopy() {
        return new RelationalExpression(operator, left.deepCopy(), right.deepCopy());
    }

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typ1, typ2;
        typ1 = left.typecheck(typeEnv);
        typ2 = right.typecheck(typeEnv);

        if(typ1.equals(new IntType())){
            if(typ2.equals(new IntType())){
                return new BoolType();
            }
            else
                throw new ExpressionException("Relational expressions error: Second operand is not an integer.");
        }
        else
            throw new ExpressionException("Relational expressions error: First operand is not an integer.");

    }

}
