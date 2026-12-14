package com.dalseitian.backtest.reinforcement_learning.generic;

import java.util.List;

/// Interface used to define an episodic environment
public interface RLEnvironment {
    /// Initializes the environment for the start of an episode
    void initializeEpisode();

    /// Returns the current state of the environment
    <T extends RLEnvironment> RLState<T> getState();

    /// Returns a list of all possible actions at the current state `getState()`
    <Environment extends RLEnvironment> List<RLAction<Environment>> getActions();

    /// Returns a list of all possible actions at a given state
    <Environment extends RLEnvironment> RLAction<Environment> getAction(RLState<Environment> state);

    /// Steps to the next state by taking an action
    /// @return Reward given by the environment
    <Environment extends RLEnvironment> float step(RLAction<Environment> action);
}
