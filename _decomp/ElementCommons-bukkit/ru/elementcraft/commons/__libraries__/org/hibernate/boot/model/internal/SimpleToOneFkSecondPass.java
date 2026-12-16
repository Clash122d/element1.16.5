// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ToOne;

public class SimpleToOneFkSecondPass extends FkSecondPass
{
    public SimpleToOneFkSecondPass(final ToOne value) {
        super(value, null);
    }
    
    @Override
    public String getReferencedEntityName() {
        return ((ToOne)this.value).getReferencedEntityName();
    }
    
    @Override
    public boolean isInPrimaryKey() {
        return false;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        this.value.createForeignKey();
    }
}
