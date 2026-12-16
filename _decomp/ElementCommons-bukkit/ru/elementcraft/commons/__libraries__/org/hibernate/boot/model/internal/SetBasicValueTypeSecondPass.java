// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class SetBasicValueTypeSecondPass implements SecondPass
{
    private final BasicValueBinder binder;
    
    public SetBasicValueTypeSecondPass(final BasicValueBinder val) {
        this.binder = val;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        this.binder.fillSimpleValue();
    }
}
