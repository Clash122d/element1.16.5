// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

public class Time
{
    private final int seconds;
    private final int microseconds;
    
    public Time(final int seconds, final int microseconds) {
        this.seconds = seconds;
        this.microseconds = microseconds;
    }
    
    public int getMicroseconds() {
        return this.microseconds;
    }
    
    public int getSeconds() {
        return this.seconds;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + this.microseconds;
        result = 31 * result + this.seconds;
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final Time other = (Time)obj;
        return this.microseconds == other.microseconds && this.seconds == other.seconds;
    }
}
