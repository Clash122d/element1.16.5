// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import java.util.Iterator;
import javax.annotation.Nullable;
import java.util.Collection;

public class StateFlag extends Flag<State>
{
    private boolean def;
    
    public StateFlag(final String name, final boolean def, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
        this.def = def;
    }
    
    public StateFlag(final String name, final boolean def) {
        super(name);
        this.def = def;
    }
    
    @Override
    public State getDefault() {
        return this.def ? State.ALLOW : null;
    }
    
    @Override
    public boolean hasConflictStrategy() {
        return true;
    }
    
    @Nullable
    @Override
    public State chooseValue(final Collection<State> values) {
        if (!values.isEmpty()) {
            return combine(values);
        }
        return null;
    }
    
    public boolean preventsAllowOnGlobal() {
        return false;
    }
    
    @Override
    public State parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String input = context.getUserInput();
        if (input.equalsIgnoreCase("allow")) {
            return State.ALLOW;
        }
        if (input.equalsIgnoreCase("deny")) {
            return State.DENY;
        }
        if (input.equalsIgnoreCase("none")) {
            return null;
        }
        throw new InvalidFlagFormat("Expected none/allow/deny but got '" + input + "'");
    }
    
    @Override
    public State unmarshal(final Object o) {
        final String str = o.toString();
        if (str.equalsIgnoreCase("allow")) {
            return State.ALLOW;
        }
        if (str.equalsIgnoreCase("deny")) {
            return State.DENY;
        }
        return null;
    }
    
    @Override
    public Object marshal(final State o) {
        if (o == State.ALLOW) {
            return "allow";
        }
        if (o == State.DENY) {
            return "deny";
        }
        return null;
    }
    
    public static boolean test(final State... states) {
        boolean allowed = false;
        for (final State state : states) {
            if (state == State.DENY) {
                return false;
            }
            if (state == State.ALLOW) {
                allowed = true;
            }
        }
        return allowed;
    }
    
    @Nullable
    public static State combine(final State... states) {
        boolean allowed = false;
        for (final State state : states) {
            if (state == State.DENY) {
                return State.DENY;
            }
            if (state == State.ALLOW) {
                allowed = true;
            }
        }
        return allowed ? State.ALLOW : null;
    }
    
    @Nullable
    public static State combine(final Collection<State> states) {
        boolean allowed = false;
        for (final State state : states) {
            if (state == State.DENY) {
                return State.DENY;
            }
            if (state != State.ALLOW) {
                continue;
            }
            allowed = true;
        }
        return allowed ? State.ALLOW : null;
    }
    
    @Nullable
    public static State allowOrNone(final boolean flag) {
        return flag ? State.ALLOW : null;
    }
    
    @Nullable
    public static State denyToNone(final State state) {
        return (state == State.DENY) ? null : state;
    }
    
    public enum State
    {
        ALLOW, 
        DENY;
    }
}
