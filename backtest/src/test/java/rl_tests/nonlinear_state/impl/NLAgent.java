package rl_tests.nonlinear_state.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLAgent;
import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimator;
import com.dalseitian.backtest.reinforcement_learning.generic.RLPolicy;

public class NLAgent extends RLAgent<NLState,NLAction> {
    public NLAgent(RLPolicy<NLState, NLAction> policy, RLEstimator<NLState, NLAction> estimator) {
        super(policy, estimator);
    }

    public void setPolicy(RLPolicy<NLState, NLAction> policy) {
        this.policy = policy;
    }

    public RLEstimator<NLState, NLAction> getEstimator() {
        return estimator;
    }
}
