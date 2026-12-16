// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ColumnTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;

public interface PropertyHolder
{
    String getClassName();
    
    String getEntityOwnerClassName();
    
    Table getTable();
    
    void addProperty(final Property p0, final XClass p1);
    
    void addProperty(final Property p0, final AnnotatedColumns p1, final XClass p2);
    
    KeyValue getIdentifier();
    
    boolean isOrWithinEmbeddedId();
    
    boolean isWithinElementCollection();
    
    PersistentClass getPersistentClass();
    
    boolean isComponent();
    
    boolean isEntity();
    
    void setParentProperty(final String p0);
    
    String getPath();
    
    Column[] getOverriddenColumn(final String p0);
    
    JoinColumn[] getOverriddenJoinColumn(final String p0);
    
    default ForeignKey getOverriddenForeignKey(final String propertyName) {
        return null;
    }
    
    ColumnTransformer getOverriddenColumnTransformer(final String p0);
    
    JoinTable getJoinTable(final XProperty p0);
    
    String getEntityName();
    
    Join addJoin(final JoinTable p0, final boolean p1);
    
    Join addJoin(final JoinTable p0, final Table p1, final boolean p2);
    
    boolean isInIdClass();
    
    void setInIdClass(final Boolean p0);
    
    void startingProperty(final XProperty p0);
    
    ConverterDescriptor resolveAttributeConverterDescriptor(final XProperty p0);
}
