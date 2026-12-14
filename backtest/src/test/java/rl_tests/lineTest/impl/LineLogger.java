package rl_tests.lineTest.impl;

import com.dalseitian.backtest.reinforcement_learning.generic.RLLogger;
import com.github.sh0nk.matplotlib4j.Plot;
import com.github.sh0nk.matplotlib4j.PythonExecutionException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/// A utility class for debugging and benchmarking purposes
public class LineLogger implements RLLogger<LineState,LineAction> {
    private int steps = 0;
    private float reward = 0;
    private final List<Float> rewards = new LinkedList<>();
    @Override
    public void logStep(LineState state, LineAction actionTaken, float reward) {
        this.reward += reward;
        steps++;

        if (!logSteps) return;
        //System.out.println("State: "+state+"  Action: " + actionTaken + " Reward: " + reward);
    }

    public boolean logSteps = false;

    @Override
    public void logEpisodeEnd() {
        //System.out.println("Episode End "+reward);

        rewards.add(reward);
        steps = 0;
        reward = 0;
    }

    public void showChart() {
        Plot plot = Plot.create();
        plot.plot().add(rewards);
        try {
            plot.show();
        } catch (IOException | PythonExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
