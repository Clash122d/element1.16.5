// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public final class AnyTypeAdapter extends XmlAdapter<Object, Object>
{
    @Override
    public Object unmarshal(final Object v) {
        return v;
    }
    
    @Override
    public Object marshal(final Object v) {
        return v;
    }
}
