// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

public interface CommandManagerService
{
    String id();
    
    CommandManager newCommandManager();
    
    Command.Builder newCommand(final String p0);
}
