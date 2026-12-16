// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.NonElement;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ArrayInfo;

public interface RuntimeArrayInfo extends ArrayInfo<Type, Class>, RuntimeNonElement
{
    Class getType();
    
    RuntimeNonElement getItemType();
}
