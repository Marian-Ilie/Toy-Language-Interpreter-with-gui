package model.value;

import model.type.IType;
import model.type.IntType;

public class IntValue implements IValue {
    private final int val;
    public IntValue(int v) {
        this.val = v;
    }

    @Override
    public IType getType() {
        return new IntType();
    }

    public int getVal() {
        return val;
    }

    @Override
    public String toString() {
        return Integer.toString(val);
    }

    @Override
    public boolean equals(Object another) {
        if(!(another instanceof IntValue))
            return false;
        return ((IntValue) another).getVal() == this.val;
    }
}
