// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple.component;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.BaselineAttributeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.walking.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.AbstractNonIdentifierAttribute;

@Deprecated(forRemoval = true)
public abstract class AbstractCompositionAttribute extends AbstractNonIdentifierAttribute
{
    protected AbstractCompositionAttribute(final AttributeSource source, final SessionFactoryImplementor sessionFactory, final int entityBasedAttributeNumber, final String attributeName, final CompositeType attributeType, final int columnStartPosition, final BaselineAttributeInformation baselineInfo) {
        super(source, sessionFactory, entityBasedAttributeNumber, attributeName, attributeType, baselineInfo);
    }
    
    @Override
    public CompositeType getType() {
        return (CompositeType)super.getType();
    }
    
    protected abstract EntityPersister locateOwningPersister();
    
    @Override
    protected String loggableMetadata() {
        return super.loggableMetadata() + ",composition";
    }
}
