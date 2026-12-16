// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

@Deprecated
public interface ContextListener extends ContextFactory.Listener
{
    @Deprecated
    void contextEntered(final Context p0);
    
    @Deprecated
    void contextExited(final Context p0);
}
