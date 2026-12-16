// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.UnloadedField;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Managed;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.VersionMismatchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Version;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.UnsupportedEnhancementStrategy;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EmbeddedId;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Access;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedMappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker.CompositeOwnerTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedComposite;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.StubMethod;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.FieldAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExtendedSelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker.DirtyTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.FixedValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementInfo;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import java.lang.annotation.Annotation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy.ByteBuddyState;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.Enhancer;

public class EnhancerImpl implements Enhancer
{
    private static final CoreMessageLogger log;
    protected final ByteBuddyEnhancementContext enhancementContext;
    private final ByteBuddyState byteBuddyState;
    private final EnhancerClassLocator typePool;
    private final EnhancerImplConstants constants;
    private static final Set<String> IGNORED_PERSISTENCE_ANNOTATIONS;
    
    public EnhancerImpl(final EnhancementContext enhancementContext, final ByteBuddyState byteBuddyState) {
        this(enhancementContext, byteBuddyState, ModelTypePool.buildModelTypePool(enhancementContext.getLoadingClassLoader()));
    }
    
    public EnhancerImpl(final EnhancementContext enhancementContext, final ByteBuddyState byteBuddyState, final EnhancerClassLocator classLocator) {
        this.enhancementContext = new ByteBuddyEnhancementContext(enhancementContext);
        this.byteBuddyState = Objects.requireNonNull(byteBuddyState);
        this.typePool = Objects.requireNonNull(classLocator);
        this.constants = byteBuddyState.getEnhancerConstants();
    }
    
    @Override
    public byte[] enhance(final String className, final byte[] originalBytes) throws EnhancementException {
        final String safeClassName = className.replace('/', '.');
        this.typePool.registerClassNameAndBytes(safeClassName, originalBytes);
        try {
            final TypeDescription typeDescription = this.typePool.describe(safeClassName).resolve();
            return this.byteBuddyState.rewrite((TypePool)this.typePool, safeClassName, byteBuddy -> this.doEnhance(() -> byteBuddy.ignore(ElementMatchers.isDefaultFinalizer()).redefine(typeDescription, this.typePool.asClassFileLocator()).annotateType(this.constants.HIBERNATE_VERSION_ANNOTATION), typeDescription));
        }
        catch (final EnhancementException e) {
            throw e;
        }
        catch (final RuntimeException e2) {
            throw new EnhancementException("Failed to enhance class " + className, (Throwable)e2);
        }
        finally {
            this.typePool.deregisterClassNameAndBytes(safeClassName);
        }
    }
    
    @Override
    public void discoverTypes(final String className, final byte[] originalBytes) {
        if (originalBytes != null) {
            this.typePool.registerClassNameAndBytes(className, originalBytes);
        }
        try {
            final TypeDescription typeDescription = this.typePool.describe(className).resolve();
            this.enhancementContext.registerDiscoveredType(typeDescription, Type.PersistenceType.ENTITY);
            this.enhancementContext.discoverCompositeTypes(typeDescription, this.typePool);
        }
        catch (final RuntimeException e) {
            throw new EnhancementException("Failed to discover types for class " + className, (Throwable)e);
        }
        finally {
            this.typePool.deregisterClassNameAndBytes(className);
        }
    }
    
