// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedEntityGraph;

public class NamedEntityGraphDefinition
{
    private final NamedEntityGraph annotation;
    private final String jpaEntityName;
    private final String entityName;
    private final String name;
    
    public NamedEntityGraphDefinition(final NamedEntityGraph annotation, final String jpaEntityName, final String entityName) {
        this.annotation = annotation;
        this.jpaEntityName = jpaEntityName;
        this.entityName = entityName;
        this.name = (StringHelper.isNotEmpty(annotation.name()) ? annotation.name() : jpaEntityName);
        if (this.name == null) {
            throw new IllegalArgumentException("Named entity graph name cannot be null");
        }
    }
    
    public String getRegisteredName() {
        return this.name;
    }
    
    public String getJpaEntityName() {
        return this.jpaEntityName;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public NamedEntityGraph getAnnotation() {
        return this.annotation;
    }
}
