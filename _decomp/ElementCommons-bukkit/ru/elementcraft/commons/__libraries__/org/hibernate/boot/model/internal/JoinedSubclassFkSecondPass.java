// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.JoinedSubclass;

public class JoinedSubclassFkSecondPass extends FkSecondPass
{
    private final JoinedSubclass entity;
    private final MetadataBuildingContext buildingContext;
    
    public JoinedSubclassFkSecondPass(final JoinedSubclass entity, final AnnotatedJoinColumns inheritanceJoinedColumns, final SimpleValue key, final MetadataBuildingContext buildingContext) {
        super(key, inheritanceJoinedColumns);
        this.entity = entity;
        this.buildingContext = buildingContext;
    }
    
    @Override
    public String getReferencedEntityName() {
        return this.entity.getSuperclass().getEntityName();
    }
    
    @Override
    public boolean isInPrimaryKey() {
        return true;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        TableBinder.bindForeignKey(this.entity.getSuperclass(), this.entity, this.columns, this.value, false, this.buildingContext);
    }
}
