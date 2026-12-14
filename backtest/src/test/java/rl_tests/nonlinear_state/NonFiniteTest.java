package rl_tests.nonlinear_state;

import com.dalseitian.backtest.reinforcement_learning.RLSimulator;
import com.dalseitian.backtest.reinforcement_learning.policy.EGreedyPolicy;
import rl_tests.nonlinear_state.impl.*;

/// A test with an environment that doesn't have finite amounts of states.
/// Many regular RL algorithms fail with this one.
///
/// I have observed that the below example learns and converges to a reasonable policy.
public class NonFiniteTest {
    public static void main(String[] args) {
        NFEnvironment env = new NFEnvironment();
        NFAgent agent = new NFAgent(new EGreedyPolicy<>(.1f), new NFLinearEstimator());
        NFLogger logger = new NFLogger(agent);
        RLSimulator<NFState, NFAction, NFAgent, NFLogger> simulator = new RLSimulator<>(env,agent,logger);

        for (int i=0;i<10;i++)
            simulator.runEpisode();

        logger.logSteps = true;
        System.out.println("Test");
        agent.setPolicy(new EGreedyPolicy<>(0));
        simulator.runEpisode();
        System.out.println("Done");
    }
}
