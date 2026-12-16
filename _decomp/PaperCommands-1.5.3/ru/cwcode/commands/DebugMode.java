// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

import ru.cwcode.commands.api.CommandsAPI;

public enum DebugMode
{
    NONE, 
    REDUCED, 
    DETAILED;
    
    public void print(final String text) {
        CommandsAPI.getPlatform().getLogger().warn(text);
    }
    
    public boolean is(final DebugMode mode) {
        return this.ordinal() >= mode.ordinal();
    }
}
