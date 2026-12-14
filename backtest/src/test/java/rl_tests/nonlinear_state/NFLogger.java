package rl_tests.nonlinear_state;

import com.dalseitian.backtest.reinforcement_learning.generic.RLLogger;
import com.github.sh0nk.matplotlib4j.Plot;
import com.github.sh0nk.matplotlib4j.PythonExecutionException;
import rl_tests.nonlinear_state.impl.NFAction;
import rl_tests.nonlinear_state.impl.NFAgent;
import rl_tests.nonlinear_state.impl.NFState;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

/// Utility class for troubleshooting and benchmarking purposes
public class NFLogger implements RLLogger<NFState, NFAction> {

    private final List<Float> rewards = new LinkedList<>();

    private float reward = 0;
    @Override
    public void logStep(NFState state, NFAction actionTaken, float reward) {
        this.reward += reward;
    }

    @Override
    public void logEpisodeEnd() {
        rewards.add(reward);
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
