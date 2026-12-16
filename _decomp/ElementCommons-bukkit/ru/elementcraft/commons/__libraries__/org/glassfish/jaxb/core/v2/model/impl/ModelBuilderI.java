// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.impl;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.AnnotationReader;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.nav.Navigator;

public interface ModelBuilderI<T, C, F, M>
{
    Navigator<T, C, F, M> getNavigator();
    
    AnnotationReader<T, C, F, M> getReader();
}
