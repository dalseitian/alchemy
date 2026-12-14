package com.dalseitian.backtest.reinforcement_learning.generic;

import java.util.List;

/// Policy that will be followed by an agent
///
/// A policy decides which action to be taken based on the estimates of each action from some estimator
public interface RLPolicy<State extends RLState,Action extends RLAction> {
    Action pickAction(State state, List<RLEstimate<State,Action>> availableActions);
}
