// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.handlers;

import java.util.Calendar;
import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.tags.ScalarYear;
import com.sk89q.jchronic.repeaters.RepeaterMonthName;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;

public class RmnSyHandler implements IHandler
{
    public Span handle(final List<Token> tokens, final Options options) {
        final int month = tokens.get(0).getTag(RepeaterMonthName.class).getType().ordinal();
        final int year = tokens.get(1).getTag(ScalarYear.class).getType();
        Span span;
        try {
            final Calendar start = Time.construct(year, month);
            final Calendar end = Time.cloneAndAdd(start, 2, 1L);
            span = new Span(start, end);
        }
        catch (final IllegalArgumentException e) {
            if (options.isDebug()) {
                e.printStackTrace(System.out);
            }
            span = null;
        }
        return span;
    }
}
