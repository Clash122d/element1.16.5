// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.BaselineAttributeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

@Deprecated(forRemoval = true)
public class EntityBasedAssociationAttribute extends AbstractEntityBasedAttribute
{
    public EntityBasedAssociationAttribute(final EntityPersister source, final SessionFactoryImplementor sessionFactory, final int attributeNumber, final String attributeName, final AssociationType attributeType, final BaselineAttributeInformation baselineInfo) {
        super(source, sessionFactory, attributeNumber, attributeName, attributeType, baselineInfo);
    }
    
    @Override
    public AssociationType getType() {
        return (AssociationType)super.getType();
    }
    
    @Override
    protected String loggableMetadata() {
        return super.loggableMetadata() + ",association";
    }
}
