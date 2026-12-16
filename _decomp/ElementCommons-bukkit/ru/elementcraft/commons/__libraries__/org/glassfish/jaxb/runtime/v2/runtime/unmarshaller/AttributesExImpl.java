// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.util.AttributesImpl;

public final class AttributesExImpl extends AttributesImpl implements AttributesEx
{
    @Override
    public CharSequence getData(final int idx) {
        return this.getValue(idx);
    }
    
    @Override
    public CharSequence getData(final String nsUri, final String localName) {
        return this.getValue(nsUri, localName);
    }
}
