package rl_tests.lineTest;
import rl_tests.lineTest.impl.*;
import com.dalseitian.backtest.reinforcement_learning.policy.EGreedyPolicy;
import rl_tests.lineTest.impl.alg.SARSA;

public class LineTestMain {
    public static void main(String[] args) {
        LineAgent agent = new LineAgent(new EGreedyPolicy<>(.1f),new SARSA());
        LineLogger logger = new LineLogger();

        LineSimulator sim = new LineSimulator(agent,logger);

        for (int i=0;i<10_000;i++)
            sim.runEpisode();

        agent.setPolicy(new EGreedyPolicy<>(0));
        System.out.println("Test run");
        sim.runEpisode();
        System.out.println("Finished");
    }
}
