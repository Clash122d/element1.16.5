// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;

@Deprecated(since = "6", forRemoval = true)
public interface OuterJoinLoadable extends Loadable, Joinable
{
    String selectFragment(final String p0, final String p1);
    
    int countSubclassProperties();
    
    FetchMode getFetchMode(final int p0);
    
    CascadeStyle getCascadeStyle(final int p0);
    
    boolean isDefinedOnSubclass(final int p0);
    
    Type getSubclassPropertyType(final int p0);
    
    String getSubclassPropertyName(final int p0);
    
    boolean isSubclassPropertyNullable(final int p0);
    
    String[] getSubclassPropertyColumnNames(final int p0);
    
    String getSubclassPropertyTableName(final int p0);
    
    default String getAttributeMutationTableName(final int attributeIndex) {
        return this.getSubclassPropertyTableName(attributeIndex);
    }
    
    String[] toColumns(final String p0, final int p1);
    
    String fromTableFragment(final String p0);
    
    String[] getPropertyColumnNames(final String p0);
    
    String getPropertyTableName(final String p0);
    
    EntityType getEntityType();
}
