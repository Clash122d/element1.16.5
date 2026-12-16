// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public class DirtyCheckEvent extends FlushEvent
{
    private boolean dirty;
    
    public DirtyCheckEvent(final EventSource source) {
        super(source);
    }
    
    public boolean isDirty() {
        return this.dirty;
    }
    
    public void setDirty(final boolean dirty) {
        this.dirty = dirty;
    }
}
