package com.dalseitian.backtest.reinforcement_learning.generic;

/// Carries all necessary information about the current state of an episodic environment for RL agents
public interface RLState<Environment extends RLEnvironment> {
    /// Returns true if it is the last state of the episode
    boolean isTerminal();
}
