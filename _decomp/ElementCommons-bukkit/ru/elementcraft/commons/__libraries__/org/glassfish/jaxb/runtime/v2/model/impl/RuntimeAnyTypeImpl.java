// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Transducer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.nav.Navigator;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeNonElement;
import java.lang.reflect.Type;

final class RuntimeAnyTypeImpl extends AnyTypeImpl<Type, Class> implements RuntimeNonElement
{
    static final RuntimeNonElement theInstance;
    
    private RuntimeAnyTypeImpl() {
        super(Utils.REFLECTION_NAVIGATOR);
    }
    
    @Override
    public <V> Transducer<V> getTransducer() {
        return null;
    }
    
    static {
        theInstance = new RuntimeAnyTypeImpl();
    }
}
