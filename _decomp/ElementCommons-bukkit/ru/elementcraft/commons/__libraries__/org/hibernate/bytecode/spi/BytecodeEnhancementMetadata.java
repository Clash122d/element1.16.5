// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributesMetadata;

public interface BytecodeEnhancementMetadata
{
    String getEntityName();
    
    boolean isEnhancedForLazyLoading();
    
    LazyAttributesMetadata getLazyAttributesMetadata();
    
    PersistentAttributeInterceptable createEnhancedProxy(final EntityKey p0, final boolean p1, final SharedSessionContractImplementor p2);
    
    LazyAttributeLoadingInterceptor injectInterceptor(final Object p0, final Object p1, final SharedSessionContractImplementor p2) throws NotInstrumentedException;
    
    void injectInterceptor(final Object p0, final PersistentAttributeInterceptor p1, final SharedSessionContractImplementor p2);
    
    void injectEnhancedEntityAsProxyInterceptor(final Object p0, final EntityKey p1, final SharedSessionContractImplementor p2);
    
    LazyAttributeLoadingInterceptor extractInterceptor(final Object p0) throws NotInstrumentedException;
    
    BytecodeLazyAttributeInterceptor extractLazyInterceptor(final Object p0) throws NotInstrumentedException;
    
    boolean hasUnFetchedAttributes(final Object p0);
    
    boolean isAttributeLoaded(final Object p0, final String p1);
}
