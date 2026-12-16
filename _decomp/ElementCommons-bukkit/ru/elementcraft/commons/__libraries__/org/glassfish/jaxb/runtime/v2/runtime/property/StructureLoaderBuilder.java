// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.property;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.ChildLoader;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.util.QNameMap;
import javax.xml.namespace.QName;

public interface StructureLoaderBuilder
{
    public static final QName TEXT_HANDLER = new QName("\u0000", "text");
    public static final QName CATCH_ALL = new QName("\u0000", "catchAll");
    
    void buildChildElementUnmarshallers(final UnmarshallerChain p0, final QNameMap<ChildLoader> p1);
}
