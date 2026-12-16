// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import java.io.Serializable;

public class Binding<T> implements Serializable
{
    private final T root;
    private final Origin origin;
    
    public Binding(final T root, final Origin origin) {
        this.root = root;
        this.origin = origin;
    }
    
    public T getRoot() {
        return this.root;
    }
    
    public Origin getOrigin() {
        return this.origin;
    }
}
