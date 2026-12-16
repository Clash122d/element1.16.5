// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class MethodAccessor_Byte<B> extends Accessor<B, Byte>
{
    public MethodAccessor_Byte() {
        super(Byte.class);
    }
    
    @Override
    public Byte get(final B bean) {
        return ((Bean)bean).get_byte();
    }
    
    @Override
    public void set(final B bean, final Byte value) {
        ((Bean)bean).set_byte((byte)((value == null) ? 0 : ((byte)value)));
    }
}
