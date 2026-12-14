package com.dalseitian.backtest.reinforcement_learning.generic;

public class RLEstimate<State extends RLState, Action extends RLAction> {
    public final State state;
    public final Action action;
    public final float value;

    public RLEstimate(State state, Action action, float value) {
        this.state = state;
        this.action = action;
        this.value = value;
    }
}
