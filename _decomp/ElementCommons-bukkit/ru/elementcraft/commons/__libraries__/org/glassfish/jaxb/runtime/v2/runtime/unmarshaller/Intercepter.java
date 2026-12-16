// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller;

import org.xml.sax.SAXException;

public interface Intercepter
{
    Object intercept(final UnmarshallingContext.State p0, final Object p1) throws SAXException;
}
