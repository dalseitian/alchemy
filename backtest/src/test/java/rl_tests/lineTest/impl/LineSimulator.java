package rl_tests.lineTest.impl;

import com.dalseitian.backtest.reinforcement_learning.RLSimulator;

/// Helper simulator class that uses LineEnvironment and a given agent
public class LineSimulator extends RLSimulator<LineState,LineAction,LineAgent, LineLogger> {
    public LineSimulator(LineAgent agent) {
        super(new LineEnvironment(), agent, new LineLogger());
    }

    public LineSimulator(LineAgent agent, LineLogger logger) {
        super(new LineEnvironment(), agent, logger);
    }
}
