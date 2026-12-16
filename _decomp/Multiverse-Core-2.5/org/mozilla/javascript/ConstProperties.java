// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public interface ConstProperties
{
    void putConst(final String p0, final Scriptable p1, final Object p2);
    
    void defineConst(final String p0, final Scriptable p1);
    
    boolean isConst(final String p0);
}
