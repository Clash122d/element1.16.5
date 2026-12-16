// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Access;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToOne;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToOne;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;

final class BiDirectionalAssociationHandler implements Implementation
{
    private static final CoreMessageLogger log;
    private final Implementation delegate;
    private final TypeDescription entity;
    private final EnhancerImpl.AnnotatedFieldDescription field;
    private final TypeDescription targetEntity;
    private final TypeDescription targetType;
    private final String bidirectionalAttributeName;
    
    static Implementation wrap(final TypeDescription managedCtClass, final ByteBuddyEnhancementContext enhancementContext, final EnhancerImpl.AnnotatedFieldDescription persistentField, Implementation implementation) {
        if (!enhancementContext.doBiDirectionalAssociationManagement(persistentField)) {
            return implementation;
        }
        final TypeDescription targetEntity = getTargetEntityClass(managedCtClass, persistentField);
        if (targetEntity == null) {
            return implementation;
        }
        final String mappedBy = getMappedBy(persistentField, targetEntity, enhancementContext);
        String bidirectionalAttributeName;
        if (mappedBy == null) {
            bidirectionalAttributeName = getMappedByManyToMany(persistentField, targetEntity, enhancementContext);
        }
        else {
            bidirectionalAttributeName = mappedBy;
        }
        if (bidirectionalAttributeName == null || bidirectionalAttributeName.isEmpty()) {
            if (BiDirectionalAssociationHandler.log.isInfoEnabled()) {
                BiDirectionalAssociationHandler.log.infof("Bi-directional association not managed for field [%s#%s]: Could not find target field in [%s]", managedCtClass.getName(), persistentField.getName(), targetEntity.getCanonicalName());
            }
            return implementation;
        }
        final TypeDescription targetType = FieldLocator.ForClassHierarchy.Factory.INSTANCE.make(targetEntity).locate(bidirectionalAttributeName).getField().getType().asErasure();
        if (persistentField.hasAnnotation(OneToOne.class)) {
            implementation = Advice.withCustomMapping().bind(new Advice.OffsetMapping.ForField.Resolved.Factory<Object>(CodeTemplates.FieldValue.class, persistentField.getFieldDescription(), false, Assigner.Typing.DYNAMIC)).bind(CodeTemplates.InverseSide.class, mappedBy != null).to(CodeTemplates.OneToOneHandler.class).wrap(implementation);
        }
        if (persistentField.hasAnnotation(OneToMany.class)) {
            implementation = Advice.withCustomMapping().bind(CodeTemplates.FieldValue.class, persistentField.getFieldDescription()).bind(CodeTemplates.InverseSide.class, mappedBy != null).to((Class<?>)(persistentField.getType().asErasure().isAssignableTo(Map.class) ? CodeTemplates.OneToManyOnMapHandler.class : CodeTemplates.OneToManyOnCollectionHandler.class)).wrap(implementation);
        }
        if (persistentField.hasAnnotation(ManyToOne.class)) {
            implementation = Advice.withCustomMapping().bind(CodeTemplates.FieldValue.class, persistentField.getFieldDescription()).bind(CodeTemplates.BidirectionalAttribute.class, bidirectionalAttributeName).to(CodeTemplates.ManyToOneHandler.class).wrap(implementation);
        }
        if (persistentField.hasAnnotation(ManyToMany.class)) {
            if (persistentField.getType().asErasure().isAssignableTo(Map.class) || targetType.isAssignableTo(Map.class)) {
                if (BiDirectionalAssociationHandler.log.isInfoEnabled()) {
                    BiDirectionalAssociationHandler.log.infof("Bi-directional association not managed for field [%s#%s]: @ManyToMany in java.util.Map attribute not supported ", managedCtClass.getName(), persistentField.getName());
                }
                return implementation;
            }
            implementation = Advice.withCustomMapping().bind(CodeTemplates.FieldValue.class, persistentField.getFieldDescription()).bind(CodeTemplates.InverseSide.class, mappedBy != null).bind(CodeTemplates.BidirectionalAttribute.class, bidirectionalAttributeName).to(CodeTemplates.ManyToManyHandler.class).wrap(implementation);
        }
        return new BiDirectionalAssociationHandler(implementation, managedCtClass, persistentField, targetEntity, targetType, bidirectionalAttributeName);
    }
    
