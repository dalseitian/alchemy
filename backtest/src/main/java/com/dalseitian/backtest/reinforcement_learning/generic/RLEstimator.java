package com.dalseitian.backtest.reinforcement_learning.generic;

import java.util.List;

public interface RLEstimator<State extends RLState, Action extends RLAction> {
    List<RLEstimate<State,Action>> estimate(State state, List<Action> availableActions);
    void learn(State state, Action action, float reward);
}
