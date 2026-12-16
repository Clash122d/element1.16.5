// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.walking.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.BaselineAttributeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.component.AbstractCompositionAttribute;

@Deprecated(forRemoval = true)
public class EntityBasedCompositionAttribute extends AbstractCompositionAttribute
{
    public EntityBasedCompositionAttribute(final EntityPersister source, final SessionFactoryImplementor factory, final int attributeNumber, final String attributeName, final CompositeType attributeType, final BaselineAttributeInformation baselineInfo) {
        super(source, factory, attributeNumber, attributeName, attributeType, 0, baselineInfo);
    }
    
    @Override
    protected EntityPersister locateOwningPersister() {
        return (EntityPersister)this.getSource();
    }
}
