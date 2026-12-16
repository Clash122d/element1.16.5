// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class NullableDiscriminatorColumnSecondPass implements SecondPass
{
    private final String rootEntityName;
    
    public NullableDiscriminatorColumnSecondPass(final String rootEntityName) {
        this.rootEntityName = rootEntityName;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        final PersistentClass rootPersistenceClass = persistentClasses.get(this.rootEntityName);
        if (this.hasNullDiscriminatorValue(rootPersistenceClass)) {
            for (final Selectable selectable : rootPersistenceClass.getDiscriminator().getSelectables()) {
                if (selectable instanceof Column) {
                    ((Column)selectable).setNullable(true);
                }
            }
        }
    }
    
    private boolean hasNullDiscriminatorValue(final PersistentClass rootPersistenceClass) {
        if (rootPersistenceClass.isDiscriminatorValueNull()) {
            return true;
        }
        for (final Subclass subclass : rootPersistenceClass.getSubclasses()) {
            if (subclass.isDiscriminatorValueNull()) {
                return true;
            }
        }
        return false;
    }
}
