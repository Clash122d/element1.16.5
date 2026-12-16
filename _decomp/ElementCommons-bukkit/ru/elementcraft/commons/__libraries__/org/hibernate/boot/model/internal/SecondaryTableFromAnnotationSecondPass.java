// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class SecondaryTableFromAnnotationSecondPass implements SecondPass
{
    private final EntityBinder entityBinder;
    private final PropertyHolder propertyHolder;
    private final XAnnotatedElement annotatedClass;
    
    public SecondaryTableFromAnnotationSecondPass(final EntityBinder entityBinder, final PropertyHolder propertyHolder, final XAnnotatedElement annotatedClass) {
        this.entityBinder = entityBinder;
        this.propertyHolder = propertyHolder;
        this.annotatedClass = annotatedClass;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        this.entityBinder.finalSecondaryTableFromAnnotationBinding(this.propertyHolder);
    }
}
