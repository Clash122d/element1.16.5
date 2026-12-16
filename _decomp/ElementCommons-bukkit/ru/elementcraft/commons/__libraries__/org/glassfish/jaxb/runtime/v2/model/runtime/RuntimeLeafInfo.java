// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime;

import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Transducer;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.LeafInfo;

public interface RuntimeLeafInfo extends LeafInfo<Type, Class>, RuntimeNonElement
{
     <V> Transducer<V> getTransducer();
    
    Class getClazz();
    
    QName[] getTypeNames();
}
