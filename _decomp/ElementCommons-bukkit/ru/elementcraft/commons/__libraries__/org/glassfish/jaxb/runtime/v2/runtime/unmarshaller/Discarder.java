// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller;

public final class Discarder extends Loader
{
    public static final Loader INSTANCE;
    
    private Discarder() {
        super(false);
    }
    
    @Override
    public void childElement(final UnmarshallingContext.State state, final TagName ea) {
        state.setTarget(null);
        state.setLoader(this);
    }
    
    static {
        INSTANCE = new Discarder();
    }
}
