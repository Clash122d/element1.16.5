// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.logging.preprocess;

import ru.cwcode.tkach.minedi.logging.LogLevel;
import java.util.function.Supplier;

public class DynamicPrefixLogPrefixer implements LogPrefixer
{
    final Supplier<String> prefix;
    
    public DynamicPrefixLogPrefixer(final Supplier<String> prefix) {
        this.prefix = prefix;
    }
    
    @Override
    public String process(final String log, final LogLevel level, final boolean isFirst, final String delimiter) {
        return (isFirst ? "" : delimiter) + "[" + (String)this.prefix.get() + "]" + delimiter + log;
    }
}
