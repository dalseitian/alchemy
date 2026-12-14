package rl_tests.lineTest.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLState;

public class LineState implements RLState {
    public int position = 0;
    private final boolean terminal;

    public LineState(int pos, boolean terminal) {
        this.position = pos;
        this.terminal = terminal;
    }

    @Override
    public boolean isTerminal() {
        return terminal;
    }
}
