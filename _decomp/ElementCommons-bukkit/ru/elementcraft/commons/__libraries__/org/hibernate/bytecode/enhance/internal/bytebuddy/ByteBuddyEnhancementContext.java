// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.util.stream.Collectors;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.UnsupportedEnhancementStrategy;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embedded;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.UnloadedField;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.UnloadedClass;
import java.util.Objects;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;

class ByteBuddyEnhancementContext
{
    private static final ElementMatcher.Junction<MethodDescription> IS_GETTER;
    private final EnhancementContext enhancementContext;
    private final ConcurrentHashMap<TypeDescription, Map<String, MethodDescription>> getterByTypeMap;
    private final ConcurrentHashMap<String, Object> locksMap;
    
    ByteBuddyEnhancementContext(final EnhancementContext enhancementContext) {
        this.getterByTypeMap = new ConcurrentHashMap<TypeDescription, Map<String, MethodDescription>>();
        this.locksMap = new ConcurrentHashMap<String, Object>();
        this.enhancementContext = Objects.requireNonNull(enhancementContext);
    }
    
    @Deprecated(forRemoval = true)
    public ClassLoader getLoadingClassLoader() {
        return this.enhancementContext.getLoadingClassLoader();
    }
    
    public boolean isEntityClass(final TypeDescription classDescriptor) {
        return this.enhancementContext.isEntityClass(new UnloadedTypeDescription(classDescriptor));
    }
    
    public boolean isCompositeClass(final TypeDescription classDescriptor) {
        return this.enhancementContext.isCompositeClass(new UnloadedTypeDescription(classDescriptor));
    }
    
    public boolean isMappedSuperclassClass(final TypeDescription classDescriptor) {
        return this.enhancementContext.isMappedSuperclassClass(new UnloadedTypeDescription(classDescriptor));
    }
    
    public boolean doDirtyCheckingInline(final TypeDescription classDescriptor) {
        return this.enhancementContext.doDirtyCheckingInline(new UnloadedTypeDescription(classDescriptor));
    }
    
    public boolean doExtendedEnhancement(final TypeDescription classDescriptor) {
        return this.enhancementContext.doExtendedEnhancement(new UnloadedTypeDescription(classDescriptor));
    }
    
    public boolean hasLazyLoadableAttributes(final TypeDescription classDescriptor) {
        return this.enhancementContext.hasLazyLoadableAttributes(new UnloadedTypeDescription(classDescriptor));
    }
    
    public boolean isPersistentField(final EnhancerImpl.AnnotatedFieldDescription field) {
        return this.enhancementContext.isPersistentField(field);
    }
    
    public boolean isCompositeField(final EnhancerImpl.AnnotatedFieldDescription field) {
        return this.isCompositeClass(field.getType().asErasure()) || field.hasAnnotation(Embedded.class);
    }
    
    public EnhancerImpl.AnnotatedFieldDescription[] order(final EnhancerImpl.AnnotatedFieldDescription[] persistentFields) {
        return (EnhancerImpl.AnnotatedFieldDescription[])this.enhancementContext.order(persistentFields);
    }
    
    public boolean isLazyLoadable(final EnhancerImpl.AnnotatedFieldDescription field) {
        return this.enhancementContext.isLazyLoadable(field);
    }
    
    public boolean isMappedCollection(final EnhancerImpl.AnnotatedFieldDescription field) {
        return this.enhancementContext.isMappedCollection(field);
    }
    
    public boolean doBiDirectionalAssociationManagement(final EnhancerImpl.AnnotatedFieldDescription field) {
        return this.enhancementContext.doBiDirectionalAssociationManagement(field);
    }
    
    public boolean isDiscoveredType(final TypeDescription typeDescription) {
        return this.enhancementContext.isDiscoveredType(new UnloadedTypeDescription(typeDescription));
    }
    
    public void registerDiscoveredType(final TypeDescription typeDescription, final Type.PersistenceType type) {
        this.enhancementContext.registerDiscoveredType(new UnloadedTypeDescription(typeDescription), type);
    }
    
    public UnsupportedEnhancementStrategy getUnsupportedEnhancementStrategy() {
        return this.enhancementContext.getUnsupportedEnhancementStrategy();
    }
    
    public void discoverCompositeTypes(final TypeDescription managedCtClass, final TypePool typePool) {
        if (this.isDiscoveredType(managedCtClass)) {
            return;
        }
        Type.PersistenceType determinedPersistenceType;
        if (this.isEntityClass(managedCtClass)) {
            determinedPersistenceType = Type.PersistenceType.ENTITY;
        }
        else if (this.isCompositeClass(managedCtClass)) {
            determinedPersistenceType = Type.PersistenceType.EMBEDDABLE;
        }
        else if (this.isMappedSuperclassClass(managedCtClass)) {
            determinedPersistenceType = Type.PersistenceType.MAPPED_SUPERCLASS;
        }
        else {
            determinedPersistenceType = Type.PersistenceType.BASIC;
        }
        this.registerDiscoveredType(managedCtClass, determinedPersistenceType);
        if (determinedPersistenceType != Type.PersistenceType.BASIC) {
            final EnhancerImpl.AnnotatedFieldDescription[] enhancedFields2;
            final EnhancerImpl.AnnotatedFieldDescription[] enhancedFields = enhancedFields2 = PersistentAttributeTransformer.collectPersistentFields(managedCtClass, this, typePool).getEnhancedFields();
            for (final EnhancerImpl.AnnotatedFieldDescription enhancedField : enhancedFields2) {
                final TypeDescription type = enhancedField.getType().asErasure();
                if (!type.isInterface() && enhancedField.hasAnnotation(Embedded.class)) {
                    this.registerDiscoveredType(type, Type.PersistenceType.EMBEDDABLE);
                }
                this.discoverCompositeTypes(type, typePool);
            }
        }
    }
    
    Optional<MethodDescription> resolveGetter(final FieldDescription fieldDescription) {
        final TypeDescription erasure = fieldDescription.getDeclaringType().asErasure();
        Map<String, MethodDescription> getters = this.getterByTypeMap.get(erasure);
        if (getters == null) {
            final String lockKey = erasure.toString();
            final Object candidateLock = new Object();
            final Object existingLock = this.locksMap.putIfAbsent(lockKey, candidateLock);
            final Object lock = (existingLock == null) ? candidateLock : existingLock;
            synchronized (lock) {
                getters = this.getterByTypeMap.get(erasure);
                if (getters == null) {
                    getters = MethodGraph.Compiler.DEFAULT.compile(erasure).listNodes().asMethodList().filter(ByteBuddyEnhancementContext.IS_GETTER).stream().collect(Collectors.toMap((Function<? super Object, ? extends String>)NamedElement::getActualName, (Function<? super Object, ? extends MethodDescription>)Function.identity()));
                    this.getterByTypeMap.put(erasure, getters);
                }
            }
        }
        final String capitalizedFieldName = Character.toUpperCase(fieldDescription.getName().charAt(0)) + fieldDescription.getName().substring(1);
        final MethodDescription getCandidate = getters.get("get" + capitalizedFieldName);
        final MethodDescription isCandidate = getters.get("is" + capitalizedFieldName);
        if (getCandidate == null) {
            return Optional.ofNullable(isCandidate);
        }
        if (isCandidate != null) {
            return Optional.empty();
        }
        return Optional.of(getCandidate);
    }
    
    static {
        IS_GETTER = ElementMatchers.isGetter();
    }
}
