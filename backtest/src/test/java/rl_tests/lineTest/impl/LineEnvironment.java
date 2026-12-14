package rl_tests.lineTest.impl;

import java.util.List;

import com.dalseitian.backtest.reinforcement_learning.generic.RLEnvironment;

/// A test environment of which the goal is to reach to either -10, or 10, every other action has -1 reward
public class LineEnvironment implements RLEnvironment<LineState,LineAction> {
    private int position = 0;
    @Override
    public void initializeEpisode() {
        position = 0;
    }

    @Override
    public LineState getState() {
        return new LineState(position, position >= 10 || position<=-10);
    }

    @Override
    public List<LineAction> getActions() {
        return List.of(LineAction.Left,LineAction.Right);
    }

    @Override
    public List<LineAction> getActions(LineState state) {
        return getActions();
    }

    @Override
    public float step(LineAction action) {
        switch (action) {
            case LineAction.Left:
                position--;
                break;
            case LineAction.Right:
                position++;
                break;
        }
        if (position<10) return -1;
        return 9;
    }
}
