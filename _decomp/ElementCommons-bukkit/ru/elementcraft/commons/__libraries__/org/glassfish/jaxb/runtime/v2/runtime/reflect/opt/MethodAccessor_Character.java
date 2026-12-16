// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

public class MethodAccessor_Character<B> extends Accessor<B, Character>
{
    public MethodAccessor_Character() {
        super(Character.class);
    }
    
    @Override
    public Character get(final B bean) {
        return ((Bean)bean).get_char();
    }
    
    @Override
    public void set(final B bean, final Character value) {
        ((Bean)bean).set_char((value == null) ? '\0' : ((char)value));
    }
}
