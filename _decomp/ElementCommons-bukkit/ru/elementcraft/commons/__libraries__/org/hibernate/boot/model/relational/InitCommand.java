// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

public class InitCommand
{
    private final String[] initCommands;
    
    public InitCommand(final String... initCommands) {
        this.initCommands = initCommands;
    }
    
    public String[] getInitCommands() {
        return this.initCommands;
    }
}
