// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class MethodAccessor_Long<B> extends Accessor<B, Long>
{
    public MethodAccessor_Long() {
        super(Long.class);
    }
    
    @Override
    public Long get(final B bean) {
        return ((Bean)bean).get_long();
    }
    
    @Override
    public void set(final B bean, final Long value) {
        ((Bean)bean).set_long((value == null) ? 0L : ((long)value));
    }
}