    public static TypeDescription getTargetEntityClass(final TypeDescription managedCtClass, final EnhancerImpl.AnnotatedFieldDescription persistentField) {
        try {
            final AnnotationDescription.Loadable<OneToOne> oto = persistentField.getAnnotation(OneToOne.class);
            final AnnotationDescription.Loadable<OneToMany> otm = persistentField.getAnnotation(OneToMany.class);
            final AnnotationDescription.Loadable<ManyToOne> mto = persistentField.getAnnotation(ManyToOne.class);
            final AnnotationDescription.Loadable<ManyToMany> mtm = persistentField.getAnnotation(ManyToMany.class);
            if (oto == null && otm == null && mto == null && mtm == null) {
                return null;
            }
            AnnotationValue<?, ?> targetClass = null;
            if (oto != null) {
                targetClass = oto.getValue(new MethodDescription.ForLoadedMethod(OneToOne.class.getDeclaredMethod("targetEntity", (Class<?>[])new Class[0])));
            }
            if (otm != null) {
                targetClass = otm.getValue(new MethodDescription.ForLoadedMethod(OneToMany.class.getDeclaredMethod("targetEntity", (Class<?>[])new Class[0])));
            }
            if (mto != null) {
                targetClass = mto.getValue(new MethodDescription.ForLoadedMethod(ManyToOne.class.getDeclaredMethod("targetEntity", (Class<?>[])new Class[0])));
            }
            if (mtm != null) {
                targetClass = mtm.getValue(new MethodDescription.ForLoadedMethod(ManyToMany.class.getDeclaredMethod("targetEntity", (Class<?>[])new Class[0])));
            }
            if (targetClass == null) {
                if (BiDirectionalAssociationHandler.log.isInfoEnabled()) {
                    BiDirectionalAssociationHandler.log.infof("Bi-directional association not managed for field [%s#%s]: Could not find target type", managedCtClass.getName(), persistentField.getName());
                }
                return null;
            }
            if (!targetClass.resolve((Class<? extends TypeDescription>)TypeDescription.class).represents(Void.TYPE)) {
                return targetClass.resolve((Class<? extends TypeDescription>)TypeDescription.class);
            }
        }
        catch (final NoSuchMethodException ex) {}
        return entityType(target(persistentField));
    }
    
    private static TypeDescription.Generic target(final EnhancerImpl.AnnotatedFieldDescription persistentField) {
        final AnnotationDescription.Loadable<Access> access = persistentField.getDeclaringType().asErasure().getDeclaredAnnotations().ofType(Access.class);
        if (access != null && access.load().value() == AccessType.FIELD) {
            return persistentField.getType();
        }
        final Optional<MethodDescription> getter = persistentField.getGetter();
        if (getter.isPresent()) {
            return getter.get().getReturnType();
        }
        return persistentField.getType();
    }
    
    private static String getMappedBy(final EnhancerImpl.AnnotatedFieldDescription target, final TypeDescription targetEntity, final ByteBuddyEnhancementContext context) {
        final String mappedBy = getMappedByFromAnnotation(target);
        if (mappedBy == null || mappedBy.isEmpty()) {
            return null;
        }
        return isValidMappedBy(target, targetEntity, mappedBy, context) ? mappedBy : null;
    }
    
    private static boolean isValidMappedBy(final EnhancerImpl.AnnotatedFieldDescription persistentField, final TypeDescription targetEntity, final String mappedBy, final ByteBuddyEnhancementContext context) {
        try {
            final FieldDescription f = FieldLocator.ForClassHierarchy.Factory.INSTANCE.make(targetEntity).locate(mappedBy).getField();
            final EnhancerImpl.AnnotatedFieldDescription annotatedF = new EnhancerImpl.AnnotatedFieldDescription(context, f);
            return context.isPersistentField(annotatedF) && persistentField.getDeclaringType().asErasure().isAssignableTo(entityType(f.getType()));
        }
        catch (final IllegalStateException e) {
            return false;
        }
    }
    
    private static String getMappedByFromAnnotation(final EnhancerImpl.AnnotatedFieldDescription target) {
        try {
            final AnnotationDescription.Loadable<OneToOne> oto = target.getAnnotation(OneToOne.class);
            if (oto != null) {
                return oto.getValue(new MethodDescription.ForLoadedMethod(OneToOne.class.getDeclaredMethod("mappedBy", (Class<?>[])new Class[0]))).resolve((Class<? extends String>)String.class);
            }
            final AnnotationDescription.Loadable<OneToMany> otm = target.getAnnotation(OneToMany.class);
            if (otm != null) {
                return otm.getValue(new MethodDescription.ForLoadedMethod(OneToMany.class.getDeclaredMethod("mappedBy", (Class<?>[])new Class[0]))).resolve((Class<? extends String>)String.class);
            }
            final AnnotationDescription.Loadable<ManyToMany> mtm = target.getAnnotation(ManyToMany.class);
            if (mtm != null) {
                return mtm.getValue(new MethodDescription.ForLoadedMethod(ManyToMany.class.getDeclaredMethod("mappedBy", (Class<?>[])new Class[0]))).resolve((Class<? extends String>)String.class);
            }
        }
        catch (final NoSuchMethodException ex) {}
        return null;
    }
    
