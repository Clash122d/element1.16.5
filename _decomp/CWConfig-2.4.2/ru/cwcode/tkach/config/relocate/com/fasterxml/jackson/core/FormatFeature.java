// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.util.JacksonFeature;

public interface FormatFeature extends JacksonFeature
{
    boolean enabledByDefault();
    
    int getMask();
    
    boolean enabledIn(final int p0);
}
