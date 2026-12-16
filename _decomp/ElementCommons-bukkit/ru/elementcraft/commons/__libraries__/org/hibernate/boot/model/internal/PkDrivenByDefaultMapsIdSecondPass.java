// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;

public class PkDrivenByDefaultMapsIdSecondPass extends FkSecondPass
{
    private final String referencedEntityName;
    private final AnnotatedJoinColumns columns;
    private final SimpleValue value;
    
    public PkDrivenByDefaultMapsIdSecondPass(final String referencedEntityName, final AnnotatedJoinColumns columns, final SimpleValue value) {
        super(value, columns);
        this.referencedEntityName = referencedEntityName;
        this.columns = columns;
        this.value = value;
    }
    
    @Override
    public String getReferencedEntityName() {
        return this.referencedEntityName;
    }
    
    @Override
    public boolean isInPrimaryKey() {
        return true;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        final PersistentClass referencedEntity = persistentClasses.get(this.referencedEntityName);
        if (referencedEntity == null) {
            throw new AnnotationException("Unknown entity name '" + this.referencedEntityName);
        }
        TableBinder.linkJoinColumnWithValueOverridingNameIfImplicit(referencedEntity, referencedEntity.getKey(), this.columns, this.value);
    }
}
