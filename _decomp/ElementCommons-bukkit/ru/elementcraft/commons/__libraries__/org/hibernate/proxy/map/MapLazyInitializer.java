// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.map;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.AbstractLazyInitializer;

public class MapLazyInitializer extends AbstractLazyInitializer implements Serializable
{
    MapLazyInitializer(final String entityName, final Object id, final SharedSessionContractImplementor session) {
        super(entityName, id, session);
    }
    
    public Map getMap() {
        return (Map)this.getImplementation();
    }
    
    @Override
    public Class<?> getPersistentClass() {
        throw new UnsupportedOperationException("dynamic-map entity representation");
    }
    
    @Override
    public Class<?> getImplementationClass() {
        throw new UnsupportedOperationException("dynamic-map entity representation");
    }
    
    @Override
    protected void prepareForPossibleLoadingOutsideTransaction() {
        super.prepareForPossibleLoadingOutsideTransaction();
    }
    
    @Override
    protected boolean isAllowLoadOutsideTransaction() {
        return super.isAllowLoadOutsideTransaction();
    }
    
    @Override
    protected String getSessionFactoryUuid() {
        return super.getSessionFactoryUuid();
    }
    
    @Override
    protected String getSessionFactoryName() {
        return super.getSessionFactoryName();
    }
}
