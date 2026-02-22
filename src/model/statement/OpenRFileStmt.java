package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyIDictionary;
import model.adt.MyIFileTable;
import model.adt.MyIHeap;
import model.expression.IExp;
import model.type.IType;
import model.type.StringType;
import model.value.IValue;
import model.value.StringValue;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class OpenRFileStmt implements IStmt{
    private final IExp exp;
    public OpenRFileStmt(IExp exp) {this.exp = exp;}

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIHeap heap = state.getHeap();
        IValue val=exp.eval(state.getSymTable(), heap);
        if(!(val.getType() instanceof StringType)) throw new MyException("OpenRFile Error");
        StringValue fileName=(StringValue)val;
        MyIFileTable fileTable=state.getFileTable();

        if(fileTable.isDefined(fileName)) throw new MyException("File already opened: "+fileName.getVal());

        try{
            BufferedReader br=new BufferedReader(new FileReader(fileName.getVal()));
            fileTable.put(fileName, br);
        }catch(IOException e){
            throw new MyException("OpenRFile Error: could not open file: "+fileName.getVal());
        }
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new OpenRFileStmt(exp.deepCopy());
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType t = exp.typecheck(typeEnv);
        if (!t.equals(new StringType()))
            throw new MyException("openRFile stmt error: filename must be string");
        return typeEnv;
    }

    @Override
    public String toString() {
        return "openRFile(" + exp.toString() + ")";
    }
}
