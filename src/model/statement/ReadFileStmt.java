package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyIFileTable;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.expression.IExp;
import model.type.IType;
import model.type.IntType;
import model.type.StringType;
import model.value.IValue;
import model.value.IntValue;
import model.value.StringValue;
import java.io.BufferedReader;
import java.io.IOException;

public class ReadFileStmt implements IStmt {
    private final IExp exp;
    private final String varName;
    public ReadFileStmt(IExp exp, String varName) {
        this.exp = exp;
        this.varName = varName;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, IValue> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();
        if(!symTable.isDefined(varName)) throw new MyException("ReadFile: Variable " + varName + " is not defined");
        if(!(symTable.lookup(varName).getType() instanceof IntType)) throw new MyException("ReadFile: Variable " + varName + " is not an integer");
        IValue val=exp.eval(symTable,  heap);
        if(!(val.getType() instanceof StringType)) throw new MyException("ReadFile: Variable " + varName + " is not a string");
        StringValue fileName=(StringValue)val;
        MyIFileTable fileTable=state.getFileTable();
        if(!fileTable.isDefined(fileName)) throw new MyException("ReadFile: file not opened:  " + fileName);
        try {
            BufferedReader br = fileTable.lookup(fileName);
            String line = br.readLine();

            int result;
            if (line == null)
                result = 0;
            else
                result = Integer.parseInt(line);

            symTable.update(varName, new IntValue(result));

        } catch (IOException e) {
            throw new MyException("Error reading file: " + e.getMessage());
        }
        return null;
    }

    @Override
    public String toString() {
        return "readFile(" + exp.toString() + ", " + varName + ")";
    }

    @Override
    public IStmt deepCopy() {
        return new ReadFileStmt(exp.deepCopy(), varName);
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        IType varType = typeEnv.lookup(varName);
        if (!varType.equals(new IntType()))
            throw new MyException("readFile stmt error: target variable not int");

        IType fileType = exp.typecheck(typeEnv);
        if (!fileType.equals(new StringType()))
            throw new MyException("readFile stmt error: filename must be string");

        return typeEnv;
    }
}
