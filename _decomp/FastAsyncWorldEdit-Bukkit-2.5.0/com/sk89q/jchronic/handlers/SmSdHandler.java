// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.handlers;

import java.util.Calendar;
import com.sk89q.jchronic.utils.Time;
import com.sk89q.jchronic.tags.ScalarDay;
import com.sk89q.jchronic.tags.ScalarMonth;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;

public class SmSdHandler implements IHandler
{
    public Span handle(final List<Token> tokens, final Options options) {
        final int month = tokens.get(0).getTag(ScalarMonth.class).getType();
        final int day = tokens.get(1).getTag(ScalarDay.class).getType();
        final Calendar start = Time.construct(options.getNow().get(1), month, day);
        final Calendar end = Time.cloneAndAdd(start, 5, 1L);
        return new Span(start, end);
    }
}
