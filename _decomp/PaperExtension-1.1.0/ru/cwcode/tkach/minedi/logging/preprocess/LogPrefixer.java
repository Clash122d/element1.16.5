// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.logging.preprocess;

import ru.cwcode.tkach.minedi.logging.LogLevel;

public interface LogPrefixer
{
    String process(final String p0, final LogLevel p1, final boolean p2, final String p3);
}
