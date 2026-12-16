// 
// Decompiled by Procyon v0.6.0
// 

package com.lithium3141.shellparser.states;

import com.lithium3141.shellparser.ParseException;
import java.util.List;

public abstract class State
{
    public abstract List<String> parse(final String p0, final String p1, final List<String> p2, final State p3) throws ParseException;
}
