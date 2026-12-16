// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.NonElement;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.PropertyInfo;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.TypeRef;

public interface RuntimeTypeRef extends TypeRef<Type, Class>, RuntimeNonElementRef
{
    RuntimeNonElement getTarget();
    
    RuntimePropertyInfo getSource();
}
