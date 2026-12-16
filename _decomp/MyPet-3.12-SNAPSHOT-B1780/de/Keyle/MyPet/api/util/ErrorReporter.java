// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

public interface ErrorReporter
{
    void onEnable();
    
    void onDisable();
    
    void sendError(final Throwable p0, final String... p1);
}
