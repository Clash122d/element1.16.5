// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ClassInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ElementPropertyInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.NonElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ElementInfo;

public interface RuntimeElementInfo extends ElementInfo<Type, Class>, RuntimeElement
{
    RuntimeClassInfo getScope();
    
    RuntimeElementPropertyInfo getProperty();
    
    Class<? extends JAXBElement> getType();
    
    RuntimeNonElement getContentType();
}
