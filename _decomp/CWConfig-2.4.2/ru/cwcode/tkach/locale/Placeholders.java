// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale;

import java.util.Map;
import net.kyori.adventure.text.Component;

public interface Placeholders
{
    Placeholders add(final String p0, final String p1);
    
    Placeholders unparsed(final String p0, final String p1);
    
    Placeholders add(final String p0, final double p1);
    
    Placeholders add(final String p0, final int p1);
    
    Placeholders add(final String p0, final float p1);
    
    Placeholders add(final String p0, final long p1);
    
    Placeholders add(final String p0, final boolean p1);
    
    @Deprecated
    Placeholders add(final Object p0);
    
    Placeholders add(final String p0, final Component p1);
    
    Placeholders add(final String p0, final Message p1);
    
    Placeholders add(final String p0, final Object p1);
    
    Object[] getResolvers();
    
    Map<String, Object> getRaw();
    
    Placeholders merge(final Placeholders p0);
}
