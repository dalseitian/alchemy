package rl_tests.nonlinear_state;

import com.dalseitian.backtest.reinforcement_learning.RLSimulator;
import com.dalseitian.backtest.reinforcement_learning.policy.EGreedyPolicy;
import rl_tests.nonlinear_state.impl.*;

public class NonLinearMain {
    public static void main(String[] args) {
        NLEnvironment env = new NLEnvironment();
        NLAgent agent = new NLAgent(new EGreedyPolicy<>(.1f), new NLLinearEstimator());
        NLLogger logger = new NLLogger(agent);
        RLSimulator<NLState,NLAction,NLAgent,NLLogger> simulator = new RLSimulator<>(env,agent,logger);

        for (int i=0;i<10;i++)
            simulator.runEpisode();

        logger.logSteps = true;
        System.out.println("Test");
        agent.setPolicy(new EGreedyPolicy<>(0));
        simulator.runEpisode();
        System.out.println("Done");
    }
}
