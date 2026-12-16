// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.FieldAccessor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.StubMethod;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeOwner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.ModifierAdjustment;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.util.Collections;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;

final class PersistentAttributeTransformer implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper
{
    private static final CoreMessageLogger log;
    private static final ElementMatcher.Junction<MethodDescription> NOT_HIBERNATE_GENERATED;
    private static final ModifierContributor.ForField REMOVE_PRIVATE_FINAL_MODIFIER;
    private static final ModifierContributor.ForMethod REMOVE_PRIVATE_MODIFIER;
    private final TypeDescription managedCtClass;
    private final ByteBuddyEnhancementContext enhancementContext;
    private final TypePool classPool;
    private final EnhancerImpl.AnnotatedFieldDescription[] enhancedFields;
    
    private PersistentAttributeTransformer(final TypeDescription managedCtClass, final ByteBuddyEnhancementContext enhancementContext, final TypePool classPool, final EnhancerImpl.AnnotatedFieldDescription[] enhancedFields) {
        this.managedCtClass = managedCtClass;
        this.enhancementContext = enhancementContext;
        this.classPool = classPool;
        this.enhancedFields = enhancedFields;
    }
    
    public EnhancerImpl.AnnotatedFieldDescription[] getEnhancedFields() {
        return this.enhancedFields;
    }
    
    public static PersistentAttributeTransformer collectPersistentFields(final TypeDescription managedCtClass, final ByteBuddyEnhancementContext enhancementContext, final TypePool classPool) {
        final List<EnhancerImpl.AnnotatedFieldDescription> persistentFieldList = new ArrayList<EnhancerImpl.AnnotatedFieldDescription>();
        if (!enhancementContext.isMappedSuperclassClass(managedCtClass)) {
            persistentFieldList.addAll(collectInheritPersistentFields(managedCtClass, enhancementContext));
        }
        for (final FieldDescription ctField : managedCtClass.getDeclaredFields()) {
            if (!ctField.getName().startsWith("$$_hibernate_")) {
                if ("this$0".equals(ctField.getName())) {
                    continue;
                }
                final EnhancerImpl.AnnotatedFieldDescription annotatedField = new EnhancerImpl.AnnotatedFieldDescription(enhancementContext, ctField);
                if (ctField.isStatic() || !enhancementContext.isPersistentField(annotatedField)) {
                    continue;
                }
                persistentFieldList.add(annotatedField);
            }
        }
        final EnhancerImpl.AnnotatedFieldDescription[] orderedFields = enhancementContext.order(persistentFieldList.toArray(new EnhancerImpl.AnnotatedFieldDescription[0]));
        if (PersistentAttributeTransformer.log.isDebugEnabled()) {
            PersistentAttributeTransformer.log.debugf("Persistent fields for entity %s: %s", managedCtClass.getName(), Arrays.toString(orderedFields));
        }
        return new PersistentAttributeTransformer(managedCtClass, enhancementContext, classPool, orderedFields);
    }
    
    private static Collection<EnhancerImpl.AnnotatedFieldDescription> collectInheritPersistentFields(final TypeDefinition managedCtClass, final ByteBuddyEnhancementContext enhancementContext) {
        if (managedCtClass == null || managedCtClass.represents(Object.class)) {
            return (Collection<EnhancerImpl.AnnotatedFieldDescription>)Collections.emptyList();
        }
        final TypeDefinition managedCtSuperclass = managedCtClass.getSuperClass();
        if (managedCtSuperclass == null || enhancementContext.isEntityClass(managedCtSuperclass.asErasure())) {
            return (Collection<EnhancerImpl.AnnotatedFieldDescription>)Collections.emptyList();
        }
        if (!enhancementContext.isMappedSuperclassClass(managedCtSuperclass.asErasure())) {
            return collectInheritPersistentFields(managedCtSuperclass, enhancementContext);
        }
        PersistentAttributeTransformer.log.debugf("Found @MappedSuperclass %s to collectPersistenceFields", managedCtSuperclass);
        final List<EnhancerImpl.AnnotatedFieldDescription> persistentFieldList = new ArrayList<EnhancerImpl.AnnotatedFieldDescription>();
        for (final FieldDescription ctField : managedCtSuperclass.getDeclaredFields()) {
            if (!ctField.getName().startsWith("$$_hibernate_")) {
                if ("this$0".equals(ctField.getName())) {
                    continue;
                }
                final EnhancerImpl.AnnotatedFieldDescription annotatedField = new EnhancerImpl.AnnotatedFieldDescription(enhancementContext, ctField);
                if (ctField.isStatic() || !enhancementContext.isPersistentField(annotatedField)) {
                    continue;
                }
                persistentFieldList.add(annotatedField);
            }
        }
        persistentFieldList.addAll(collectInheritPersistentFields(managedCtSuperclass, enhancementContext));
        return persistentFieldList;
    }
    
