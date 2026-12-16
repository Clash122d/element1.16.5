// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class FieldAccessor_Integer<B> extends Accessor<B, Integer>
{
    public FieldAccessor_Integer() {
        super(Integer.class);
    }
    
    @Override
    public Integer get(final B bean) {
        return ((Bean)bean).f_int;
    }
    
    @Override
    public void set(final B bean, final Integer value) {
        ((Bean)bean).f_int = ((value == null) ? 0 : value);
    }
}
