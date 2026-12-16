// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime;

import java.util.List;
import java.util.Collection;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ElementPropertyInfo;

public interface RuntimeElementPropertyInfo extends ElementPropertyInfo<Type, Class>, RuntimePropertyInfo
{
    Collection<? extends RuntimeTypeInfo> ref();
    
    List<? extends RuntimeTypeRef> getTypes();
}