    @Override
    public MethodVisitor wrap(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final TypePool typePool, final int writerFlags, final int readerFlags) {
        return new MethodVisitor(OpenedClassReader.ASM_API, methodVisitor) {
            @Override
            public void visitFieldInsn(final int opcode, final String owner, final String name, final String desc) {
                final EnhancerImpl.AnnotatedFieldDescription enhancedField = PersistentAttributeTransformer.this.getEnhancedField(owner, name, desc);
                if (enhancedField != null) {
                    switch (opcode) {
                        case 180: {
                            methodVisitor.visitMethodInsn(182, owner, "$$_hibernate_read_" + name, "()" + desc, false);
                            return;
                        }
                        case 181: {
                            if (enhancedField.getFieldDescription().isFinal()) {
                                break;
                            }
                            methodVisitor.visitMethodInsn(182, owner, "$$_hibernate_write_" + name, "(" + desc + ")V", false);
                            return;
                        }
                    }
                }
                super.visitFieldInsn(opcode, owner, name, desc);
            }
        };
    }
    
    private EnhancerImpl.AnnotatedFieldDescription getEnhancedField(final String owner, final String name, final String desc) {
        for (final EnhancerImpl.AnnotatedFieldDescription enhancedField : this.enhancedFields) {
            if (enhancedField.getName().equals(name) && enhancedField.getDescriptor().equals(desc) && enhancedField.getDeclaringType().asErasure().getInternalName().equals(owner)) {
                return enhancedField;
            }
        }
        return null;
    }
    
    DynamicType.Builder<?> applyTo(DynamicType.Builder<?> builder) {
        boolean compositeOwner = false;
        builder = builder.visit(new ModifierAdjustment().withConstructorModifiers(ElementMatchers.isDefaultConstructor(), PersistentAttributeTransformer.REMOVE_PRIVATE_MODIFIER));
        builder = builder.visit(new AsmVisitorWrapper.ForDeclaredMethods().invokable(PersistentAttributeTransformer.NOT_HIBERNATE_GENERATED, this));
        final List<FieldDescription.InDefinedShape> enhancedFieldsAsDefined = new ArrayList<FieldDescription.InDefinedShape>();
        for (final EnhancerImpl.AnnotatedFieldDescription f : this.enhancedFields) {
            enhancedFieldsAsDefined.add(f.asDefined());
        }
        builder = builder.visit(new ModifierAdjustment().withFieldModifiers(ElementMatchers.anyOf(enhancedFieldsAsDefined), PersistentAttributeTransformer.REMOVE_PRIVATE_FINAL_MODIFIER));
        final EnhancerImpl.AnnotatedFieldDescription[] enhancedFields2 = this.enhancedFields;
        for (int length2 = enhancedFields2.length, j = 0; j < length2; ++j) {
            final EnhancerImpl.AnnotatedFieldDescription enhancedField = enhancedFields2[j];
            builder = builder.defineMethod("$$_hibernate_read_" + enhancedField.getName(), (TypeDefinition)enhancedField.asDefined().getType().asErasure(), Visibility.PUBLIC).intercept(this.fieldReader(enhancedField));
            if (!enhancedField.getFieldDescription().isFinal()) {
                builder = builder.defineMethod("$$_hibernate_write_" + enhancedField.getName(), (TypeDefinition)TypeDescription.VOID, Visibility.PUBLIC).withParameters(enhancedField.asDefined().getType().asErasure()).intercept(this.fieldWriter(enhancedField));
            }
            if (!compositeOwner && !this.enhancementContext.isMappedSuperclassClass(this.managedCtClass) && this.enhancementContext.isCompositeField(enhancedField) && this.enhancementContext.doDirtyCheckingInline(this.managedCtClass)) {
                compositeOwner = true;
            }
        }
        if (compositeOwner) {
            builder = builder.implement(CompositeOwner.class);
            if (this.enhancementContext.isCompositeClass(this.managedCtClass)) {
                builder = builder.defineMethod("$$_hibernate_trackChange", Void.TYPE, Visibility.PUBLIC).withParameters(String.class).intercept(Advice.to(CodeTemplates.CompositeOwnerDirtyCheckingHandler.class).wrap(StubMethod.INSTANCE));
            }
        }
        if (this.enhancementContext.doExtendedEnhancement(this.managedCtClass)) {
            builder = this.applyExtended(builder);
        }
        return builder;
    }
    
    private Implementation fieldReader(final EnhancerImpl.AnnotatedFieldDescription enhancedField) {
        if (this.enhancementContext.isMappedSuperclassClass(this.managedCtClass)) {
            return FieldAccessor.ofField(enhancedField.getName()).in(enhancedField.getDeclaringType().asErasure());
        }
        if (this.enhancementContext.hasLazyLoadableAttributes(this.managedCtClass) && this.enhancementContext.isLazyLoadable(enhancedField)) {
            return new Implementation.Simple(new ByteCodeAppender[] { FieldReaderAppender.of(this.managedCtClass, enhancedField) });
        }
        if (enhancedField.getDeclaringType().asErasure().equals(this.managedCtClass)) {
            return FieldAccessor.ofField(enhancedField.getName()).in(enhancedField.getDeclaringType().asErasure());
        }
        return new Implementation.Simple(new ByteCodeAppender[] { new FieldMethodReader(this.managedCtClass, enhancedField) });
    }
    
