package model.value;

import model.type.IType;
import model.type.StringType;

public class StringValue implements IValue {
    private final String val;
    public StringValue(String v) {
        this.val = v;
    }
    public String getVal() {
        return val;
    }

    @Override
    public IType getType() {
        return new StringType();
    }

    @Override
    public boolean equals(Object another){
        if (!(another instanceof StringValue))
            return false;
        return this.val.equals(((StringValue) another).getVal());
    }

    @Override
    public String toString() {
        return val;
    }

}
