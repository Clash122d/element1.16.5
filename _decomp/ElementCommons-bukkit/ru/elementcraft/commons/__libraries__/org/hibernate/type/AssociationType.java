// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface AssociationType extends Type
{
    ForeignKeyDirection getForeignKeyDirection();
    
    boolean useLHSPrimaryKey();
    
    String getLHSPropertyName();
    
    String getRHSUniqueKeyPropertyName();
    
    Joinable getAssociatedJoinable(final SessionFactoryImplementor p0) throws MappingException;
    
    String getAssociatedEntityName(final SessionFactoryImplementor p0) throws MappingException;
    
    boolean isAlwaysDirtyChecked();
}