    private Implementation fieldWriter(final EnhancerImpl.AnnotatedFieldDescription enhancedField) {
        Implementation implementation = this.fieldWriterImplementation(enhancedField);
        if (!this.enhancementContext.isMappedSuperclassClass(this.managedCtClass)) {
            implementation = InlineDirtyCheckingHandler.wrap(this.managedCtClass, this.enhancementContext, enhancedField, implementation);
            implementation = BiDirectionalAssociationHandler.wrap(this.managedCtClass, this.enhancementContext, enhancedField, implementation);
        }
        return implementation;
    }
    
    private Implementation fieldWriterImplementation(final EnhancerImpl.AnnotatedFieldDescription enhancedField) {
        if (this.enhancementContext.isMappedSuperclassClass(this.managedCtClass)) {
            return FieldAccessor.ofField(enhancedField.getName()).in(enhancedField.getDeclaringType().asErasure());
        }
        if (this.enhancementContext.hasLazyLoadableAttributes(this.managedCtClass) && this.enhancementContext.isLazyLoadable(enhancedField)) {
            return new Implementation.Simple(new ByteCodeAppender[] { FieldWriterAppender.of(this.managedCtClass, enhancedField) });
        }
        if (enhancedField.getDeclaringType().asErasure().equals(this.managedCtClass)) {
            return FieldAccessor.ofField(enhancedField.getName()).in(enhancedField.getDeclaringType().asErasure());
        }
        return new Implementation.Simple(new ByteCodeAppender[] { new FieldMethodWriter(this.managedCtClass, enhancedField) });
    }
    
    DynamicType.Builder<?> applyExtended(final DynamicType.Builder<?> builder) {
        final AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper enhancer = new FieldAccessEnhancer(this.managedCtClass, this.enhancementContext, this.classPool);
        return builder.visit(new AsmVisitorWrapper.ForDeclaredMethods().invokable(PersistentAttributeTransformer.NOT_HIBERNATE_GENERATED, enhancer));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || PersistentAttributeTransformer.class != o.getClass()) {
            return false;
        }
        final PersistentAttributeTransformer that = (PersistentAttributeTransformer)o;
        return Objects.equals(this.managedCtClass, that.managedCtClass);
    }
    
    @Override
    public int hashCode() {
        return this.managedCtClass.hashCode();
    }
    
    static {
        log = CoreLogging.messageLogger(PersistentAttributeTransformer.class);
        NOT_HIBERNATE_GENERATED = ElementMatchers.not((ElementMatcher<? super MethodDescription>)ElementMatchers.nameStartsWith("$$_hibernate_"));
        REMOVE_PRIVATE_FINAL_MODIFIER = new ModifierContributor.ForField() {
            @Override
            public int getMask() {
                return 0;
            }
            
            @Override
            public int getRange() {
                return 18;
            }
            
            @Override
            public boolean isDefault() {
                return false;
            }
        };
        REMOVE_PRIVATE_MODIFIER = new ModifierContributor.ForMethod() {
            @Override
            public int getMask() {
                return 0;
            }
            
            @Override
            public int getRange() {
                return 2;
            }
            
            @Override
            public boolean isDefault() {
                return false;
            }
        };
    }
    
    private static class FieldMethodReader implements ByteCodeAppender
    {
        private final TypeDescription managedCtClass;
        private final EnhancerImpl.AnnotatedFieldDescription persistentField;
        
        private FieldMethodReader(final TypeDescription managedCtClass, final EnhancerImpl.AnnotatedFieldDescription persistentField) {
            this.managedCtClass = managedCtClass;
            this.persistentField = persistentField;
        }
        
        @Override
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(183, this.managedCtClass.getSuperClass().asErasure().getInternalName(), "$$_hibernate_read_" + this.persistentField.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.persistentField.asDefined().getType().asErasure().getDescriptor()), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitInsn(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.persistentField.asDefined().getType().asErasure().getDescriptor()).getOpcode(172));
            return new Size(this.persistentField.getType().getStackSize().getSize(), instrumentedMethod.getStackSize());
        }
    }
    
    private static class FieldMethodWriter implements ByteCodeAppender
    {
        private final TypeDescription managedCtClass;
        private final EnhancerImpl.AnnotatedFieldDescription persistentField;
        
        private FieldMethodWriter(final TypeDescription managedCtClass, final EnhancerImpl.AnnotatedFieldDescription persistentField) {
            this.managedCtClass = managedCtClass;
            this.persistentField = persistentField;
        }
        
        @Override
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitVarInsn(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.persistentField.asDefined().getType().asErasure().getDescriptor()).getOpcode(21), 1);
            methodVisitor.visitMethodInsn(183, this.managedCtClass.getSuperClass().asErasure().getInternalName(), "$$_hibernate_write_" + this.persistentField.getName(), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Void.TYPE), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.persistentField.asDefined().getType().asErasure().getDescriptor())), false);
            methodVisitor.visitInsn(177);
            return new Size(1 + this.persistentField.getType().getStackSize().getSize(), instrumentedMethod.getStackSize());
        }
    }
}
