// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public class EvictEvent extends AbstractEvent
{
    private Object object;
    
    public EvictEvent(final Object object, final EventSource source) {
        super(source);
        this.object = object;
    }
    
    public Object getObject() {
        return this.object;
    }
    
    public void setObject(final Object object) {
        this.object = object;
    }
}
