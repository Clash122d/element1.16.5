// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class FieldAccessor_Short<B> extends Accessor<B, Short>
{
    public FieldAccessor_Short() {
        super(Short.class);
    }
    
    @Override
    public Short get(final B bean) {
        return ((Bean)bean).f_short;
    }
    
    @Override
    public void set(final B bean, final Short value) {
        ((Bean)bean).f_short = (short)((value == null) ? 0 : ((short)value));
    }
}
