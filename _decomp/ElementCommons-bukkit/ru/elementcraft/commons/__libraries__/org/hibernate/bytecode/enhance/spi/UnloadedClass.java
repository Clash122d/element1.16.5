// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi;

import java.lang.annotation.Annotation;

public interface UnloadedClass
{
    boolean hasAnnotation(final Class<? extends Annotation> p0);
    
    String getName();
}
