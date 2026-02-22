package model.expression;

import exception.ExpressionException;
import exception.MyException;
import model.adt.MyIHeap;
import model.adt.MyIDictionary;
import model.type.IType;
import model.type.RefType;
import model.value.IValue;
import model.value.RefValue;

public class ReadHeapExpression implements IExp {
    private final IExp exp;

    public ReadHeapExpression(IExp e) {
        this.exp = e;
    }

    @Override
    public IValue eval(MyIDictionary<String, IValue> table, MyIHeap heap) throws ExpressionException, MyException {
        IValue value = exp.eval(table, heap);
        if(!(value instanceof RefValue))
            throw new MyException("RH error: expression is not a ref value");
        int address = ((RefValue)value).getAddress();
        if(!heap.containsKey(address))
            throw new MyException("RH error: address "+address+" not found in the heap");
        return heap.get(address);
    }

    @Override
    public IExp deepCopy() {
        return new ReadHeapExpression(exp.deepCopy()) ;
    }

    @Override
    public IType typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typ=exp.typecheck(typeEnv);
        if(typ instanceof RefType){
            RefType refT=(RefType)typ;
            return refT.getInner();
        }
        else
            throw new MyException("RH error: the rH argument is not a ref type");
    }

    @Override
    public String toString() {
        return "rH(" + exp + ")";
    }
}
