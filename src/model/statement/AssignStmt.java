package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyIDictionary;
import model.expression.IExp;
import model.type.IType;
import model.value.IValue;
import model.adt.MyIHeap;

public class AssignStmt implements IStmt {
    private final String id;
    private final IExp exp;

    public AssignStmt(String id, IExp exp) {
        this.id = id;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();

        if (!symTable.isDefined(id))
            throw new MyException("Variable '" + id + "' not declared.");

        MyIHeap heap = state.getHeap();
        IValue val = exp.eval(symTable, heap);
        IValue existingVal = symTable.lookup(id);

        if (!val.getType().equals(existingVal.getType()))
            throw new MyException("Type mismatch: cannot assign " + val.getType() + " to " + existingVal.getType());

        symTable.put(id, val);
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new AssignStmt(this.id, this.exp.deepCopy());
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType typeVar = typeEnv.lookup(id);
        IType typeExp = exp.typecheck(typeEnv);

        if (typeVar.equals(typeExp))
            return typeEnv;
        else
            throw new MyException("Assignment stmt error: right hand side and left hand side have different types ");
    }

    @Override
    public String toString() {
        return id + " = " + exp.toString()+ " ;";
    }
}
