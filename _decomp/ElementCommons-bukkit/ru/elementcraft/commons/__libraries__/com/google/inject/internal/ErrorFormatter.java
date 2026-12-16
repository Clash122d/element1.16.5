// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Formatter;
import java.util.List;

final class ErrorFormatter
{
    private ErrorFormatter() {
    }
    
    static void formatSources(final int index, final List<Object> sources, final Formatter formatter) {
        for (int i = 0; i < sources.size(); ++i) {
            final Object source = sources.get(i);
            if (i == 0) {
                formatter.format("%-3s: ", index);
            }
            else {
                formatter.format(SourceFormatter.INDENT, new Object[0]);
            }
            new SourceFormatter(source, formatter, i == 0).format();
        }
    }
    
    static void formatSources(final List<Object> sources, final Formatter formatter) {
        for (int i = 0; i < sources.size(); ++i) {
            final Object source = sources.get(i);
            formatter.format("  ", new Object[0]);
            new SourceFormatter(source, formatter, i == 0).format();
        }
    }
}
