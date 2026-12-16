// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface BytecodeLazyAttributeInterceptor extends SessionAssociableInterceptor
{
    String getEntityName();
    
    Object getIdentifier();
    
    Set<String> getInitializedLazyAttributeNames();
    
    void attributeInitialized(final String p0);
    
    boolean isAttributeLoaded(final String p0);
    
    boolean hasAnyUninitializedAttributes();
}
