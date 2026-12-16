// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.walking.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.BaselineAttributeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.AbstractNonIdentifierAttribute;

@Deprecated(forRemoval = true)
public abstract class AbstractEntityBasedAttribute extends AbstractNonIdentifierAttribute
{
    protected AbstractEntityBasedAttribute(final EntityPersister source, final SessionFactoryImplementor sessionFactory, final int attributeNumber, final String attributeName, final Type attributeType, final BaselineAttributeInformation attributeInformation) {
        super(source, sessionFactory, attributeNumber, attributeName, attributeType, attributeInformation);
    }
    
    @Override
    public EntityPersister getSource() {
        return (EntityPersister)super.getSource();
    }
}
