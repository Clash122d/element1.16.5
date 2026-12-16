// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.StubMethod;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.CollectionTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.org.hibernate.Version;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementInfo;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Transient;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.FieldPersistence;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.lang.annotation.Annotation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;

public final class EnhancerImplConstants
{
    final ClassFileLocator adviceLocator;
    final Implementation implementationTrackChange;
    final Implementation implementationGetDirtyAttributesWithoutCollections;
    final Implementation implementationAreFieldsDirtyWithoutCollections;
    final Implementation implementationClearDirtyAttributesWithoutCollections;
    final Implementation implementationSuspendDirtyTracking;
    final Implementation implementationGetDirtyAttributes;
    final Implementation implementationAreFieldsDirty;
    final Implementation implementationGetCollectionTrackerWithoutCollections;
    final Implementation implementationClearDirtyAttributes;
    final Advice adviceInitializeLazyAttributeLoadingInterceptor;
    final Implementation implementationSetOwner;
    final Implementation implementationClearOwner;
    final int methodModifierPUBLIC;
    final int fieldModifierPRIVATE_TRANSIENT;
    final Collection<? extends AnnotationDescription> TRANSIENT_ANNOTATION;
    final List<Annotation> HIBERNATE_VERSION_ANNOTATION;
    final TypeDefinition TypeVoid;
    final TypeDefinition TypeBooleanPrimitive;
    final TypeDefinition TypeManagedEntity;
    final TypeDefinition TypeEntityEntry;
    final TypeDefinition TypePersistentAttributeInterceptor;
    final TypeDefinition TypeObject;
    final TypeDefinition Type_Array_String;
    final TypeDefinition TypeCollectionTracker;
    
    public EnhancerImplConstants() {
        this.methodModifierPUBLIC = ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)List.of(Visibility.PUBLIC)).resolve();
        this.fieldModifierPRIVATE_TRANSIENT = ModifierContributor.Resolver.of((Collection<? extends ModifierContributor>)List.of(FieldPersistence.TRANSIENT, Visibility.PRIVATE)).resolve();
        this.TRANSIENT_ANNOTATION = List.of(AnnotationDescription.Builder.ofType(Transient.class).build());
        this.HIBERNATE_VERSION_ANNOTATION = (List<Annotation>)List.of(new EnhancementInfo() {
            @Override
            public String version() {
                return Version.getVersionString();
            }
            
            @Override
            public Class<? extends Annotation> annotationType() {
                return EnhancementInfo.class;
            }
        });
        this.TypeVoid = TypeDescription.ForLoadedType.of(Void.TYPE);
        this.TypeBooleanPrimitive = TypeDescription.ForLoadedType.of(Boolean.TYPE);
        this.TypeManagedEntity = TypeDescription.ForLoadedType.of(ManagedEntity.class);
        this.TypeEntityEntry = TypeDescription.ForLoadedType.of(EntityEntry.class);
        this.TypePersistentAttributeInterceptor = TypeDescription.ForLoadedType.of(PersistentAttributeInterceptor.class);
        this.TypeObject = TypeDescription.ForLoadedType.of(Object.class);
        this.Type_Array_String = TypeDescription.ForLoadedType.of(String[].class);
        this.TypeCollectionTracker = TypeDescription.ForLoadedType.of(CollectionTracker.class);
        this.adviceLocator = ClassFileLocator.ForClassLoader.of(CodeTemplates.class.getClassLoader());
        this.implementationTrackChange = Advice.to(CodeTemplates.TrackChange.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.implementationGetDirtyAttributesWithoutCollections = Advice.to(CodeTemplates.GetDirtyAttributesWithoutCollections.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.implementationAreFieldsDirtyWithoutCollections = Advice.to(CodeTemplates.AreFieldsDirtyWithoutCollections.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.implementationClearDirtyAttributesWithoutCollections = Advice.to(CodeTemplates.ClearDirtyAttributesWithoutCollections.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.implementationSuspendDirtyTracking = Advice.to(CodeTemplates.SuspendDirtyTracking.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.implementationGetDirtyAttributes = Advice.to(CodeTemplates.GetDirtyAttributes.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.implementationAreFieldsDirty = Advice.to(CodeTemplates.AreFieldsDirty.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.implementationGetCollectionTrackerWithoutCollections = Advice.to(CodeTemplates.GetCollectionTrackerWithoutCollections.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.implementationClearDirtyAttributes = Advice.to(CodeTemplates.ClearDirtyAttributes.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.adviceInitializeLazyAttributeLoadingInterceptor = Advice.to(CodeTemplates.InitializeLazyAttributeLoadingInterceptor.class, this.adviceLocator);
        this.implementationSetOwner = Advice.to(CodeTemplates.SetOwner.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
        this.implementationClearOwner = Advice.to(CodeTemplates.ClearOwner.class, this.adviceLocator).wrap(StubMethod.INSTANCE);
    }
}
