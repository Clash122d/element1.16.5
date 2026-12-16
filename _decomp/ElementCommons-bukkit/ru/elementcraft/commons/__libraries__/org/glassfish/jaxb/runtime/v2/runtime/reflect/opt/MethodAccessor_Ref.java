// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class MethodAccessor_Ref<B> extends Accessor<B, Ref>
{
    public MethodAccessor_Ref() {
        super(Ref.class);
    }
    
    @Override
    public Ref get(final B bean) {
        return ((Bean)bean).get_ref();
    }
    
    @Override
    public void set(final B bean, final Ref value) {
        ((Bean)bean).set_ref(value);
    }
}
