package com.ajay.agent.history;

import java.util.ArrayList;
import java.util.List;

public class HistoryManager {

    private static final HistoryManager INSTANCE = new HistoryManager();

    private final List<ExecutionHistory> history = new ArrayList<>();

    private HistoryManager() {
    }

    public static HistoryManager getInstance() {
        return INSTANCE;
    }

    public void save(ExecutionHistory executionHistory) {
        history.add(executionHistory);
    }

    public ExecutionHistory getLastExecution() {

        if (history.isEmpty()) {
            return null;
        }

        return history.get(history.size() - 1);
    }

    public List<ExecutionHistory> getAllExecutions() {
        return history;
    }
}