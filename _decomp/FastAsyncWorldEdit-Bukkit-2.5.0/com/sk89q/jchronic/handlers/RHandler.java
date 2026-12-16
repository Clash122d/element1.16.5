// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.handlers;

import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;

public class RHandler implements IHandler
{
    public Span handle(final List<Token> tokens, final Options options) {
        final List<Token> ddTokens = Handler.dealiasAndDisambiguateTimes(tokens, options);
        return Handler.getAnchor(ddTokens, options);
    }
}
