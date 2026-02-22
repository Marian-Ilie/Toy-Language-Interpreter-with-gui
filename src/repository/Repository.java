package repository;

import exception.MyException;
import model.PrgState;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Repository implements IRepository {
    private List<PrgState> programStatesList;
    private final String logFilePath;

    public Repository(List<PrgState> programStatesList, String logFilePath) {
        this.programStatesList = programStatesList;
        this.logFilePath = logFilePath;
    }

    @Override
    public List<PrgState> getProgramList() {
        return programStatesList;
    }

    @Override
    public void setProgramList(List<PrgState> newList) {
        this.programStatesList = newList;
    }

    @Override
    public void logPrgStateExec(PrgState prgState) throws MyException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFilePath, true))) {
            writer.write(prgState.toString());
            writer.newLine();
            writer.newLine();
        } catch (IOException e) {
            throw new MyException("Error writing to log file: " + e.getMessage());
        }

    }
}
