// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class MethodAccessor_Boolean<B> extends Accessor<B, Boolean>
{
    public MethodAccessor_Boolean() {
        super(Boolean.class);
    }
    
    @Override
    public Boolean get(final B bean) {
        return ((Bean)bean).get_boolean();
    }
    
    @Override
    public void set(final B bean, final Boolean value) {
        ((Bean)bean).set_boolean(value != null && value);
    }
}
