// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command;

public final class InvalidUsage
{
    public static final InvalidUsage INSTANCE;
    
    @Override
    public int hashCode() {
        return 0;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof InvalidUsage;
    }
    
    static {
        INSTANCE = new InvalidUsage();
    }
}