    private DynamicType.Builder<?> doEnhance(final Supplier<DynamicType.Builder<?>> builderSupplier, final TypeDescription managedCtClass) {
        if (managedCtClass.getDeclaredAnnotations().isAnnotationPresent(EnhancementInfo.class)) {
            verifyVersions(managedCtClass, this.enhancementContext);
            EnhancerImpl.log.debugf("Skipping enhancement of [%s]: it's already annotated with @EnhancementInfo", managedCtClass.getName());
            return null;
        }
        if (managedCtClass.isInterface()) {
            EnhancerImpl.log.debugf("Skipping enhancement of [%s]: it's an interface", managedCtClass.getName());
            return null;
        }
        if (managedCtClass.isRecord()) {
            EnhancerImpl.log.debugf("Skipping enhancement of [%s]: it's a record", managedCtClass.getName());
            return null;
        }
        if (this.alreadyEnhanced(managedCtClass)) {
            verifyVersions(managedCtClass, this.enhancementContext);
            EnhancerImpl.log.debugf("Skipping enhancement of [%s]: it's already implementing 'Managed'", managedCtClass.getName());
            return null;
        }
        if (this.enhancementContext.isEntityClass(managedCtClass)) {
            if (checkUnsupportedAttributeNaming(managedCtClass, this.enhancementContext)) {
                return null;
            }
            EnhancerImpl.log.debugf("Enhancing [%s] as Entity", managedCtClass.getName());
            DynamicType.Builder<?> builder = builderSupplier.get();
            builder = builder.implement(ManagedEntity.class).defineMethod("$$_hibernate_getEntityInstance", this.constants.TypeObject, this.constants.methodModifierPUBLIC).intercept(FixedValue.self());
            builder = this.addFieldWithGetterAndSetter(builder, this.constants.TypeEntityEntry, "$$_hibernate_entityEntryHolder", "$$_hibernate_getEntityEntry", "$$_hibernate_setEntityEntry");
            builder = this.addFieldWithGetterAndSetter(builder, this.constants.TypeManagedEntity, "$$_hibernate_previousManagedEntity", "$$_hibernate_getPreviousManagedEntity", "$$_hibernate_setPreviousManagedEntity");
            builder = this.addFieldWithGetterAndSetter(builder, this.constants.TypeManagedEntity, "$$_hibernate_nextManagedEntity", "$$_hibernate_getNextManagedEntity", "$$_hibernate_setNextManagedEntity");
            builder = this.addFieldWithGetterAndSetter(builder, this.constants.TypeBooleanPrimitive, "$$_hibernate_useTracker", "$$_hibernate_useTracker", "$$_hibernate_setUseTracker");
            builder = this.addInterceptorHandling(builder, managedCtClass);
            if (this.enhancementContext.doDirtyCheckingInline(managedCtClass)) {
                final List<AnnotatedFieldDescription> collectionFields = this.collectCollectionFields(managedCtClass);
                if (collectionFields.isEmpty()) {
                    builder = builder.implement(SelfDirtinessTracker.class).defineField("$$_hibernate_tracker", DirtyTracker.class, this.constants.fieldModifierPRIVATE_TRANSIENT).annotateField(this.constants.TRANSIENT_ANNOTATION).defineMethod("$$_hibernate_trackChange", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).withParameters(String.class).intercept(this.constants.implementationTrackChange).defineMethod("$$_hibernate_getDirtyAttributes", this.constants.Type_Array_String, this.constants.methodModifierPUBLIC).intercept(this.constants.implementationGetDirtyAttributesWithoutCollections).defineMethod("$$_hibernate_hasDirtyAttributes", this.constants.TypeBooleanPrimitive, this.constants.methodModifierPUBLIC).intercept(this.constants.implementationAreFieldsDirtyWithoutCollections).defineMethod("$$_hibernate_clearDirtyAttributes", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).intercept(this.constants.implementationClearDirtyAttributesWithoutCollections).defineMethod("$$_hibernate_suspendDirtyTracking", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).withParameters(this.constants.TypeBooleanPrimitive).intercept(this.constants.implementationSuspendDirtyTracking).defineMethod("$$_hibernate_getCollectionTracker", this.constants.TypeCollectionTracker, this.constants.methodModifierPUBLIC).intercept(this.constants.implementationGetCollectionTrackerWithoutCollections);
                }
                else {
                    builder = builder.implement(ExtendedSelfDirtinessTracker.class).defineField("$$_hibernate_tracker", DirtyTracker.class, this.constants.fieldModifierPRIVATE_TRANSIENT).annotateField(this.constants.TRANSIENT_ANNOTATION).defineField("$$_hibernate_collectionTracker", this.constants.TypeCollectionTracker, this.constants.fieldModifierPRIVATE_TRANSIENT).annotateField(this.constants.TRANSIENT_ANNOTATION).defineMethod("$$_hibernate_trackChange", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).withParameters(String.class).intercept(this.constants.implementationTrackChange).defineMethod("$$_hibernate_getDirtyAttributes", this.constants.Type_Array_String, this.constants.methodModifierPUBLIC).intercept(this.constants.implementationGetDirtyAttributes).defineMethod("$$_hibernate_hasDirtyAttributes", this.constants.TypeBooleanPrimitive, this.constants.methodModifierPUBLIC).intercept(this.constants.implementationAreFieldsDirty).defineMethod("$$_hibernate_clearDirtyAttributes", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).intercept(this.constants.implementationClearDirtyAttributes).defineMethod("$$_hibernate_suspendDirtyTracking", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).withParameters(this.constants.TypeBooleanPrimitive).intercept(this.constants.implementationSuspendDirtyTracking).defineMethod("$$_hibernate_getCollectionTracker", this.constants.TypeCollectionTracker, this.constants.methodModifierPUBLIC).intercept(FieldAccessor.ofField("$$_hibernate_collectionTracker"));
                    Implementation isDirty = StubMethod.INSTANCE;
                    Implementation getDirtyNames = StubMethod.INSTANCE;
                    Implementation clearDirtyNames = StubMethod.INSTANCE;
                    for (final AnnotatedFieldDescription collectionField : collectionFields) {
                        final String collectionFieldName = collectionField.getName();
                        Class adviceIsDirty;
                        Class adviceGetDirtyNames;
                        Class adviceClearDirtyNames;
                        if (collectionField.getType().asErasure().isAssignableTo(Map.class)) {
                            adviceIsDirty = CodeTemplates.MapAreCollectionFieldsDirty.class;
                            adviceGetDirtyNames = CodeTemplates.MapGetCollectionFieldDirtyNames.class;
                            adviceClearDirtyNames = CodeTemplates.MapGetCollectionClearDirtyNames.class;
                        }
                        else {
                            adviceIsDirty = CodeTemplates.CollectionAreCollectionFieldsDirty.class;
                            adviceGetDirtyNames = CodeTemplates.CollectionGetCollectionFieldDirtyNames.class;
                            adviceClearDirtyNames = CodeTemplates.CollectionGetCollectionClearDirtyNames.class;
                        }
                        if (collectionField.isVisibleTo(managedCtClass)) {
                            final FieldDescription fieldDescription = collectionField.getFieldDescription();
                            isDirty = Advice.withCustomMapping().bind(CodeTemplates.FieldName.class, collectionFieldName).bind(CodeTemplates.FieldValue.class, fieldDescription).to(adviceIsDirty, this.constants.adviceLocator).wrap(isDirty);
                            getDirtyNames = Advice.withCustomMapping().bind(CodeTemplates.FieldName.class, collectionFieldName).bind(CodeTemplates.FieldValue.class, fieldDescription).to(adviceGetDirtyNames, this.constants.adviceLocator).wrap(getDirtyNames);
                            clearDirtyNames = Advice.withCustomMapping().bind(CodeTemplates.FieldName.class, collectionFieldName).bind(CodeTemplates.FieldValue.class, fieldDescription).to(adviceClearDirtyNames, this.constants.adviceLocator).wrap(clearDirtyNames);
                        }
                        else {
                            final CodeTemplates.GetterMapping getterMapping = new CodeTemplates.GetterMapping(collectionField.getFieldDescription());
                            isDirty = Advice.withCustomMapping().bind(CodeTemplates.FieldName.class, collectionFieldName).bind(CodeTemplates.FieldValue.class, getterMapping).to(adviceIsDirty, this.constants.adviceLocator).wrap(isDirty);
                            getDirtyNames = Advice.withCustomMapping().bind(CodeTemplates.FieldName.class, collectionFieldName).bind(CodeTemplates.FieldValue.class, getterMapping).to(adviceGetDirtyNames, this.constants.adviceLocator).wrap(getDirtyNames);
                            clearDirtyNames = Advice.withCustomMapping().bind(CodeTemplates.FieldName.class, collectionFieldName).bind(CodeTemplates.FieldValue.class, getterMapping).to(adviceClearDirtyNames, this.constants.adviceLocator).wrap(clearDirtyNames);
                        }
                    }
                    if (this.enhancementContext.hasLazyLoadableAttributes(managedCtClass)) {
                        clearDirtyNames = this.constants.adviceInitializeLazyAttributeLoadingInterceptor.wrap(clearDirtyNames);
                    }
                    builder = builder.defineMethod("$$_hibernate_areCollectionFieldsDirty", this.constants.TypeBooleanPrimitive, this.constants.methodModifierPUBLIC).intercept(isDirty).defineMethod("$$_hibernate_getCollectionFieldDirtyNames", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).withParameters(DirtyTracker.class).intercept(getDirtyNames).defineMethod("$$_hibernate_clearDirtyCollectionNames", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).intercept(Advice.withCustomMapping().to(CodeTemplates.ClearDirtyCollectionNames.class, this.constants.adviceLocator).wrap(StubMethod.INSTANCE)).defineMethod("$$_hibernate_removeDirtyFields", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).withParameters(LazyAttributeLoadingInterceptor.class).intercept(clearDirtyNames);
                }
            }
            return this.createTransformer(managedCtClass).applyTo(builder);
        }
        else if (this.enhancementContext.isCompositeClass(managedCtClass)) {
            if (checkUnsupportedAttributeNaming(managedCtClass, this.enhancementContext)) {
                return null;
            }
            EnhancerImpl.log.debugf("Enhancing [%s] as Composite", managedCtClass.getName());
            DynamicType.Builder<?> builder = builderSupplier.get();
            builder = builder.implement(ManagedComposite.class);
            builder = this.addInterceptorHandling(builder, managedCtClass);
            if (this.enhancementContext.doDirtyCheckingInline(managedCtClass)) {
                builder = builder.implement(CompositeTracker.class).defineField("$$_hibernate_compositeOwners", CompositeOwnerTracker.class, this.constants.fieldModifierPRIVATE_TRANSIENT).annotateField(this.constants.TRANSIENT_ANNOTATION).defineMethod("$$_hibernate_setOwner", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).withParameters(String.class, CompositeOwner.class).intercept(this.constants.implementationSetOwner).defineMethod("$$_hibernate_clearOwner", this.constants.TypeVoid, this.constants.methodModifierPUBLIC).withParameters(String.class).intercept(this.constants.implementationClearOwner);
            }
            return this.createTransformer(managedCtClass).applyTo(builder);
        }
        else if (this.enhancementContext.isMappedSuperclassClass(managedCtClass)) {
            if (checkUnsupportedAttributeNaming(managedCtClass, this.enhancementContext)) {
                return null;
            }
            EnhancerImpl.log.debugf("Enhancing [%s] as MappedSuperclass", managedCtClass.getName());
            DynamicType.Builder<?> builder = builderSupplier.get();
            builder = builder.implement(ManagedMappedSuperclass.class);
            return this.createTransformer(managedCtClass).applyTo(builder);
        }
        else {
            if (this.enhancementContext.doExtendedEnhancement(managedCtClass)) {
                EnhancerImpl.log.debugf("Extended enhancement of [%s]", managedCtClass.getName());
                return this.createTransformer(managedCtClass).applyExtended(builderSupplier.get());
            }
            EnhancerImpl.log.debugf("Skipping enhancement of [%s]: not entity or composite", managedCtClass.getName());
            return null;
        }
    }
    
