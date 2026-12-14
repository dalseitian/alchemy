package rl_tests.lineTest.impl.alg;

import rl_tests.lineTest.impl.LineAction;
import rl_tests.lineTest.impl.LineState;

public record StateActionPair(
        LineState state, LineAction action
) {
}
