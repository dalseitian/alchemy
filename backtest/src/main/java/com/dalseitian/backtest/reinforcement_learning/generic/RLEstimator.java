package com.dalseitian.backtest.reinforcement_learning.generic;

import java.util.List;

/// Base interface of action value estimators.
/// An estimator takes a list of all possible actions and returns a list of their estimates if they were to be taken
/// at a given step.
///
/// An estimate is the expected reward from taking that action in a given step.
public interface RLEstimator<State extends RLState, Action extends RLAction> {
    List<RLEstimate<State,Action>> estimate(State state, List<Action> availableActions);
    void learn(State state, Action action, float reward);
}
