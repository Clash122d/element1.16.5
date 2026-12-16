// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.JavaTypeDescriptor;
import java.util.Map;

public interface HibernateTypeSource
{
    String getName();
    
    Map<String, String> getParameters();
    
    JavaTypeDescriptor getJavaType();
}
