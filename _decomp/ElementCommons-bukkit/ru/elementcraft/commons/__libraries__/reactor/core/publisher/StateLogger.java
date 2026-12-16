// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.Logger;

class StateLogger
{
    final Logger logger;
    
    StateLogger(final Logger logger) {
        this.logger = logger;
    }
    
    void log(final String instance, final String action, final long initialState, final long committedState) {
        this.log(instance, action, initialState, committedState, false);
    }
    
    void log(final String instance, final String action, final long initialState, final long committedState, final boolean logStackTrace) {
        if (logStackTrace) {
            this.logger.trace(String.format("[%s][%s][%s][%s-%s]", instance, action, action, Thread.currentThread().getId(), formatState(initialState, 64), formatState(committedState, 64)), new RuntimeException());
        }
        else {
            this.logger.trace(String.format("[%s][%s][%s][%s-%s]", instance, action, Thread.currentThread().getId(), formatState(initialState, 64), formatState(committedState, 64)));
        }
    }
    
    void log(final String instance, final String action, final int initialState, final int committedState) {
        this.log(instance, action, initialState, committedState, false);
    }
    
    void log(final String instance, final String action, final int initialState, final int committedState, final boolean logStackTrace) {
        if (logStackTrace) {
            this.logger.trace(String.format("[%s][%s][%s][%s-%s]", instance, action, action, Thread.currentThread().getId(), formatState(initialState, 32), formatState(committedState, 32)), new RuntimeException());
        }
        else {
            this.logger.trace(String.format("[%s][%s][%s][%s-%s]", instance, action, Thread.currentThread().getId(), formatState(initialState, 32), formatState(committedState, 32)));
        }
    }
    
    static String formatState(final long state, final int size) {
        final String defaultFormat = Long.toBinaryString(state);
        final StringBuilder formatted = new StringBuilder();
        final int toPrepend = size - defaultFormat.length();
        for (int i = 0; i < size; ++i) {
            if (i != 0 && i % 4 == 0) {
                formatted.append("_");
            }
            if (i < toPrepend) {
                formatted.append("0");
            }
            else {
                formatted.append(defaultFormat.charAt(i - toPrepend));
            }
        }
        formatted.insert(0, "0b");
        return formatted.toString();
    }
}
