package view;

import model.statement.IStmt;

public class Example {
    private final String description;
    private final IStmt stmt;
    public Example(String description, IStmt stmt) {
        this.description = description;
        this.stmt = stmt;
    }
    public String getDescription() {
        return description;
    }
    public IStmt getStmt() {
        return stmt;
    }
    @Override
    public String toString() {
        return description;
    }
}
