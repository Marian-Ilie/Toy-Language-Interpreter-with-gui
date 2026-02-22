package model.statement;

import exception.MyException;
import model.PrgState;
import model.adt.MyIDictionary;
import model.expression.IExp;
import model.expression.RelationalExpression;
import model.expression.VariableExpression;
import model.type.IntType;
import model.type.IType;

public class ForStmt implements IStmt {

    private final String var;
    private final IExp exp1;
    private final IExp exp2;
    private final IExp exp3;
    private final IStmt stmt;

    public ForStmt(String var, IExp exp1, IExp exp2, IExp exp3, IStmt stmt) {
        this.var = var;
        this.exp1 = exp1;
        this.exp2 = exp2;
        this.exp3 = exp3;
        this.stmt = stmt;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        IStmt converted = new CompStmt(
                new VarDeclStmt(var, new IntType()),
                new CompStmt(
                        new AssignStmt(var, exp1),
                        new WhileStmt(
                                new RelationalExpression("<", new VariableExpression(var), exp2),
                                new CompStmt(stmt, new AssignStmt(var, exp3))
                        )
                )
        );

        state.getExeStack().push(converted);
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new ForStmt(var, exp1.deepCopy(), exp2.deepCopy(), exp3.deepCopy(), stmt.deepCopy());
    }

    @Override
    public MyIDictionary<String, IType> typecheck(MyIDictionary<String, IType> typeEnv) throws MyException {
        typeEnv.put(var, new IntType());
        IType t1 = exp1.typecheck(typeEnv);
        IType t2 = exp2.typecheck(typeEnv);
        IType t3 = exp3.typecheck(typeEnv);

        if (t1.equals(new IntType()) && t2.equals(new IntType()) && t3.equals(new IntType())) {
            stmt.typecheck(typeEnv.deepCopy());
            return typeEnv;
        } else {
            throw new MyException("For statement: all expressions must be of type int!");
        }

    }

    @Override
    public String toString() {
        return "for(" + var + "=" + exp1 + "; " + var + "<" + exp2 + "; " + var + "=" + exp3 + ") {" + stmt + "}";
    }

}
