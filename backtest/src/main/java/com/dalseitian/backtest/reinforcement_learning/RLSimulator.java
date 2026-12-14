package com.dalseitian.backtest.reinforcement_learning;

import com.dalseitian.backtest.reinforcement_learning.exceptions.InvalidRLActionTaken;
import com.dalseitian.backtest.reinforcement_learning.generic.*;

import java.util.List;

/// A helper class for running a single episode
public class RLSimulator<
        Environment extends RLEnvironment,
        Agent extends RLAgent<Environment>,
        Logger extends RLLogger<Environment>
        > {

    private final Agent agent;
    private final Environment environment;
    private final Logger logger;

    public RLSimulator(Environment environment, Agent agent, Logger logger) {
        this.environment = environment;
        this.agent = agent;
        this.logger = logger;
    }

    public RLSimulator(Environment environment, Agent agent) {
        this(environment, agent, null);
    }

    public void RunEpisode() {
        environment.initializeEpisode();

        RLState<Environment> state = environment.getState();
        List<RLAction<Environment>> actions;
        do {
            actions = environment.getActions();

            RLAction<Environment> actionTaken = agent.pickAction(state, actions);
            if (!actions.contains(actionTaken))
                throw InvalidRLActionTaken.Throw(actionTaken, actions);

            float reward = environment.step(actionTaken);
            agent.reward(state, actionTaken, reward);

            if (logger!=null) logger.logStep(state, actionTaken, reward);
            state = environment.getState();
        }
        while (!state.isTerminal());
        if (logger!=null) logger.logEpisodeEnd();
    }
}
