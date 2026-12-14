package rl_tests.lineTest.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLLogger;

/// A utility class for debugging and benchmarking purposes
public class LineLogger implements RLLogger<LineState,LineAction> {
    private int steps = 0;
    private float reward = 0;
    @Override
    public void logStep(LineState state, LineAction actionTaken, float reward) {
        this.reward += reward;
        steps++;

        if (!logSteps) return;
        System.out.println("State: "+state+"  Action: " + actionTaken + " Reward: " + reward);
    }

    public boolean logSteps = false;

    @Override
    public void logEpisodeEnd() {
        System.out.println("Episode End "+reward);

        steps = 0;
        reward = 0;
    }
}
