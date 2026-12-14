package com.dalseitian.backtest.reinforcement_learning;

import com.dalseitian.backtest.reinforcement_learning.exceptions.InvalidRLActionTaken;
import com.dalseitian.backtest.reinforcement_learning.generic.*;

import java.util.List;

/// A helper class for running a single episode
public class RLSimulator<
        State extends RLState,
        Action extends RLAction,
        Agent extends RLAgent<State,Action>,
        Logger extends RLLogger<State,Action>
        > {

    private final Agent agent;
    private final RLEnvironment<State,Action> environment;
    private final Logger logger;

    public RLSimulator(RLEnvironment<State,Action> environment, Agent agent, Logger logger) {
        this.environment = environment;
        this.agent = agent;
        this.logger = logger;
    }

    public RLSimulator(RLEnvironment<State,Action> environment, Agent agent) {
        this(environment, agent, null);
    }

    /// Runs the simulation until the episode reaches to a terminal state
    public void runEpisode() {
        environment.initializeEpisode();

        State state = environment.getState();
        List<Action> actions;
        do {
            actions = environment.getActions();

            Action actionTaken = agent.pickAction(state, actions);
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