    private static String getMappedByManyToMany(final EnhancerImpl.AnnotatedFieldDescription target, final TypeDescription targetEntity, final ByteBuddyEnhancementContext context) {
        for (final FieldDescription f : targetEntity.getDeclaredFields()) {
            final EnhancerImpl.AnnotatedFieldDescription annotatedF = new EnhancerImpl.AnnotatedFieldDescription(context, f);
            if (context.isPersistentField(annotatedF) && target.getName().equals(getMappedBy(annotatedF, entityType(annotatedF.getType()), context)) && target.getDeclaringType().asErasure().isAssignableTo(entityType(annotatedF.getType()))) {
                if (BiDirectionalAssociationHandler.log.isDebugEnabled()) {
                    BiDirectionalAssociationHandler.log.debugf("mappedBy association for field [%s#%s] is [%s#%s]", target.getDeclaringType().asErasure().getName(), target.getName(), targetEntity.getName(), f.getName());
                }
                return f.getName();
            }
        }
        return null;
    }
    
    private static TypeDescription entityType(final TypeDescription.Generic type) {
        if (type.getSort().isParameterized()) {
            if (type.asErasure().isAssignableTo(Collection.class)) {
                return type.getTypeArguments().get(0).asErasure();
            }
            if (type.asErasure().isAssignableTo(Map.class)) {
                return type.getTypeArguments().get(1).asErasure();
            }
        }
        return type.asErasure();
    }
    
    private BiDirectionalAssociationHandler(final Implementation delegate, final TypeDescription entity, final EnhancerImpl.AnnotatedFieldDescription field, final TypeDescription targetEntity, final TypeDescription targetType, final String bidirectionalAttributeName) {
        this.delegate = delegate;
        this.entity = entity;
        this.field = field;
        this.targetEntity = targetEntity;
        this.targetType = targetType;
        this.bidirectionalAttributeName = bidirectionalAttributeName;
    }
    
    @Override
    public ByteCodeAppender appender(final Target implementationTarget) {
        return new WrappingAppender(this.delegate.appender(implementationTarget));
    }
    
    @Override
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return this.delegate.prepare(instrumentedType);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || BiDirectionalAssociationHandler.class != o.getClass()) {
            return false;
        }
        final BiDirectionalAssociationHandler that = (BiDirectionalAssociationHandler)o;
        return Objects.equals(this.delegate, that.delegate) && Objects.equals(this.targetEntity, that.targetEntity) && Objects.equals(this.targetType, that.targetType) && Objects.equals(this.bidirectionalAttributeName, that.bidirectionalAttributeName);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.delegate, this.targetEntity, this.targetType, this.bidirectionalAttributeName);
    }
    
    static {
        log = CoreLogging.messageLogger(BiDirectionalAssociationHandler.class);
    }
    
    private class WrappingAppender implements ByteCodeAppender
    {
        private final ByteCodeAppender delegate;
        
        private WrappingAppender(final ByteCodeAppender delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
            return this.delegate.apply(new MethodVisitor(OpenedClassReader.ASM_API, methodVisitor) {
                @Override
                public void visitMethodInsn(final int opcode, final String owner, final String name, final String desc, final boolean itf) {
                    if (owner.startsWith(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(CodeTemplates.class))) {
                        if (name.equals("getter")) {
                            super.visitTypeInsn(192, BiDirectionalAssociationHandler.this.targetEntity.getInternalName());
                            super.visitMethodInsn(182, BiDirectionalAssociationHandler.this.targetEntity.getInternalName(), "$$_hibernate_read_" + BiDirectionalAssociationHandler.this.bidirectionalAttributeName, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(BiDirectionalAssociationHandler.this.targetType.getDescriptor()), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
                        }
                        else if (name.equals("getterSelf")) {
                            super.visitVarInsn(25, 0);
                            super.visitMethodInsn(182, BiDirectionalAssociationHandler.this.entity.getInternalName(), "$$_hibernate_read_" + BiDirectionalAssociationHandler.this.field.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(BiDirectionalAssociationHandler.this.field.asDefined().getDescriptor()), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
                        }
                        else if (name.equals("setterSelf")) {
                            super.visitInsn(87);
                            super.visitTypeInsn(192, BiDirectionalAssociationHandler.this.targetEntity.getInternalName());
                            super.visitVarInsn(25, 0);
                            super.visitMethodInsn(182, BiDirectionalAssociationHandler.this.targetEntity.getInternalName(), "$$_hibernate_write_" + BiDirectionalAssociationHandler.this.bidirectionalAttributeName, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Void.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(BiDirectionalAssociationHandler.this.targetType.getDescriptor())), false);
                        }
                        else {
                            if (!name.equals("setterNull")) {
                                throw new EnhancementException("Unknown template method: " + name);
                            }
                            super.visitInsn(87);
                            super.visitTypeInsn(192, BiDirectionalAssociationHandler.this.targetEntity.getInternalName());
                            super.visitInsn(1);
                            super.visitMethodInsn(182, BiDirectionalAssociationHandler.this.targetEntity.getInternalName(), "$$_hibernate_write_" + BiDirectionalAssociationHandler.this.bidirectionalAttributeName, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Void.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(BiDirectionalAssociationHandler.this.targetType.getDescriptor())), false);
                        }
                    }
                    else {
                        super.visitMethodInsn(opcode, owner, name, desc, itf);
                    }
                }
            }, implementationContext, instrumentedMethod);
        }
    }
}
