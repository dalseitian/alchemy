package com.dalseitian.backtest.reinforcement_learning.generic;

import java.util.List;

/// Interface used to define an episodic environment
public interface RLEnvironment<State extends RLState,Action extends RLAction> {
    /// Initializes the environment for the start of an episode
    void initializeEpisode();

    /// Returns the current state of the environment
    State getState();

    /// Returns a list of all possible actions at the current state `getState()`
    List<Action> getActions();

    /// Returns a list of all possible actions at a given state
    List<Action> getActions(State state);

    /// Steps to the next state by taking an action
    /// @return Reward given by the environment
    float step(Action action);
}
