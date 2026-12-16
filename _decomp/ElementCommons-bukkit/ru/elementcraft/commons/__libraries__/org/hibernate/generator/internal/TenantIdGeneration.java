// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyValueException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventTypeSets;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TenantId;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;

public class TenantIdGeneration implements BeforeExecutionGenerator
{
    private final String entityName;
    private final String propertyName;
    
    public TenantIdGeneration(final TenantId annotation, final Member member, final GeneratorCreationContext context) {
        this.entityName = ((context.getPersistentClass() == null) ? member.getDeclaringClass().getName() : context.getPersistentClass().getEntityName());
        this.propertyName = context.getProperty().getName();
    }
    
    @Override
    public EnumSet<EventType> getEventTypes() {
        return EventTypeSets.INSERT_ONLY;
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object owner, final Object currentValue, final EventType eventType) {
        final SessionFactoryImplementor sessionFactory = session.getSessionFactory();
        final JavaType<Object> tenantIdentifierJavaType = sessionFactory.getTenantIdentifierJavaType();
        final Object tenantId = session.getTenantIdentifierValue();
        if (currentValue != null) {
            final CurrentTenantIdentifierResolver<Object> resolver = sessionFactory.getCurrentTenantIdentifierResolver();
            if (resolver != null && resolver.isRoot(tenantId)) {
                return currentValue;
            }
            if (!tenantIdentifierJavaType.areEqual(currentValue, tenantId)) {
                throw new PropertyValueException("assigned tenant id differs from current tenant id: " + tenantIdentifierJavaType.toString(currentValue) + "!=" + tenantIdentifierJavaType.toString(tenantId), this.entityName, this.propertyName);
            }
        }
        return tenantId;
    }
}
