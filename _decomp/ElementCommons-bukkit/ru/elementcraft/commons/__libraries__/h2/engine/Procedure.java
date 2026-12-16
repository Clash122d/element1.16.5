// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class Procedure
{
    private final String name;
    private final Prepared prepared;
    
    public Procedure(final String name, final Prepared prepared) {
        this.name = name;
        this.prepared = prepared;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Prepared getPrepared() {
        return this.prepared;
    }
}
