// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

public abstract class Curve
{
    protected ControlPath cp;
    protected GroupIterator gi;
    protected boolean connect;
    
    public Curve(final ControlPath cp, final GroupIterator gi) {
        this.connect = false;
        this.setControlPath(cp);
        this.setGroupIterator(gi);
    }
    
    public ControlPath getControlPath() {
        return this.cp;
    }
    
    public void setControlPath(final ControlPath cp) {
        if (cp == null) {
            throw new IllegalArgumentException("ControlPath cannot be null.");
        }
        this.cp = cp;
    }
    
    public GroupIterator getGroupIterator() {
        return this.gi;
    }
    
    public void setGroupIterator(final GroupIterator gi) {
        if (gi == null) {
            throw new IllegalArgumentException("GroupIterator cannot be null.");
        }
        this.gi = gi;
    }
    
    public boolean getConnect() {
        return this.connect;
    }
    
    public void setConnect(final boolean b) {
        this.connect = b;
    }
    
    public abstract void appendTo(final MultiPath p0);
    
    public void resetMemory() {
    }
}
