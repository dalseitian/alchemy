package com.dalseitian.backtest.reinforcement_learning.exceptions;

import com.dalseitian.backtest.reinforcement_learning.generic.*;

import java.util.List;

public class InvalidRLActionTaken extends RuntimeException {
    public static <Action extends RLAction> InvalidRLActionTaken Throw(Action taken, List<Action> available) {

        StringBuilder s = new StringBuilder("[ ");
        for(RLAction a : available)
            s.append(a).append(" ");
        s.append("]");
        return new InvalidRLActionTaken("The taken action "+taken+" is not in the list:"+s);
    }

    public InvalidRLActionTaken(String message) { super(message); }
}
