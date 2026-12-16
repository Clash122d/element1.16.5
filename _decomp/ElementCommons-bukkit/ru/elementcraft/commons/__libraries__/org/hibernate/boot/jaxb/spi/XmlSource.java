// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;

public abstract class XmlSource
{
    private final Origin origin;
    
    protected XmlSource(final Origin origin) {
        this.origin = origin;
    }
    
    public Origin getOrigin() {
        return this.origin;
    }
    
    public abstract Binding doBind(final Binder p0);
}
