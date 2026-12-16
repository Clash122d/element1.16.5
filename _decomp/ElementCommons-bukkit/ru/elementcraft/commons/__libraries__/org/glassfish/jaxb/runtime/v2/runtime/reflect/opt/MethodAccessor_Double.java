// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class MethodAccessor_Double<B> extends Accessor<B, Double>
{
    public MethodAccessor_Double() {
        super(Double.class);
    }
    
    @Override
    public Double get(final B bean) {
        return ((Bean)bean).get_double();
    }
    
    @Override
    public void set(final B bean, final Double value) {
        ((Bean)bean).set_double((value == null) ? 0.0 : ((double)value));
    }
}
