// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.logging.preprocess;

import ru.cwcode.tkach.minedi.logging.LogLevel;

public class PrefixLogPrefixer implements LogPrefixer
{
    final String prefix;
    
    public PrefixLogPrefixer(final String prefix) {
        this.prefix = prefix;
    }
    
    @Override
    public String process(final String log, final LogLevel level, final boolean isFirst, final String delimiter) {
        return (isFirst ? "" : delimiter) + "[" + this.prefix + "]" + delimiter + log;
    }
}
