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
import java.io.IOException;

public class CloseRFileStmt implements IStmt {
    private final IExp exp;
    public CloseRFileStmt(IExp exp) {this.exp = exp;}

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIHeap heap = state.getHeap();
        IValue val =exp.eval(state.getSymTable(), heap);

        if(!(val.getType() instanceof StringType)) throw new MyException("Wrong type of expression");

        StringValue fileName = (StringValue) val;
        MyIFileTable fileTable = state.getFileTable();

        if(!fileTable.isDefined(fileName)) throw new MyException("CloseRFile: file not opened: "+fileName.getVal());

        try{
            BufferedReader br=fileTable.lookup(fileName);
            br.close();
            fileTable.remove(fileName);
        }catch(IOException e){
            throw new MyException("Error closing the file: "+e.getMessage());
        }
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new CloseRFileStmt(exp.deepCopy());
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType fileType = exp.typecheck(typeEnv);
        if (!fileType.equals(new StringType()))
            throw new MyException("closeRFile stmt error: filename must be string");
        return typeEnv;
    }

    @Override
    public String toString() {
        return "closeRFile(" + exp.toString() + ")";
    }
}