    private static AccessType determineDefaultAccessType(final TypeDefinition typeDefinition) {
        for (TypeDefinition candidate = typeDefinition; candidate != null && !candidate.represents(Object.class); candidate = candidate.getSuperClass()) {
            final AnnotationList annotations = candidate.asErasure().getDeclaredAnnotations();
            if (hasMappingAnnotation(annotations)) {
                final AnnotationDescription.Loadable<Access> access = annotations.ofType(Access.class);
                if (access != null) {
                    return access.load().value();
                }
            }
        }
        for (TypeDefinition candidate = typeDefinition; candidate != null && !candidate.represents(Object.class); candidate = candidate.getSuperClass()) {
            final AnnotationList annotations = candidate.asErasure().getDeclaredAnnotations();
            if (hasMappingAnnotation(annotations)) {
                for (final FieldDescription ctField : candidate.getDeclaredFields()) {
                    if (!Modifier.isStatic(ctField.getModifiers())) {
                        final AnnotationList annotationList = ctField.getDeclaredAnnotations();
                        if (annotationList.isAnnotationPresent(Id.class) || annotationList.isAnnotationPresent(EmbeddedId.class)) {
                            return AccessType.FIELD;
                        }
                        continue;
                    }
                }
            }
        }
        return AccessType.PROPERTY;
    }
    
