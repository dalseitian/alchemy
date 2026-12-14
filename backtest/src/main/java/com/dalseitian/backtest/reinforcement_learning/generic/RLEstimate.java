package com.dalseitian.backtest.reinforcement_learning.generic;

/// A record that holds an estimated reward of an action if it were to be taken at a given state
public record RLEstimate<State extends RLState, Action extends RLAction>
    (
        State state,
        Action action,
        float value
    ) {
}
