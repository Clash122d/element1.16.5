// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TypeContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.JavaTypeDescriptor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.JavaTypeDescriptorResolvable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;

public class HibernateTypeSourceImpl implements HibernateTypeSource, JavaTypeDescriptorResolvable
{
    private final String name;
    private final Map<String, String> parameters;
    private JavaTypeDescriptor javaTypeDescriptor;
    
    public HibernateTypeSourceImpl(final TypeContainer typeContainer) {
        if (typeContainer.getTypeAttribute() != null) {
            this.name = typeContainer.getTypeAttribute();
            this.parameters = null;
        }
        else if (typeContainer.getType() != null) {
            this.name = typeContainer.getType().getName();
            this.parameters = Helper.extractParameters(typeContainer.getType().getConfigParameters());
        }
        else {
            this.name = null;
            this.parameters = null;
        }
    }
    
    public HibernateTypeSourceImpl(final String name) {
        this(name, Collections.emptyMap());
    }
    
    public HibernateTypeSourceImpl(final String name, final Map<String, String> parameters) {
        this.name = name;
        this.parameters = parameters;
    }
    
    public HibernateTypeSourceImpl(final JavaTypeDescriptor javaTypeDescriptor) {
        this(null, javaTypeDescriptor);
    }
    
    public HibernateTypeSourceImpl(final String name, final JavaTypeDescriptor javaTypeDescriptor) {
        this(name);
        this.javaTypeDescriptor = javaTypeDescriptor;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public Map<String, String> getParameters() {
        return this.parameters;
    }
    
    @Override
    public JavaTypeDescriptor getJavaType() {
        return this.javaTypeDescriptor;
    }
    
    @Override
    public void resolveJavaTypeDescriptor(final JavaTypeDescriptor descriptor) {
        if (this.javaTypeDescriptor != null && this.javaTypeDescriptor != descriptor) {
            throw new IllegalStateException("Attempt to resolve an already resolved JavaType");
        }
        this.javaTypeDescriptor = descriptor;
    }
}
