// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi;

import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import javax.xml.transform.Source;

public interface Binder<T>
{
     <X extends T> Binding<X> bind(final Source p0, final Origin p1);
    
     <X extends T> Binding<X> bind(final InputStream p0, final Origin p1);
}
