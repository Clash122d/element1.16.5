// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.handlers;

import java.util.LinkedList;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;

public class PSRHandler extends SRPHandler
{
    @Override
    public Span handle(final List<Token> tokens, final Options options) {
        final List<Token> newTokens = new LinkedList<Token>();
        newTokens.add(tokens.get(1));
        newTokens.add(tokens.get(2));
        newTokens.add(tokens.get(0));
        return super.handle(newTokens, options);
    }
}
