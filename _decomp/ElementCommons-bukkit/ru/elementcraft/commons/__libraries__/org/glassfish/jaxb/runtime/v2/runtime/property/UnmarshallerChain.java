// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.property;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.JAXBContextImpl;

public final class UnmarshallerChain
{
    private int offset;
    public final JAXBContextImpl context;
    
    public UnmarshallerChain(final JAXBContextImpl context) {
        this.offset = 0;
        this.context = context;
    }
    
    public int allocateOffset() {
        return this.offset++;
    }
    
    public int getScopeSize() {
        return this.offset;
    }
}
