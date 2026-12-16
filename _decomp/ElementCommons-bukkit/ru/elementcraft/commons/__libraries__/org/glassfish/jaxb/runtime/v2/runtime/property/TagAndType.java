// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.property;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.JaxBeanInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Name;

class TagAndType
{
    final Name tagName;
    final JaxBeanInfo beanInfo;
    
    TagAndType(final Name tagName, final JaxBeanInfo beanInfo) {
        this.tagName = tagName;
        this.beanInfo = beanInfo;
    }
}
