// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.handlers;

import java.util.Calendar;
import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.tags.ScalarYear;
import com.sk89q.jchronic.tags.ScalarDay;
import com.sk89q.jchronic.repeaters.RepeaterMonthName;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;

public class RdnRmnSdTTzSyHandler implements IHandler
{
    public Span handle(final List<Token> tokens, final Options options) {
        final int month = tokens.get(1).getTag(RepeaterMonthName.class).getType().ordinal();
        final int day = tokens.get(2).getTag(ScalarDay.class).getType();
        final int year = tokens.get(5).getTag(ScalarYear.class).getType();
        Span span;
        try {
            final List<Token> timeTokens = tokens.subList(3, 4);
            final Calendar dayStart = Time.construct(year, month, day);
            span = Handler.dayOrTime(dayStart, timeTokens, options);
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
