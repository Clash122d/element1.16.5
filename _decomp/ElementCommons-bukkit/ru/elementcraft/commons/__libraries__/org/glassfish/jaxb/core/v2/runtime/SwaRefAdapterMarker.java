// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime;

import ru.elementcraft.commons.__libraries__.jakarta.activation.DataHandler;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class SwaRefAdapterMarker extends XmlAdapter<String, DataHandler>
{
    @Override
    public DataHandler unmarshal(final String v) throws Exception {
        throw new IllegalStateException("Not implemented");
    }
    
    @Override
    public String marshal(final DataHandler v) throws Exception {
        throw new IllegalStateException("Not implemented");
    }
}
