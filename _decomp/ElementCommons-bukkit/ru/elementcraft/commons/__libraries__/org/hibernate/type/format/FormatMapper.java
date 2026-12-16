// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.format;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface FormatMapper
{
     <T> T fromString(final CharSequence p0, final JavaType<T> p1, final WrapperOptions p2);
    
     <T> String toString(final T p0, final JavaType<T> p1, final WrapperOptions p2);
}
