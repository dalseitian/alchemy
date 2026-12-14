package rl_tests.nonlinear_state;

import com.dalseitian.backtest.reinforcement_learning.generic.RLLogger;
import rl_tests.nonlinear_state.impl.NLAction;
import rl_tests.nonlinear_state.impl.NLAgent;
import rl_tests.nonlinear_state.impl.NLState;

public class NLLogger implements RLLogger<NLState, NLAction> {
    public boolean logSteps = false;
    private final NLAgent agent;

    public NLLogger(NLAgent agent) {
        this.agent = agent;
    }

    private float reward = 0;
    @Override
    public void logStep(NLState state, NLAction actionTaken, float reward) {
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
