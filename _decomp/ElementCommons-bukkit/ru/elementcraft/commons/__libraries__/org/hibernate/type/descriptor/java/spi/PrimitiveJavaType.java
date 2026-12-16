// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import java.io.Serializable;

public interface PrimitiveJavaType<J extends Serializable> extends BasicJavaType<J>
{
    Class<?> getPrimitiveClass();
    
    Class<J[]> getArrayClass();
    
    Class<?> getPrimitiveArrayClass();
}
