package rl_tests.lineTest.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLState;

/// The record that describes the state of `LineEnvironment`
public record LineState
        (
    int position,
    boolean terminal
            ) implements RLState {

    @Override
    public boolean isTerminal() {
        return terminal;
    }
}
