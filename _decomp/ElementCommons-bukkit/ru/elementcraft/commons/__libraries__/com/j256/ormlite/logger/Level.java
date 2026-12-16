// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

public enum Level
{
    TRACE(1), 
    DEBUG(2), 
    INFO(3), 
    WARNING(4), 
    ERROR(5), 
    FATAL(6), 
    OFF(7);
    
    private final int value;
    
    private Level(final int value) {
        this.value = value;
    }
    
    public boolean isEnabled(final Level otherLevel) {
        return this != Level.OFF && otherLevel != Level.OFF && this.value <= otherLevel.value;
    }
}
