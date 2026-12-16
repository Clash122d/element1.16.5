// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.PropertyInfo;
import org.xml.sax.Locator;
import javax.xml.namespace.QName;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;
import java.lang.reflect.Method;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ClassInfo;

public interface RuntimeClassInfo extends ClassInfo<Type, Class>, RuntimeNonElement
{
    RuntimeClassInfo getBaseClass();
    
    List<? extends RuntimePropertyInfo> getProperties();
    
    RuntimePropertyInfo getProperty(final String p0);
    
    Method getFactoryMethod();
    
     <BeanT> Accessor<BeanT, Map<QName, String>> getAttributeWildcard();
    
     <BeanT> Accessor<BeanT, Locator> getLocatorField();
}
