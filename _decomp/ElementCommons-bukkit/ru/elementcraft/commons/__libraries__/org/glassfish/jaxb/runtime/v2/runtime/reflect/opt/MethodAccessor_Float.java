// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class MethodAccessor_Float<B> extends Accessor<B, Float>
{
    public MethodAccessor_Float() {
        super(Float.class);
    }
    
    @Override
    public Float get(final B bean) {
        return ((Bean)bean).get_float();
    }
    
    @Override
    public void set(final B bean, final Float value) {
        ((Bean)bean).set_float((value == null) ? 0.0f : ((float)value));
    }
}
