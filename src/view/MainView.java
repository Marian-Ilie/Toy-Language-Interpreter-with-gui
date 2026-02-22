package view;

import controller.Controller;
import exception.MyException;
import model.PrgState;
import model.adt.*;
import model.expression.*;
import model.statement.*;
import model.type.*;
import model.value.*;
import repository.*;

import java.util.ArrayList;
import java.util.List;

public class MainView {

    public static void main(String[] args) {

        // Ex1_A3: 
        IStmt a3_ex = new CompStmt(
                new VarDeclStmt("varf", new StringType()),
                new CompStmt(
                        new AssignStmt("varf", new ValueExpression(new StringValue("test.in"))),
                        new CompStmt(
                                new OpenRFileStmt(new VariableExpression("varf")),
                                new CompStmt(
                                        new VarDeclStmt("varc", new IntType()),
                                        new CompStmt(
                                                new ReadFileStmt(new VariableExpression("varf"), "varc"),
                                                new CompStmt(
                                                        new PrintStmt(new VariableExpression("varc")),
                                                        new CompStmt(
                                                                new ReadFileStmt(new VariableExpression("varf"), "varc"),
                                                                new CompStmt(
                                                                        new PrintStmt(new VariableExpression("varc")),
                                                                        new CloseRFileStmt(new VariableExpression("varf"))
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );

        // Ex3_A3(Relational expression)
        IStmt a3_rel = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpression(new IntValue(5))),
                        new PrintStmt(new RelationalExpression(">", new VariableExpression("v"), new ValueExpression(new IntValue(3))))
                )
        );

        // Ex1: int v; v=2; print(v)
        IStmt a2_ex1 = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpression(new IntValue(2))),
                        new PrintStmt(new VariableExpression("v"))
                )
        );

        // Ex2: 
        IStmt a2_ex2 = new CompStmt(
                new VarDeclStmt("a", new IntType()),
                new CompStmt(
                        new AssignStmt("a",
                                new ArithmeticalExpression('+',
                                        new ValueExpression(new IntValue(2)),
                                        new ArithmeticalExpression('*',
                                                new ValueExpression(new IntValue(3)),
                                                new ValueExpression(new IntValue(5)))
                                )
                        ),
                        new CompStmt(
                                new VarDeclStmt("b", new IntType()),
                                new CompStmt(
                                        new AssignStmt("b",
                                                new ArithmeticalExpression('+',
                                                        new ArithmeticalExpression('-',
                                                                new VariableExpression("a"),
                                                                new ArithmeticalExpression('/',
                                                                        new ValueExpression(new IntValue(4)),
                                                                        new ValueExpression(new IntValue(2)))
                                                        ),
                                                        new ValueExpression(new IntValue(7))
                                                )
                                        ),
                                        new PrintStmt(new VariableExpression("b"))
                                )
                        )
                )
        );

        // Ex3: bool a; a=false; int v; if(a) v=2 else v=3; print(v)
        IStmt a2_ex3 = new CompStmt(
                new VarDeclStmt("a", new BoolType()),
                new CompStmt(
                        new AssignStmt("a", new ValueExpression(new BoolValue(false))),
                        new CompStmt(
                                new VarDeclStmt("v", new IntType()),
                                new CompStmt(
                                        new IfStmt(
                                                new VariableExpression("a"),
                                                new AssignStmt("v", new ValueExpression(new IntValue(2))),
                                                new AssignStmt("v", new ValueExpression(new IntValue(3)))
                                        ),
                                        new PrintStmt(new VariableExpression("v"))
                                )
                        )
                )
        );

        // A4_ex1: Ref int v; new(v,20); Ref Ref int a; new(a,v); print(v); print(a)
        IStmt a4_ex1 = new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExpression(new IntValue(20))),
                        new CompStmt(
                                new VarDeclStmt("a", new RefType(new RefType(new IntType()))),
                                new CompStmt(
                                        new NewStmt("a", new VariableExpression("v")),
                                        new CompStmt(
                                                new PrintStmt(new VariableExpression("v")),
                                                new PrintStmt(new VariableExpression("a"))
                                        )
                                )
                        )
                )
        );

        // A4_ex2: Ref int v; new(v,20); Ref Ref int a; new(a,v); print(rH(v)); print(rH(rH(a))+5)
        IStmt a4_ex2 = new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExpression(new IntValue(20))),
                        new CompStmt(
                                new VarDeclStmt("a", new RefType(new RefType(new IntType()))),
                                new CompStmt(
                                        new NewStmt("a", new VariableExpression("v")),
                                        new CompStmt(
                                                new PrintStmt(new ReadHeapExpression(new VariableExpression("v"))),
                                                new PrintStmt(new ArithmeticalExpression('+',
                                                        new ReadHeapExpression(new ReadHeapExpression(new VariableExpression("a"))),
                                                        new ValueExpression(new IntValue(5))
                                                ))
                                        )
                                )
                        )
                )
        );

        // A4_ex3: Ref int v; new(v,20); print(rH(v)); wH(v,30); print(rH(v)+5)
        IStmt a4_ex3 = new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExpression(new IntValue(20))),
                        new CompStmt(
                                new PrintStmt(new ReadHeapExpression(new VariableExpression("v"))),
                                new CompStmt(
                                        new WriteHeapStmt("v", new ValueExpression(new IntValue(30))),
                                        new PrintStmt(new ArithmeticalExpression('+', new ReadHeapExpression(new VariableExpression("v")), new ValueExpression(new IntValue(5))))
                                )
                        )
                )
        );

        // A4_ex4(GC): Ref int v; new(v,20); Ref Ref int a; new(a,v); new(v,30); print(rH(rH(a)))
        IStmt a4_ex4 = new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExpression(new IntValue(20))),
                        new CompStmt(
                                new VarDeclStmt("a", new RefType(new RefType(new IntType()))),
                                new CompStmt(
                                        new NewStmt("a", new VariableExpression("v")),
                                        new CompStmt(
                                                new NewStmt("v", new ValueExpression(new IntValue(30))),
                                                new PrintStmt(new ReadHeapExpression(new ReadHeapExpression(new VariableExpression("a"))))
                                        )
                                )
                        )
                )
        );

        // A4_ex5(While): int v; v=4; while(v>0) { print(v); v=v-1; } print(v)
        IStmt a4_ex5 = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpression(new IntValue(4))),
                        new CompStmt(
                                new WhileStmt(new RelationalExpression(">", new VariableExpression("v"), new ValueExpression(new IntValue(0))),
                                        new CompStmt(
                                                new PrintStmt(new VariableExpression("v")),
                                                new AssignStmt("v", new ArithmeticalExpression('-', new VariableExpression("v"), new ValueExpression(new IntValue(1))))
                                        )
                                ),
                                new PrintStmt(new VariableExpression("v"))
                        )
                )
        );

        // A5_ex: int v; Ref int a; v=10; new(a, 22);||fork(wH(a,30); v=32; print(v); print(rH(a)));|| print(v); print(rH(a))
        IStmt a5_ex = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new VarDeclStmt("a", new RefType(new IntType())),
                        new CompStmt(
                                //v=10
                                new AssignStmt("v", new ValueExpression(new IntValue(10))),
                                new CompStmt(
                                        //new(a,22)
                                        new NewStmt("a", new ValueExpression(new IntValue(22))),
                                        new CompStmt(
                                                //fork(...)
                                                new ForkStmt(
                                                        new CompStmt(
                                                                new WriteHeapStmt("a", new ValueExpression(new IntValue(30))),
                                                                new CompStmt(
                                                                        new AssignStmt("v", new ValueExpression(new IntValue(32))),
                                                                        new CompStmt(
                                                                                new PrintStmt(new VariableExpression("v")),
                                                                                new PrintStmt(new ReadHeapExpression(new VariableExpression("a")))
                                                                        )
                                                                )
                                                        )
                                                ),
                                                //prints in main thread:
                                                new CompStmt(
                                                        new PrintStmt(new VariableExpression("v")),
                                                        new PrintStmt(new ReadHeapExpression(new VariableExpression("a")))
                                                )
                                        )
                                )

                        )
                )
        );

        Controller c1 = createController(a3_ex, "logA3_1.txt");
        Controller c2 = createController(a3_rel, "logA3_2.txt");
        Controller c3 = createController(a2_ex1, "logA2_1.txt");
        Controller c4 = createController(a2_ex2, "logA2_2.txt");
        Controller c5 = createController(a2_ex3, "logA2_3.txt");
        Controller c6 = createController(a4_ex1, "logA4_1.txt");
        Controller c7 = createController(a4_ex2, "logA4_2.txt");
        Controller c8 = createController(a4_ex3, "logA4_3.txt");
        Controller c9 = createController(a4_ex4, "logA4_4.txt");
        Controller c10 = createController(a4_ex5, "logA4_5.txt");
        Controller c11 = createController(a5_ex, "logA5.txt");

        TextMenu menu = new TextMenu();
        menu.addCommand(new ExitCommand("0", "Exit"));

        if(c1!=null) menu.addCommand(new RunExample("1", "A3 Exemplu (test.in)", c1));
        if(c2!=null) menu.addCommand(new RunExample("2", "A3 Exemplu Relational expression", c2));
        if(c3!=null) menu.addCommand(new RunExample("3", "A2 Exemplu1", c3));
        if(c4!=null) menu.addCommand(new RunExample("4", "A2 Exemplu2", c4));
        if(c5!=null) menu.addCommand(new RunExample("5", "A2 Exemplu3", c5));
        if(c6!=null) menu.addCommand(new RunExample("6", "A4 Exemplu1 - heap allocation", c6));
        if(c7!=null) menu.addCommand(new RunExample("7", "A4 Exemplu2 - rh", c7));
        if(c8!=null) menu.addCommand(new RunExample("8", "A4 Exemplu3 - wh", c8));
        if(c9!=null) menu.addCommand(new RunExample("9", "A4 Exemplu4 - gc", c9));
        if(c10!=null) menu.addCommand(new RunExample("10", "A4 Exemplu5 - while stmt", c10));
        if(c11!=null) menu.addCommand(new RunExample("11", "A5 exemplu", c11));

        menu.showMenu();
    }

    private static Controller createController(IStmt stmt, String logFile) {
        MyIDictionary<String, IType> typeEnv = new MyDictionary<>();
        try {
            stmt.typecheck(typeEnv);
            System.out.println("TypeCheck OK: Program Running...");

            MyIStack<IStmt> exeStack = new MyStack<>();
            MyIDictionary<String, IValue> symTable = new MyDictionary<>();
            MyIList<IValue> out = new MyList<>();
            MyIFileTable fileTable = new MyFileTable();
            MyIHeap heap = new MyHeap();

            MyILockTable lockTable = new MyLockTable();

            PrgState prg = new PrgState(exeStack, symTable, out, stmt, fileTable, heap, lockTable);

            List<PrgState> list = new ArrayList<>();
            list.add(prg);

            IRepository repo = new Repository(list, logFile);
            return new Controller(repo);
        } catch (MyException e){
            System.out.println("TypeCheck error detected in program: " + e.getMessage());
            return null;
        }
    }
}
