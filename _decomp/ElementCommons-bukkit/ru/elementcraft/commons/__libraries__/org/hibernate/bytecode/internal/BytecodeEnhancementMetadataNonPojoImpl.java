// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.NotInstrumentedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeEnhancementMetadata;

public class BytecodeEnhancementMetadataNonPojoImpl implements BytecodeEnhancementMetadata
{
    private final String entityName;
    private final LazyAttributesMetadata lazyAttributesMetadata;
    private final String errorMsg;
    
    public BytecodeEnhancementMetadataNonPojoImpl(final String entityName) {
        this.entityName = entityName;
        this.lazyAttributesMetadata = LazyAttributesMetadata.nonEnhanced(entityName);
        this.errorMsg = "Entity [" + entityName + "] is non-pojo, and therefore not instrumented";
    }
    
    @Override
    public String getEntityName() {
        return this.entityName;
    }
    
    @Override
    public boolean isEnhancedForLazyLoading() {
        return false;
    }
    
    @Override
    public LazyAttributesMetadata getLazyAttributesMetadata() {
        return this.lazyAttributesMetadata;
    }
    
    @Override
    public LazyAttributeLoadingInterceptor injectInterceptor(final Object entity, final Object identifier, final SharedSessionContractImplementor session) throws NotInstrumentedException {
        throw new NotInstrumentedException(this.errorMsg);
    }
    
    @Override
    public void injectInterceptor(final Object entity, final PersistentAttributeInterceptor interceptor, final SharedSessionContractImplementor session) {
        throw new NotInstrumentedException(this.errorMsg);
    }
    
    @Override
    public void injectEnhancedEntityAsProxyInterceptor(final Object entity, final EntityKey entityKey, final SharedSessionContractImplementor session) {
        throw new NotInstrumentedException(this.errorMsg);
    }
    
    @Override
    public PersistentAttributeInterceptable createEnhancedProxy(final EntityKey keyToLoad, final boolean addEmptyEntry, final SharedSessionContractImplementor session) {
        throw new NotInstrumentedException(this.errorMsg);
    }
    
    @Override
    public LazyAttributeLoadingInterceptor extractInterceptor(final Object entity) throws NotInstrumentedException {
        throw new NotInstrumentedException(this.errorMsg);
    }
    
    @Override
    public BytecodeLazyAttributeInterceptor extractLazyInterceptor(final Object entity) throws NotInstrumentedException {
        throw new NotInstrumentedException(this.errorMsg);
    }
    
    @Override
    public boolean hasUnFetchedAttributes(final Object entity) {
        return false;
    }
    
    @Override
    public boolean isAttributeLoaded(final Object entity, final String attributeName) {
        return true;
    }
}
