// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class TypeDefinitionRegistryStandardImpl implements TypeDefinitionRegistry
{
    private static final Logger log;
    private final TypeDefinitionRegistry parent;
    private final Map<String, TypeDefinition> typeDefinitionMap;
    
    public TypeDefinitionRegistryStandardImpl() {
        this(null);
    }
    
    public TypeDefinitionRegistryStandardImpl(final TypeDefinitionRegistry parent) {
        this.typeDefinitionMap = new HashMap<String, TypeDefinition>();
        this.parent = parent;
    }
    
    @Override
    public TypeDefinition resolve(final String typeName) {
        final TypeDefinition localDefinition = this.typeDefinitionMap.get(typeName);
        if (localDefinition != null) {
            return localDefinition;
        }
        if (this.parent != null) {
            return this.parent.resolve(typeName);
        }
        return null;
    }
    
    @Override
    public TypeDefinition resolveAutoApplied(final BasicJavaType<?> jtd) {
        if (jtd.getJavaType() == null) {
            return null;
        }
        return this.typeDefinitionMap.get(jtd.getTypeName());
    }
    
    @Override
    public TypeDefinitionRegistry register(final TypeDefinition typeDefinition) {
        return this.register(typeDefinition, DuplicationStrategy.OVERWRITE);
    }
    
    @Override
    public TypeDefinitionRegistry register(final TypeDefinition typeDefinition, final DuplicationStrategy duplicationStrategy) {
        if (typeDefinition == null) {
            throw new IllegalArgumentException("TypeDefinition to register cannot be null");
        }
        if (typeDefinition.getTypeImplementorClass() == null) {
            throw new IllegalArgumentException("TypeDefinition to register cannot define null #typeImplementorClass");
        }
        if (!StringHelper.isEmpty(typeDefinition.getName())) {
            this.register(typeDefinition.getName(), typeDefinition, duplicationStrategy);
        }
        if (typeDefinition.getRegistrationKeys() != null) {
            for (final String registrationKey : typeDefinition.getRegistrationKeys()) {
                this.register(registrationKey, typeDefinition, duplicationStrategy);
            }
        }
        return this;
    }
    
    private void register(final String name, final TypeDefinition typeDefinition, final DuplicationStrategy duplicationStrategy) {
        if (duplicationStrategy == DuplicationStrategy.KEEP) {
            if (!this.typeDefinitionMap.containsKey(name)) {
                this.typeDefinitionMap.put(name, typeDefinition);
            }
        }
        else {
            final TypeDefinition existing = this.typeDefinitionMap.put(name, typeDefinition);
            if (existing != null && existing != typeDefinition) {
                if (duplicationStrategy != DuplicationStrategy.OVERWRITE) {
                    throw new IllegalArgumentException(String.format(Locale.ROOT, "Attempted to overwrite registration [%s] for type definition.", name));
                }
                TypeDefinitionRegistryStandardImpl.log.debugf("Overwrote existing registration [%s] for type definition.", name);
            }
        }
    }
    
    @Override
    public Map<String, TypeDefinition> copyRegistrationMap() {
        return new HashMap<String, TypeDefinition>(this.typeDefinitionMap);
    }
    
    static {
        log = Logger.getLogger(TypeDefinitionRegistryStandardImpl.class);
    }
}
