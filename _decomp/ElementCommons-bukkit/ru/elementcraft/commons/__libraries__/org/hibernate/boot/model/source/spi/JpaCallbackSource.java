// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.lang.annotation.Annotation;

public interface JpaCallbackSource
{
    String getCallbackMethod(final Class<? extends Annotation> p0);
    
    String getName();
    
    boolean isListener();
}
