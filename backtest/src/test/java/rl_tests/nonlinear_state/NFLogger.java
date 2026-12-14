package rl_tests.nonlinear_state;

import com.dalseitian.backtest.reinforcement_learning.generic.RLLogger;
import rl_tests.nonlinear_state.impl.NFAction;
import rl_tests.nonlinear_state.impl.NFAgent;
import rl_tests.nonlinear_state.impl.NFState;

/// Utility class for troubleshooting and benchmarking purposes
public class NFLogger implements RLLogger<NFState, NFAction> {
    public boolean logSteps = false;
    private final NFAgent agent;

    public NFLogger(NFAgent agent) {
        this.agent = agent;
    }

    private float reward = 0;
    @Override
    public void logStep(NFState state, NFAction actionTaken, float reward) {
        this.reward += reward;

        if (logSteps) {
            //System.out.println("State: "+state+"  Action: "+actionTaken + "  Reward: "+reward);
            System.out.println(agent.getEstimator());
        }
    }

    @Override
    public void logEpisodeEnd() {
        System.out.println("Episode End, Total reward: "+reward);
        reward = 0;
    }
}
