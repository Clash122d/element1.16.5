// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.handlers;

import com.sk89q.jchronic.tags.Tag;
import com.sk89q.jchronic.tags.OrdinalDay;
import com.sk89q.jchronic.repeaters.RepeaterMonthName;
import com.sk89q.jchronic.repeaters.Repeater;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;

public class RmnOdHandler extends MDHandler
{
    public Span handle(final List<Token> tokens, final Options options) {
        return this.handle(tokens.get(0).getTag(RepeaterMonthName.class), tokens.get(1).getTag(OrdinalDay.class), tokens.subList(2, tokens.size()), options);
    }
}
