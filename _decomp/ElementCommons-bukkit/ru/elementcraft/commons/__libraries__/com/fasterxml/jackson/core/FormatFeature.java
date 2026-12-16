// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.JacksonFeature;

public interface FormatFeature extends JacksonFeature
{
    boolean enabledByDefault();
    
    int getMask();
    
    boolean enabledIn(final int p0);
}