    private static AccessType determineAccessType(final AnnotationSource annotationSource, final AccessType defaultAccessType) {
        final AnnotationDescription.Loadable<Access> access = annotationSource.getDeclaredAnnotations().ofType(Access.class);
        return (access != null) ? access.load().value() : defaultAccessType;
    }
    
    private static boolean hasMappingAnnotation(final AnnotationList annotations) {
        return annotations.isAnnotationPresent(Entity.class) || annotations.isAnnotationPresent(MappedSuperclass.class) || annotations.isAnnotationPresent(Embeddable.class);
    }
    
    private static boolean hasPersistenceAnnotation(final AnnotationList annotations) {
        boolean found = false;
        for (final AnnotationDescription annotation : annotations) {
            final String annotationName = annotation.getAnnotationType().getName();
            if (annotationName.startsWith("ru.elementcraft.commons.__libraries__.jakarta.persistence")) {
                if (annotationName.equals("ru.elementcraft.commons.__libraries__.jakarta.persistence.Transient")) {
                    return false;
                }
                if (found || EnhancerImpl.IGNORED_PERSISTENCE_ANNOTATIONS.contains(annotationName)) {
                    continue;
                }
                found = true;
            }
        }
        return found;
    }
    
    private static boolean checkUnsupportedAttributeNaming(final TypeDescription managedCtClass, final ByteBuddyEnhancementContext enhancementContext) {
        final UnsupportedEnhancementStrategy strategy = enhancementContext.getUnsupportedEnhancementStrategy();
        if (UnsupportedEnhancementStrategy.LEGACY.equals(strategy)) {
            return false;
        }
        final AccessType defaultAccessType = determineDefaultAccessType(managedCtClass);
        final MethodList<?> methods = MethodGraph.Compiler.DEFAULT.compile((TypeDefinition)managedCtClass).listNodes().asMethodList().filter(ElementMatchers.isGetter().or((ElementMatcher<? super Object>)ElementMatchers.isSetter()));
        for (final MethodDescription methodDescription : methods) {
            if (determineAccessType(methodDescription, defaultAccessType) != AccessType.PROPERTY) {
                continue;
            }
            final String methodName = methodDescription.getActualName();
            String methodFieldName;
            if (methodName.startsWith("get") || methodName.startsWith("set")) {
                methodFieldName = methodName.substring(3);
            }
            else {
                assert methodName.startsWith("is");
                methodFieldName = methodName.substring(2);
            }
            methodFieldName = getJavaBeansFieldName(methodFieldName);
            if (methodFieldName == null || !hasPersistenceAnnotation(methodDescription.getDeclaredAnnotations())) {
                continue;
            }
            boolean propertyNameMatchesFieldName = false;
            for (final FieldDescription field : methodDescription.getDeclaringType().getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    final AnnotatedFieldDescription annotatedField = new AnnotatedFieldDescription(enhancementContext, field);
                    if (enhancementContext.isPersistentField(annotatedField) && methodFieldName.equals(field.getActualName())) {
                        propertyNameMatchesFieldName = true;
                        break;
                    }
                    continue;
                }
            }
            if (propertyNameMatchesFieldName) {
                continue;
            }
            switch (strategy) {
                case SKIP: {
                    EnhancerImpl.log.debugf("Skipping enhancement of [%s] because no field named [%s] could be found for property accessor method [%s]. To fix this, make sure all property accessor methods have a matching field.", managedCtClass.getName(), methodFieldName, methodDescription.getName());
                    return true;
                }
                case FAIL: {
                    throw new EnhancementException(String.format("Enhancement of [%s] failed because no field named [%s] could be found for property accessor method [%s]. To fix this, make sure all property accessor methods have a matching field.", managedCtClass.getName(), methodFieldName, methodDescription.getName()));
                }
                default: {
                    throw new AssertionFailure("Unexpected strategy at this point: " + strategy);
                }
            }
        }
        return false;
    }
    
    private static String getJavaBeansFieldName(final String name) {
        if (name.isEmpty()) {
            return null;
        }
        if (name.length() > 1 && Character.isUpperCase(name.charAt(1)) && Character.isUpperCase(name.charAt(0))) {
            return name;
        }
        final char[] chars = name.toCharArray();
        chars[0] = Character.toLowerCase(chars[0]);
        return new String(chars);
    }
    
    private static void verifyVersions(final TypeDescription managedCtClass, final ByteBuddyEnhancementContext enhancementContext) {
        final AnnotationDescription.Loadable<EnhancementInfo> existingInfo = managedCtClass.getDeclaredAnnotations().ofType(EnhancementInfo.class);
        if (existingInfo == null) {
            return;
        }
        final String enhancementVersion = extractVersion(existingInfo);
        if (!Version.getVersionString().equals(enhancementVersion)) {
            throw new VersionMismatchException(managedCtClass, enhancementVersion, Version.getVersionString());
        }
    }
    
    private static String extractVersion(final AnnotationDescription.Loadable<EnhancementInfo> annotation) {
        return annotation.load().version();
    }
    
    private PersistentAttributeTransformer createTransformer(final TypeDescription typeDescription) {
        return PersistentAttributeTransformer.collectPersistentFields(typeDescription, this.enhancementContext, this.typePool);
    }
    
    private boolean alreadyEnhanced(final TypeDescription managedCtClass) {
        for (final TypeDescription.Generic declaredInterface : managedCtClass.getInterfaces()) {
            if (declaredInterface.asErasure().isAssignableTo(Managed.class)) {
                return true;
            }
        }
        return false;
    }
    
    private DynamicType.Builder<?> addInterceptorHandling(DynamicType.Builder<?> builder, final TypeDescription managedCtClass) {
        if (this.enhancementContext.hasLazyLoadableAttributes(managedCtClass)) {
            EnhancerImpl.log.debugf("Weaving in PersistentAttributeInterceptable implementation on [%s]", managedCtClass.getName());
            builder = builder.implement(PersistentAttributeInterceptable.class);
            builder = this.addFieldWithGetterAndSetter(builder, this.constants.TypePersistentAttributeInterceptor, "$$_hibernate_attributeInterceptor", "$$_hibernate_getInterceptor", "$$_hibernate_setInterceptor");
        }
        return builder;
    }
    
    private DynamicType.Builder<?> addFieldWithGetterAndSetter(final DynamicType.Builder<?> builder, final TypeDefinition type, final String fieldName, final String getterName, final String setterName) {
        return builder.defineField(fieldName, type, this.constants.fieldModifierPRIVATE_TRANSIENT).annotateField(this.constants.TRANSIENT_ANNOTATION).defineMethod(getterName, type, this.constants.methodModifierPUBLIC).intercept(FieldAccessor.ofField(fieldName)).defineMethod(setterName, this.constants.TypeVoid, this.constants.methodModifierPUBLIC).withParameters(type).intercept(FieldAccessor.ofField(fieldName));
    }
    
    private List<AnnotatedFieldDescription> collectCollectionFields(final TypeDescription managedCtClass) {
        final List<AnnotatedFieldDescription> collectionList = new ArrayList<AnnotatedFieldDescription>();
        for (final FieldDescription ctField : managedCtClass.getDeclaredFields()) {
            if (!Modifier.isStatic(ctField.getModifiers())) {
                if (ctField.getName().startsWith("$$_hibernate_")) {
                    continue;
                }
                final AnnotatedFieldDescription annotatedField = new AnnotatedFieldDescription(this.enhancementContext, ctField);
                if (!this.enhancementContext.isPersistentField(annotatedField) || !this.enhancementContext.isMappedCollection(annotatedField) || (!ctField.getType().asErasure().isAssignableTo(Collection.class) && !ctField.getType().asErasure().isAssignableTo(Map.class))) {
                    continue;
                }
                collectionList.add(annotatedField);
            }
        }
        if (!this.enhancementContext.isMappedSuperclassClass(managedCtClass)) {
            collectionList.addAll(this.collectInheritCollectionFields(managedCtClass));
        }
        return collectionList;
    }
    
    private Collection<AnnotatedFieldDescription> collectInheritCollectionFields(final TypeDefinition managedCtClass) {
        final TypeDefinition managedCtSuperclass = managedCtClass.getSuperClass();
        if (managedCtSuperclass == null || managedCtSuperclass.represents(Object.class)) {
            return (Collection<AnnotatedFieldDescription>)Collections.emptyList();
        }
        if (!this.enhancementContext.isMappedSuperclassClass(managedCtSuperclass.asErasure())) {
            return this.collectInheritCollectionFields(managedCtSuperclass.asErasure());
        }
        final List<AnnotatedFieldDescription> collectionList = new ArrayList<AnnotatedFieldDescription>();
        for (final FieldDescription ctField : managedCtSuperclass.getDeclaredFields()) {
            if (!Modifier.isStatic(ctField.getModifiers())) {
                final AnnotatedFieldDescription annotatedField = new AnnotatedFieldDescription(this.enhancementContext, ctField);
                if (!this.enhancementContext.isPersistentField(annotatedField) || !this.enhancementContext.isMappedCollection(annotatedField) || (!ctField.getType().asErasure().isAssignableTo(Collection.class) && !ctField.getType().asErasure().isAssignableTo(Map.class))) {
                    continue;
                }
                collectionList.add(annotatedField);
            }
        }
        collectionList.addAll(this.collectInheritCollectionFields(managedCtSuperclass));
        return collectionList;
    }
    
    static String capitalize(final String value) {
        return Character.toUpperCase(value.charAt(0)) + value.substring(1);
    }
    
    static {
        log = CoreLogging.messageLogger(Enhancer.class);
        IGNORED_PERSISTENCE_ANNOTATIONS = Set.of("ru.elementcraft.commons.__libraries__.jakarta.persistence.PostLoad", "ru.elementcraft.commons.__libraries__.jakarta.persistence.PostPersist", "ru.elementcraft.commons.__libraries__.jakarta.persistence.PostRemove", "ru.elementcraft.commons.__libraries__.jakarta.persistence.PostUpdate", "ru.elementcraft.commons.__libraries__.jakarta.persistence.PrePersist", "ru.elementcraft.commons.__libraries__.jakarta.persistence.PreRemove", "ru.elementcraft.commons.__libraries__.jakarta.persistence.PreUpdate");
    }
    
    static class AnnotatedFieldDescription implements UnloadedField
    {
        private final ByteBuddyEnhancementContext context;
        private final FieldDescription fieldDescription;
        private AnnotationList annotations;
        private Optional<MethodDescription> getter;
        
        AnnotatedFieldDescription(final ByteBuddyEnhancementContext context, final FieldDescription fieldDescription) {
            this.context = context;
            this.fieldDescription = fieldDescription;
        }
        
        @Override
        public boolean hasAnnotation(final Class<? extends Annotation> annotationType) {
            return this.getAnnotations().isAnnotationPresent(annotationType);
        }
        
        @Override
        public String toString() {
            return this.fieldDescription.toString();
        }
        
         <T extends Annotation> AnnotationDescription.Loadable<T> getAnnotation(final Class<T> annotationType) {
            return this.getAnnotations().ofType(annotationType);
        }
        
        String getName() {
            return this.fieldDescription.getName();
        }
        
        TypeDefinition getDeclaringType() {
            return this.fieldDescription.getDeclaringType();
        }
        
        TypeDescription.Generic getType() {
            return this.fieldDescription.getType();
        }
        
        FieldDescription.InDefinedShape asDefined() {
            return ((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)this.fieldDescription).asDefined();
        }
        
        String getDescriptor() {
            return this.fieldDescription.getDescriptor();
        }
        
        boolean isVisibleTo(final TypeDescription typeDescription) {
            return this.fieldDescription.isVisibleTo(typeDescription);
        }
        
        FieldDescription getFieldDescription() {
            return this.fieldDescription;
        }
        
        Optional<MethodDescription> getGetter() {
            if (this.getter == null) {
                this.getter = this.context.resolveGetter(this.fieldDescription);
            }
            return this.getter;
        }
        
        private AnnotationList getAnnotations() {
            if (this.annotations == null) {
                this.annotations = this.doGetAnnotations();
            }
            return this.annotations;
        }
        
        private AnnotationList doGetAnnotations() {
            final AnnotationDescription.Loadable<Access> access = this.fieldDescription.getDeclaringType().asErasure().getDeclaredAnnotations().ofType(Access.class);
            if (access != null && access.load().value() == AccessType.PROPERTY) {
                final Optional<MethodDescription> getter = this.getGetter();
                if (getter.isPresent()) {
                    return getter.get().getDeclaredAnnotations();
                }
                return this.fieldDescription.getDeclaredAnnotations();
            }
            else {
                if (access != null && access.load().value() == AccessType.FIELD) {
                    return this.fieldDescription.getDeclaredAnnotations();
                }
                final Optional<MethodDescription> getter = this.getGetter();
                final List<AnnotationDescription> annotationDescriptions = new ArrayList<AnnotationDescription>();
                if (getter.isPresent()) {
                    annotationDescriptions.addAll(getter.get().getDeclaredAnnotations());
                }
                annotationDescriptions.addAll(this.fieldDescription.getDeclaredAnnotations());
                return new AnnotationList.Explicit(annotationDescriptions);
            }
        }
    }
}
