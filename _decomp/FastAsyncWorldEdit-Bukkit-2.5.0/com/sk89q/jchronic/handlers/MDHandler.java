// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.handlers;

import com.sk89q.jchronic.utils.Time;
import java.util.Calendar;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;
import com.sk89q.jchronic.tags.Tag;
import com.sk89q.jchronic.repeaters.Repeater;

public abstract class MDHandler implements IHandler
{
    public Span handle(final Repeater<?> month, final Tag<Integer> day, final List<Token> timeTokens, final Options options) {
        month.setStart((Calendar)options.getNow().clone());
        final Span span = month.thisSpan(options.getContext());
        final Calendar dayStart = Time.construct(span.getBeginCalendar().get(1), span.getBeginCalendar().get(2) + 1, day.getType());
        return Handler.dayOrTime(dayStart, timeTokens, options);
    }
}
