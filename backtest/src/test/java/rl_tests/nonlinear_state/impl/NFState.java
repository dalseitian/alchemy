package rl_tests.nonlinear_state.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLState;

/// A record that describes a state in `NFEnvironment`
public record NFState(
        float position, boolean terminal
) implements RLState {

    @Override
    public boolean isTerminal() {
        return terminal;
    }
}
