package com.dalseitian.backtest.reinforcement_learning.generic;

/// The base interface that can be used to write custom loggers for episodic environments
public interface RLLogger<State extends RLState, Action extends RLAction> {
    /// Invoked every step after an agent takes an action `actionTaken` in the given state `state` and receives the
    /// reward `reward`
    void logStep(State state, Action actionTaken, float reward);

    /// Invoked once after an episode ends
    void logEpisodeEnd();
}
