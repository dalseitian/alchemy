package rl_tests.nonlinear_state.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLState;

public record NLState(
        float position, boolean terminal
) implements RLState {

    @Override
    public boolean isTerminal() {
        return terminal;
    }
}
