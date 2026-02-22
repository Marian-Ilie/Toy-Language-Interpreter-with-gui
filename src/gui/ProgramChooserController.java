package gui;

import controller.Controller;
import exception.MyException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import model.PrgState;
import repository.IRepository;
import repository.Repository;
import model.statement.*;
import model.expression.*;
import model.type.*;
import model.value.*;
import model.adt.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProgramChooserController {

    @FXML
    private ListView<String> programsListView;

    @FXML
    private Button displayButton;

    private List<Controller> controllers = new ArrayList<>();

    @FXML
    public void initialize() {
        controllers = getAllExamples();

        ObservableList<String> strList = FXCollections.observableArrayList();
        for(Controller c : controllers) {
            try {
                strList.add(c.getRepository().getProgramList().get(0).getOriginalProgram().toString());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        programsListView.setItems(strList);
        programsListView.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.SINGLE);
    }

    @FXML
    private void displayProgram(ActionEvent actionEvent) {
        int index = programsListView.getSelectionModel().getSelectedIndex();
        if (index < 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error encountered!");
            alert.setContentText("No program selected!");
            alert.showAndWait();
            return;
        }

        Controller selectedController = controllers.get(index);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ProgramExecutor.fxml"));
            Parent root = loader.load();

            ProgramExecutorController executorController = loader.getController();
            executorController.setController(selectedController);

            Stage stage = new Stage();
            stage.setTitle("Program Executor");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Controller> getAllExamples() {
        List<Controller> allControllers = new ArrayList<>();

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
        allControllers.add(buildController(a3_ex, "log1.txt"));

        // Ex3_A3(Relational expression)
        IStmt a3_rel = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpression(new IntValue(5))),
                        new PrintStmt(new RelationalExpression(">", new VariableExpression("v"), new ValueExpression(new IntValue(3))))
                )
        );
        allControllers.add(buildController(a3_rel, "log2.txt"));

        // Ex1: int v; v=2; print(v)
        IStmt a2_ex1 = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpression(new IntValue(2))),
                        new PrintStmt(new VariableExpression("v"))
                )
        );
        allControllers.add(buildController(a2_ex1, "log3.txt"));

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
        allControllers.add(buildController(a2_ex2, "log4.txt"));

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
        allControllers.add(buildController(a2_ex3, "log5.txt"));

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
        allControllers.add(buildController(a4_ex1, "log6.txt"));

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
        allControllers.add(buildController(a4_ex2, "log7.txt"));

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
        allControllers.add(buildController(a4_ex3, "log8.txt"));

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
        allControllers.add(buildController(a4_ex4, "log9.txt"));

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
        allControllers.add(buildController(a4_ex5, "log10.txt"));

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
        allControllers.add(buildController(a5_ex, "log11.txt"));

        IStmt exFor = new CompStmt(new VarDeclStmt("a", new RefType(new IntType())),
                new CompStmt(new NewStmt("a", new ValueExpression(new IntValue(20))),
                        new CompStmt(new ForStmt("v",
                                new ValueExpression(new IntValue(0)),
                                new ValueExpression(new IntValue(3)),
                                new ArithmeticalExpression('+', new VariableExpression("v"), new ValueExpression(new IntValue(1))),
                                new ForkStmt(new CompStmt(new PrintStmt(new VariableExpression("v")),
                                        new AssignStmt("v", new ArithmeticalExpression('*', new VariableExpression("v"), new ReadHeapExpression(new VariableExpression("a"))))))
                        ),
                                new PrintStmt(new ReadHeapExpression(new VariableExpression("a"))))
                ));
        allControllers.add(buildController(exFor, "log_exam_for.txt"));

        IStmt exLock = new CompStmt(new VarDeclStmt("v1", new RefType(new IntType())),
                new CompStmt(new VarDeclStmt("v2", new RefType(new IntType())),
                        new CompStmt(new VarDeclStmt("x", new IntType()),
                                new CompStmt(new VarDeclStmt("q", new IntType()),
                                        new CompStmt(new NewStmt("v1", new ValueExpression(new IntValue(20))),
                                                new CompStmt(new NewStmt("v2", new ValueExpression(new IntValue(30))),
                                                        new CompStmt(new NewLockStmt("x"),
                                                                new CompStmt(
                                                                        new ForkStmt(
                                                                                new CompStmt(
                                                                                        new ForkStmt(
                                                                                                new CompStmt(new LockStmt("x"),
                                                                                                        new CompStmt(new WriteHeapStmt("v1", new ArithmeticalExpression('-', new ReadHeapExpression(new VariableExpression("v1")), new ValueExpression(new IntValue(1)))),
                                                                                                                new UnlockStmt("x")))
                                                                                        ),
                                                                                        new CompStmt(new LockStmt("x"),
                                                                                                new CompStmt(new WriteHeapStmt("v1", new ArithmeticalExpression('*', new ReadHeapExpression(new VariableExpression("v1")), new ValueExpression(new IntValue(10)))),
                                                                                                        new UnlockStmt("x")))
                                                                                )
                                                                        ),
                                                                        new CompStmt(new NewLockStmt("q"),
                                                                                new CompStmt(
                                                                                        new ForkStmt(
                                                                                                new CompStmt(
                                                                                                        new ForkStmt(
                                                                                                                new CompStmt(new LockStmt("q"),
                                                                                                                        new CompStmt(new WriteHeapStmt("v2", new ArithmeticalExpression('+', new ReadHeapExpression(new VariableExpression("v2")), new ValueExpression(new IntValue(5)))),
                                                                                                                                new UnlockStmt("q")))
                                                                                                        ),
                                                                                                        new CompStmt(new LockStmt("q"),
                                                                                                                new CompStmt(new WriteHeapStmt("v2", new ArithmeticalExpression('*', new ReadHeapExpression(new VariableExpression("v2")), new ValueExpression(new IntValue(10)))),
                                                                                                                        new UnlockStmt("q")))
                                                                                                )
                                                                                        ),
                                                                                        new CompStmt(new NopStmt(),
                                                                                                new CompStmt(new NopStmt(),
                                                                                                        new CompStmt(new NopStmt(),
                                                                                                                new CompStmt(new NopStmt(),
                                                                                                                        new CompStmt(new LockStmt("x"),
                                                                                                                                new CompStmt(new PrintStmt(new ReadHeapExpression(new VariableExpression("v1"))),
                                                                                                                                        new CompStmt(new UnlockStmt("x"),
                                                                                                                                                new CompStmt(new LockStmt("q"),
                                                                                                                                                        new CompStmt(new PrintStmt(new ReadHeapExpression(new VariableExpression("v2"))),
                                                                                                                                                                new UnlockStmt("q"))))))))))
                                                                                ))
                                                                )
                                                        )))))));
        allControllers.add(buildController(exLock, "log_exam_lock.txt"));

        return allControllers;
    }

    private Controller buildController(IStmt statement, String logFile) {

        try {
            MyIDictionary<String, IType> typeEnv = new MyDictionary<>();
            statement.typecheck(typeEnv);
        } catch (MyException e) {
            System.out.println("TypeCheck Error for " + logFile + ": " + e.getMessage());
        }
        PrgState prgState = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), statement, new MyFileTable(), new MyHeap(), new MyLockTable());
        List<PrgState> myPrgList = new ArrayList<>();
        myPrgList.add(prgState);
        IRepository repo = new Repository(myPrgList, logFile);

        return new Controller(repo);
    }
}