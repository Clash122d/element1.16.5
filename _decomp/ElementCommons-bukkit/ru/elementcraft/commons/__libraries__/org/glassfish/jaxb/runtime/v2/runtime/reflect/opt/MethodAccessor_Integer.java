// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class MethodAccessor_Integer<B> extends Accessor<B, Integer>
{
    public MethodAccessor_Integer() {
        super(Integer.class);
    }
    
    @Override
    public Integer get(final B bean) {
        return ((Bean)bean).get_int();
    }
    
    @Override
    public void set(final B bean, final Integer value) {
        ((Bean)bean).set_int((value == null) ? 0 : ((int)value));
    }
}
