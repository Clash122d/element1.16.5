// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.walking.spi.AttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

@Deprecated(forRemoval = true)
public class StandardProperty extends AbstractNonIdentifierAttribute implements NonIdentifierAttribute
{
    public StandardProperty(final String name, final Type type, final boolean lazy, final boolean insertable, final boolean updateable, final boolean nullable, final boolean checkable, final boolean versionable, final CascadeStyle cascadeStyle, final FetchMode fetchMode) {
        super(null, null, -1, name, type, new BaselineAttributeInformation.Builder().setLazy(lazy).setInsertable(insertable).setUpdateable(updateable).setNullable(nullable).setDirtyCheckable(checkable).setVersionable(versionable).setCascadeStyle(cascadeStyle).setFetchMode(fetchMode).createInformation());
    }
}
