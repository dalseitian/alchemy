package com.dalseitian.backtest.reinforcement_learning.generic;

import java.util.List;

/// An agent that can navigate through and process the rewards within an episodic environment
public class RLAgent<State extends RLState, Action extends RLAction> {
    protected RLPolicy<State,Action> policy;
    protected final RLEstimator<State,Action> estimator;

    public RLAgent(RLPolicy<State,Action> policy, RLEstimator<State,Action> estimator) {
        this.policy = policy;
        this.estimator = estimator;
    }

    /// Picks an action from the given `availableActions` based on its estimates and policy
    public Action pickAction(State state, List<Action> availableActions) {
        List<RLEstimate<State,Action>> estimates = estimator.estimate(state, availableActions);
        return policy.pickAction(state,estimates);
    }

    /// Adjusts the estimates to process the reward
    public void reward(State state, Action actionTaken, float reward) {
        estimator.learn(state, actionTaken, reward);
    }
}
