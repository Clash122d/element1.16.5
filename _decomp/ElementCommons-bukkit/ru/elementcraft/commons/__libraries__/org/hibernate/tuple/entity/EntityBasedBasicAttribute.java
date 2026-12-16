// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.BaselineAttributeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

@Deprecated(forRemoval = true)
public class EntityBasedBasicAttribute extends AbstractEntityBasedAttribute
{
    public EntityBasedBasicAttribute(final EntityPersister source, final SessionFactoryImplementor factory, final int attributeNumber, final String attributeName, final Type attributeType, final BaselineAttributeInformation baselineInfo) {
        super(source, factory, attributeNumber, attributeName, attributeType, baselineInfo);
    }
}
