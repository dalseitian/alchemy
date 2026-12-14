package rl_tests.lineTest.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLAgent;
import com.dalseitian.backtest.reinforcement_learning.generic.RLEstimator;
import com.dalseitian.backtest.reinforcement_learning.generic.RLPolicy;

/// Agent that navigates the `LineEnvironment`
public class LineAgent extends RLAgent<LineState, LineAction> {
    public LineAgent(RLPolicy<LineState, LineAction> policy, RLEstimator<LineState, LineAction> estimator) {
        super(policy, estimator);
    }

    public void setPolicy(RLPolicy<LineState, LineAction> policy) {
        this.policy = policy;
    }
}
