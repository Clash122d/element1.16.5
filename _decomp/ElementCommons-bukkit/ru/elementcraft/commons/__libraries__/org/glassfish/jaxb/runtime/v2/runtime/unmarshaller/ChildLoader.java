// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller;

public final class ChildLoader
{
    public final Loader loader;
    public final Receiver receiver;
    
    public ChildLoader(final Loader loader, final Receiver receiver) {
        assert loader != null;
        this.loader = loader;
        this.receiver = receiver;
    }
}
