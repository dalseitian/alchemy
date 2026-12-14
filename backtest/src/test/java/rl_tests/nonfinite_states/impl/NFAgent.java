package rl_tests.nonfinite_states.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLAgent;
import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimator;
import com.dalseitian.backtest.reinforcement_learning.generic.RLPolicy;

/// The agent that navigates the `NFEnvironment`
public class NFAgent extends RLAgent<NFState, NFAction> {
    public NFAgent(RLPolicy<NFState, NFAction> policy, RLEstimator<NFState, NFAction> estimator) {
        super(policy, estimator);
    }

    public void setPolicy(RLPolicy<NFState, NFAction> policy) {
        this.policy = policy;
    }

    public RLEstimator<NFState, NFAction> getEstimator() {
        return estimator;
    }
}
