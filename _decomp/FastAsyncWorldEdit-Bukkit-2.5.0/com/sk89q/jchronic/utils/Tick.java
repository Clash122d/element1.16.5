// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.utils;

public class Tick
{
    private int _time;
    private boolean _ambiguous;
    
    public Tick(final int time, final boolean ambiguous) {
        this._time = time;
        this._ambiguous = ambiguous;
    }
    
    public boolean isAmbiguous() {
        return this._ambiguous;
    }
    
    public void setTime(final int time) {
        this._time = time;
    }
    
    public Tick times(final int other) {
        return new Tick(this._time * other, this._ambiguous);
    }
    
    public int intValue() {
        return this._time;
    }
    
    public float floatValue() {
        return (float)this._time;
    }
    
    @Override
    public String toString() {
        return String.valueOf(this._time) + (this._ambiguous ? "?" : "");
    }
}
