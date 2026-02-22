package gui;

import controller.Controller;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.PrgState;
import model.value.IValue;
import model.adt.MyILockTable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProgramExecutorController {

    private Controller controller;

    @FXML
    private TextField numberOfPrgStatesTextField;

    @FXML
    private TableView<Map.Entry<Integer, IValue>> heapTableView;
    @FXML
    private TableColumn<Map.Entry<Integer, IValue>, Integer> addressColumn;
    @FXML
    private TableColumn<Map.Entry<Integer, IValue>, String> valueColumn;

    @FXML
    private ListView<String> outputListView;

    @FXML
    private ListView<String> fileTableListView;

    @FXML
    private ListView<Integer> prgStateListIdListView;

    @FXML
    private TableView<Map.Entry<String, IValue>> symbolTableView;
    @FXML
    private TableColumn<Map.Entry<String, IValue>, String> variableNameColumn;
    @FXML
    private TableColumn<Map.Entry<String, IValue>, String> variableValueColumn;

    @FXML
    private ListView<String> exeStackListView;

    @FXML
    private TableView<Map.Entry<Integer, Integer>> lockTableView;
    @FXML
    private TableColumn<Map.Entry<Integer, Integer>, Integer> lockLocationColumn;
    @FXML
    private TableColumn<Map.Entry<Integer, Integer>, Integer> lockValueColumn;

    @FXML
    private Button runOneStepButton;

    public void setController(Controller controller) {
        this.controller = controller;
        populateAll();
    }

    @FXML
    public void initialize() {
        addressColumn.setCellValueFactory(p -> new SimpleIntegerProperty(p.getValue().getKey()).asObject());
        valueColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getValue().toString()));

        variableNameColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getKey()));
        variableValueColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getValue().toString()));

        lockLocationColumn.setCellValueFactory(p -> new SimpleIntegerProperty(p.getValue().getKey()).asObject());
        lockValueColumn.setCellValueFactory(p -> new SimpleIntegerProperty(p.getValue().getValue()).asObject());

        prgStateListIdListView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        prgStateListIdListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                populateSymTableAndExeStack(newValue);
            }
        });
    }

    @FXML
    public void runOneStep() {
        if (controller == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "No program selected!");
            alert.show();
            return;
        }

        try {
            List<PrgState> prgList = controller.removeCompletedPrg(controller.getRepository().getProgramList());

            if (prgList.size() > 0) {
                controller.oneStepForAllPrg(prgList);
                populateAll();
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Program finished!");
                alert.show();
                controller.getRepository().setProgramList(controller.removeCompletedPrg(controller.getRepository().getProgramList()));
                populateAll();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage());
            alert.show();
        }
    }

    private void populateAll() {
        List<PrgState> prgStates = controller.getRepository().getProgramList();
        numberOfPrgStatesTextField.setText(String.valueOf(prgStates.size()));

        populatePrgStateIdentifiers(prgStates);

        if (!prgStates.isEmpty()) {
            PrgState firstState = prgStates.get(0);
            populateHeap(firstState);
            populateFileTable(firstState);
            populateOutput(firstState);
            populateLockTable(firstState);

            if (prgStateListIdListView.getSelectionModel().getSelectedItem() == null) {
                prgStateListIdListView.getSelectionModel().selectFirst();
            }
            populateSymTableAndExeStack(prgStateListIdListView.getSelectionModel().getSelectedItem());
        }
    }

    private void populatePrgStateIdentifiers(List<PrgState> prgStates) {
        List<Integer> ids = prgStates.stream().map(PrgState::getId).collect(Collectors.toList());
        prgStateListIdListView.setItems(FXCollections.observableList(ids));
        prgStateListIdListView.refresh();
    }

    private void populateHeap(PrgState state) {
        Map<Integer, IValue> heapContent = state.getHeap().getContent();
        List<Map.Entry<Integer, IValue>> heapList = new ArrayList<>(heapContent.entrySet());
        heapTableView.setItems(FXCollections.observableList(heapList));
        heapTableView.refresh();
    }

    private void populateFileTable(PrgState state) {
        List<String> files = new ArrayList<>();
        Map<?, ?> fileMap = state.getFileTable().getContent();
        for (Object key : fileMap.keySet()) {
            files.add(key.toString());
        }
        fileTableListView.setItems(FXCollections.observableList(files));
    }

    private void populateOutput(PrgState state) {
        List<String> output = state.getOut().getAll().stream()
                .map(Object::toString)
                .collect(Collectors.toList());
        outputListView.setItems(FXCollections.observableList(output));
    }

    private void populateSymTableAndExeStack(Integer id) {
        PrgState selectedState = null;
        for (PrgState state : controller.getRepository().getProgramList()) {
            if (state.getId() == id) {
                selectedState = state;
                break;
            }
        }

        if (selectedState != null) {
            Map<String, IValue> symTable = selectedState.getSymTable().getContent();
            List<Map.Entry<String, IValue>> symList = new ArrayList<>(symTable.entrySet());
            symbolTableView.setItems(FXCollections.observableList(symList));
            symbolTableView.refresh();

            List<String> exeStackList = new ArrayList<>();
            try {
                exeStackList.add(selectedState.getExeStack().toString());
            } catch (Exception e) {
                exeStackList.add("Error fetching stack");
            }
            exeStackListView.setItems(FXCollections.observableList(exeStackList));
        }
    }
    private void populateLockTable(PrgState state) {
        MyILockTable lockTable = state.getLockTable();
        List<Map.Entry<Integer, Integer>> lockList = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : lockTable.getContent().entrySet()) {
            lockList.add(entry);
        }
        lockTableView.setItems(FXCollections.observableList(lockList));
        lockTableView.refresh();
    }
}