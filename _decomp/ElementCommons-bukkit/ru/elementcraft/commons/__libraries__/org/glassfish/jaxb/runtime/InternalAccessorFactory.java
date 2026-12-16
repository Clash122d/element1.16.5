// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;
import java.lang.reflect.Field;

public interface InternalAccessorFactory extends AccessorFactory
{
    Accessor createFieldAccessor(final Class p0, final Field p1, final boolean p2, final boolean p3) throws JAXBException;
}
