package model.value;

import model.type.BoolType;
import model.type.IType;

public class BoolValue implements IValue {
    private final boolean val;
    public BoolValue(boolean val) {
        this.val = val;
    }

    @Override
    public IType getType() {
        return new BoolType();
    }

    public boolean getVal() {
        return val;
    }

    @Override
    public String toString() {
        return Boolean.toString(val);
    }

    @Override
    public boolean equals(Object another) {
        if(!(another instanceof BoolValue))
            return false;
        return ((BoolValue) another).getVal() == this.val;
    }
}
