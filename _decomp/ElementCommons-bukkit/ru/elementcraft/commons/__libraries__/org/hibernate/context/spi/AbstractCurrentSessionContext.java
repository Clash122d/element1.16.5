// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.context.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.TenantIdentifierMismatchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionBuilderImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public abstract class AbstractCurrentSessionContext implements CurrentSessionContext
{
    private final SessionFactoryImplementor factory;
    
    protected AbstractCurrentSessionContext(final SessionFactoryImplementor factory) {
        this.factory = factory;
    }
    
    public SessionFactoryImplementor factory() {
        return this.factory;
    }
    
    protected SessionBuilder baseSessionBuilder() {
        final SessionBuilderImplementor builder = this.factory.withOptions();
        final CurrentTenantIdentifierResolver<Object> resolver = this.factory.getCurrentTenantIdentifierResolver();
        if (resolver != null) {
            builder.tenantIdentifier(resolver.resolveCurrentTenantIdentifier());
        }
        return builder;
    }
    
    protected void validateExistingSession(final Session existingSession) {
        final CurrentTenantIdentifierResolver<Object> resolver = this.factory.getCurrentTenantIdentifierResolver();
        if (resolver != null && resolver.validateExistingCurrentSessions()) {
            final Object currentValue = resolver.resolveCurrentTenantIdentifier();
            final JavaType<Object> tenantIdentifierJavaType = this.factory.getTenantIdentifierJavaType();
            if (!tenantIdentifierJavaType.areEqual(currentValue, existingSession.getTenantIdentifierValue())) {
                throw new TenantIdentifierMismatchException(String.format("Reported current tenant identifier [%s] did not match tenant identifier from existing session [%s]", tenantIdentifierJavaType.toString(currentValue), tenantIdentifierJavaType.toString(existingSession.getTenantIdentifierValue())));
            }
        }
    }
}
