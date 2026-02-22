package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyIHeap;
import model.adt.MyIDictionary;
import model.expression.IExp;
import model.type.IType;
import model.value.IValue;
import model.value.RefValue;
import model.type.RefType;

public class NewStmt implements IStmt{
    private final String varName;
    private final IExp exp;

    public NewStmt(String varName, IExp exp) {
        this.varName = varName;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();

        if(!symTable.isDefined(varName))
            throw new MyException("NewStatement error: Variable " + varName + " is not defined");
        IValue varValue =symTable.lookup(varName);
        if(!(varValue.getType() instanceof RefType))
            throw new MyException("NewStatement error: Variable " + varName + " is not a ref type");

        IValue evaluated = exp.eval(symTable, heap);
        RefType varRefType = (RefType) varValue.getType();
        if(!evaluated.getType().equals(varRefType.getInner()))
            throw new MyException("NewStatement error: type mismatch between evaluated expression and location type");

        int addr=heap.allocate(evaluated);
        RefValue newRef=new RefValue(addr, varRefType.getInner());
        symTable.update(varName, newRef);
        return null;

    }

    @Override
    public IStmt deepCopy() {
        return new NewStmt(varName, exp.deepCopy());
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typeVar = typeEnv.lookup(varName);
        IType typeExp = exp.typecheck(typeEnv);

        if (typeVar.equals(new RefType(typeExp)))
            return typeEnv;
        else
            throw new MyException("NEW stmt error: right hand side and left hand side have different types ");
    }

    @Override
    public String toString() {
        return "new(" + varName + ", " + exp + ")";
    }
}
