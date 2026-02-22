package repository;

import model.PrgState;
import java.util.List;
import exception.MyException;

public interface IRepository {
    List<PrgState> getProgramList();
    void setProgramList(List<PrgState> newList);
    void logPrgStateExec(PrgState prgState) throws MyException;
}
