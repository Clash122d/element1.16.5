// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;
import java.util.Collection;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.PropertyInfo;

public interface RuntimePropertyInfo extends PropertyInfo<Type, Class>
{
    Collection<? extends RuntimeTypeInfo> ref();
    
    Accessor getAccessor();
    
    boolean elementOnlyContent();
    
    Type getRawType();
    
    Type getIndividualType();
}
