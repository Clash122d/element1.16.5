// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

public abstract class AbstractEvent implements DSCEvent
{
    @Override
    public boolean isComment() {
        return false;
    }
    
    @Override
    public boolean isDSCComment() {
        return false;
    }
    
    @Override
    public boolean isHeaderComment() {
        return false;
    }
    
    @Override
    public boolean isLine() {
        return false;
    }
    
    @Override
    public DSCComment asDSCComment() {
        throw new ClassCastException(this.getClass().getName());
    }
    
    @Override
    public PostScriptLine asLine() {
        throw new ClassCastException(this.getClass().getName());
    }
}
