// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.asm;

import java.lang.reflect.Method;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.MultipleParentClassLoader;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.RecordComponentVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ModuleVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.AnnotationVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ConstantDynamic;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Handle;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.TypePath;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Attribute;
import java.util.Arrays;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.ExceptionMethod;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Ownership;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.FieldAccessor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodCall;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.FieldManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public abstract class ClassVisitorFactory<T>
{
    private static final String DELEGATE = "delegate";
    private static final String LABELS = "labels";
    private static final String WRAP = "wrap";
    private final Class<?> type;
    private static final boolean ACCESS_CONTROLLER;
    
    protected ClassVisitorFactory(final Class<?> type) {
        this.type = type;
    }
    
    public Class<?> getType() {
        return this.type;
    }
    
    public static <S> ClassVisitorFactory<S> of(final Class<S> classVisitor) {
        return of(classVisitor, new ByteBuddy().with(TypeValidation.DISABLED));
    }
    
    public static <S> ClassVisitorFactory<S> of(final Class<S> classVisitor, final ByteBuddy byteBuddy) {
        return doPrivileged(new CreateClassVisitorFactory<S>(classVisitor, byteBuddy));
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (ClassVisitorFactory.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    private static DynamicType.Builder<?> toVisitorBuilder(final ByteBuddy byteBuddy, final Class<?> sourceVisitor, final Class<?> targetVisitor, @MaybeNull final Class<?> sourceTypePath, @MaybeNull final Class<?> targetTypePath, final Implementation appendix) throws Exception {
        final DynamicType.Builder<?> builder = byteBuddy.subclass(sourceVisitor, ConstructorStrategy.Default.NO_CONSTRUCTORS).defineField("delegate", targetVisitor, Visibility.PRIVATE, FieldManifestation.FINAL).defineConstructor(Visibility.PUBLIC).withParameters(targetVisitor).intercept(MethodCall.invoke(sourceVisitor.getDeclaredConstructor(Integer.TYPE)).with(new Object[] { OpenedClassReader.ASM_API }).andThen(FieldAccessor.ofField("delegate").setsArgumentAt(0)).andThen(appendix)).defineMethod("wrap", sourceVisitor, Visibility.PUBLIC, Ownership.STATIC).withParameters(targetVisitor).intercept(new Implementation.Simple(new ByteCodeAppender[] { new NullCheckedConstruction(targetVisitor) }));
        if (sourceTypePath == null || targetTypePath == null) {
            return builder;
        }
        return builder.defineMethod("typePath", targetTypePath, Visibility.PRIVATE, Ownership.STATIC).withParameters(sourceTypePath).intercept(new Implementation.Simple(new ByteCodeAppender[] { new TypePathTranslator(sourceTypePath, targetTypePath) }));
    }
    
    private static DynamicType.Builder<?> toMethodVisitorBuilder(final ByteBuddy byteBuddy, final Class<?> sourceVisitor, final Class<?> targetVisitor, @MaybeNull final Class<?> sourceTypePath, @MaybeNull final Class<?> targetTypePath, @MaybeNull final Class<?> sourceLabel, @MaybeNull final Class<?> targetLabel, @MaybeNull final Class<?> sourceType, @MaybeNull final Class<?> targetType, @MaybeNull final Class<?> sourceHandle, @MaybeNull final Class<?> targetHandle, @MaybeNull final Class<?> sourceConstantDynamic, @MaybeNull final Class<?> targetConstantDynamic) throws Exception {
        DynamicType.Builder<?> builder = toVisitorBuilder(byteBuddy, sourceVisitor, targetVisitor, sourceTypePath, targetTypePath, FieldAccessor.ofField("labels").setsValue(new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(TypeDescription.ForLoadedType.of(HashMap.class)), Duplication.SINGLE, MethodInvocation.invoke((MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(HashMap.class).getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0))).getOnly()) }), Map.class));
        if (sourceLabel != null && targetLabel != null) {
            builder = builder.defineField("labels", Map.class, Visibility.PRIVATE, FieldManifestation.FINAL).defineMethod("label", targetLabel, Visibility.PRIVATE).withParameters(sourceLabel).intercept(new Implementation.Simple(new ByteCodeAppender[] { new LabelTranslator(targetLabel) })).defineMethod("labels", TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(targetLabel)), Visibility.PRIVATE).withParameters(TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(sourceLabel))).intercept(new Implementation.Simple(new ByteCodeAppender[] { new LabelArrayTranslator(sourceLabel, targetLabel) })).defineMethod("frames", Object[].class, Visibility.PRIVATE).withParameters(Object[].class).intercept(new Implementation.Simple(new ByteCodeAppender[] { new FrameTranslator(sourceLabel, targetLabel) }));
        }
        if (sourceHandle != null && targetHandle != null) {
            builder = builder.defineMethod("handle", targetHandle, Visibility.PRIVATE, Ownership.STATIC).withParameters(sourceHandle).intercept(new Implementation.Simple(new ByteCodeAppender[] { new HandleTranslator(sourceHandle, targetHandle) }));
        }
        if (sourceConstantDynamic != null && targetConstantDynamic != null && sourceHandle != null && targetHandle != null) {
            builder = builder.defineMethod("constantDyanmic", targetConstantDynamic, Visibility.PRIVATE, Ownership.STATIC).withParameters(sourceConstantDynamic).intercept(new Implementation.Simple(new ByteCodeAppender[] { new ConstantDynamicTranslator(sourceConstantDynamic, targetConstantDynamic, sourceHandle, targetHandle) }));
        }
        return builder.defineMethod("constant", Object.class, Visibility.PRIVATE, Ownership.STATIC).withParameters(Object.class).intercept(new Implementation.Simple(new ByteCodeAppender[] { new ConstantTranslator(sourceHandle, targetHandle, sourceType, targetType, sourceConstantDynamic, targetConstantDynamic) })).defineMethod("constants", Object[].class, Visibility.PRIVATE, Ownership.STATIC).withParameters(Object[].class).intercept(new Implementation.Simple(new ByteCodeAppender[] { new ConstantArrayTranslator() }));
    }
    
    private static MethodCall.ArgumentLoader.Factory toConvertedParameter(final TypeDescription source, final Class<?> target, final String method, final int offset, final boolean virtual) {
        return new MethodCall.ArgumentLoader.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[] { virtual ? MethodVariableAccess.loadThis() : StackManipulation.Trivial.INSTANCE, MethodVariableAccess.REFERENCE.loadFrom(offset), MethodInvocation.invoke((MethodDescription.InDefinedShape)source.getDeclaredMethods().filter(ElementMatchers.named(method)).getOnly()) }), target);
    }
    
    private static DynamicType toAttributeWrapper(final DynamicType.Builder<?> builder, final Class<?> source, final Class<?> target, final TypeDescription sourceWrapper, final TypeDescription targetWrapper) throws Exception {
        return builder.defineField("delegate", target, Visibility.PUBLIC, FieldManifestation.FINAL).defineConstructor(Visibility.PUBLIC).withParameters(target).intercept(MethodCall.invoke(source.getDeclaredConstructor(String.class)).onSuper().with(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.REFERENCE.loadFrom(1), FieldAccess.forField(new FieldDescription.ForLoadedField(target.getField("type"))).read() }), String.class).andThen(FieldAccessor.ofField("delegate").setsArgumentAt(0))).defineMethod("attribute", source, Visibility.PUBLIC, Ownership.STATIC).withParameters(target).intercept(new Implementation.Simple(new ByteCodeAppender[] { new AttributeTranslator(source, target, sourceWrapper, targetWrapper) })).method(ElementMatchers.isProtected()).intercept(ExceptionMethod.throwing(UnsupportedOperationException.class)).method(ElementMatchers.named("isUnknown")).intercept(MethodCall.invoke(target.getMethod("isUnknown", (Class<?>[])new Class[0])).onField("delegate")).method(ElementMatchers.named("isCodeAttribute")).intercept(MethodCall.invoke(target.getMethod("isCodeAttribute", (Class<?>[])new Class[0])).onField("delegate")).make();
    }
    
    public abstract T wrap(final ClassVisitor p0);
    
    public abstract ClassVisitor unwrap(final T p0);
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((ClassVisitorFactory)o).type));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.type.hashCode();
    }
    
    static {
        try {
            Class.forName("java.security.AccessController", false, null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
        }
        catch (final ClassNotFoundException ex) {
            ACCESS_CONTROLLER = false;
        }
        catch (final SecurityException ex2) {
            ACCESS_CONTROLLER = true;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class NullCheckedConstruction implements ByteCodeAppender
    {
        private final Class<?> type;
        
        protected NullCheckedConstruction(final Class<?> type) {
            this.type = type;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            methodVisitor.visitVarInsn(25, 0);
            final Label label = new Label();
            methodVisitor.visitJumpInsn(198, label);
            methodVisitor.visitTypeInsn(187, implementationContext.getInstrumentedType().getInternalName());
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(183, implementationContext.getInstrumentedType().getInternalName(), "<init>", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.VOID_TYPE, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.type)), false);
            methodVisitor.visitInsn(176);
            methodVisitor.visitLabel(label);
            implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            methodVisitor.visitInsn(1);
            methodVisitor.visitInsn(176);
            return new Size(3, 1);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((NullCheckedConstruction)o).type));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.type.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class LabelTranslator implements ByteCodeAppender
    {
        protected static final String NAME = "label";
        private final Class<?> target;
        
        protected LabelTranslator(final Class<?> target) {
            this.target = target;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label nullCheck = new Label();
            final Label end = new Label();
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitJumpInsn(199, nullCheck);
            methodVisitor.visitInsn(1);
            methodVisitor.visitInsn(176);
            methodVisitor.visitLabel(nullCheck);
            implementationContext.getFrameGeneration().same(methodVisitor, CompoundList.of(implementationContext.getInstrumentedType(), (List<? extends TypeDescription>)instrumentedMethod.getParameters().asTypeList()));
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitFieldInsn(180, implementationContext.getInstrumentedType().getInternalName(), "labels", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(Map.class));
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitMethodInsn(185, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Map.class), "get", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class)), true);
            methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.target));
            methodVisitor.visitVarInsn(58, 2);
            methodVisitor.visitVarInsn(25, 2);
            methodVisitor.visitJumpInsn(199, end);
            methodVisitor.visitTypeInsn(187, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.target));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(183, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.target), "<init>", "()V", false);
            methodVisitor.visitVarInsn(58, 2);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitFieldInsn(180, implementationContext.getInstrumentedType().getInternalName(), "labels", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(Map.class));
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(25, 2);
            methodVisitor.visitMethodInsn(185, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Map.class), "put", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class)), true);
            methodVisitor.visitInsn(87);
            methodVisitor.visitLabel(end);
            implementationContext.getFrameGeneration().append(methodVisitor, Collections.singletonList(TypeDescription.ForLoadedType.of(this.target)), CompoundList.of(implementationContext.getInstrumentedType(), (List<? extends TypeDescription>)instrumentedMethod.getParameters().asTypeList()));
            methodVisitor.visitVarInsn(25, 2);
            methodVisitor.visitInsn(176);
            return new Size(3, 3);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((LabelTranslator)o).target));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.target.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class LabelArrayTranslator implements ByteCodeAppender
    {
        protected static final String NAME = "labels";
        private final Class<?> sourceLabel;
        private final Class<?> targetLabel;
        
        protected LabelArrayTranslator(final Class<?> sourceLabel, final Class<?> targetLabel) {
            this.sourceLabel = sourceLabel;
            this.targetLabel = targetLabel;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label nullCheck = new Label();
            final Label loop = new Label();
            final Label end = new Label();
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitJumpInsn(199, nullCheck);
            methodVisitor.visitInsn(1);
            methodVisitor.visitInsn(176);
            methodVisitor.visitLabel(nullCheck);
            implementationContext.getFrameGeneration().same(methodVisitor, CompoundList.of(implementationContext.getInstrumentedType(), (List<? extends TypeDescription>)instrumentedMethod.getParameters().asTypeList()));
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitInsn(190);
            methodVisitor.visitTypeInsn(189, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.targetLabel));
            methodVisitor.visitVarInsn(58, 2);
            methodVisitor.visitInsn(3);
            methodVisitor.visitVarInsn(54, 3);
            methodVisitor.visitLabel(loop);
            implementationContext.getFrameGeneration().append(methodVisitor, Arrays.asList(TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(this.targetLabel)), TypeDescription.ForLoadedType.of(Integer.TYPE)), CompoundList.of(implementationContext.getInstrumentedType(), (List<? extends TypeDescription>)instrumentedMethod.getParameters().asTypeList()));
            methodVisitor.visitVarInsn(21, 3);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitInsn(190);
            methodVisitor.visitJumpInsn(162, end);
            methodVisitor.visitVarInsn(25, 2);
            methodVisitor.visitVarInsn(21, 3);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(21, 3);
            methodVisitor.visitInsn(50);
            methodVisitor.visitMethodInsn(183, implementationContext.getInstrumentedType().getInternalName(), "label", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.targetLabel), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.sourceLabel)), false);
            methodVisitor.visitInsn(83);
            methodVisitor.visitIincInsn(3, 1);
            methodVisitor.visitJumpInsn(167, loop);
            methodVisitor.visitLabel(end);
            implementationContext.getFrameGeneration().chop(methodVisitor, 1, CompoundList.of((List<? extends TypeDefinition>)Collections.singletonList(implementationContext.getInstrumentedType()), (List<? extends TypeDefinition>)instrumentedMethod.getParameters().asTypeList(), (List<? extends TypeDefinition>)Collections.singletonList(TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(this.targetLabel)))));
            methodVisitor.visitVarInsn(25, 2);
            methodVisitor.visitInsn(176);
            return new Size(5, 4);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.sourceLabel.equals(((LabelArrayTranslator)o).sourceLabel) && this.targetLabel.equals(((LabelArrayTranslator)o).targetLabel));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.sourceLabel.hashCode()) * 31 + this.targetLabel.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class HandleTranslator implements ByteCodeAppender
    {
        protected static final String NAME = "handle";
        private final Class<?> sourceHandle;
        private final Class<?> targetHandle;
        
        protected HandleTranslator(final Class<?> sourceHandle, final Class<?> targetHandle) {
            this.sourceHandle = sourceHandle;
            this.targetHandle = targetHandle;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label nullCheck = new Label();
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitJumpInsn(199, nullCheck);
            methodVisitor.visitInsn(1);
            methodVisitor.visitInsn(176);
            methodVisitor.visitLabel(nullCheck);
            implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            methodVisitor.visitTypeInsn(187, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.targetHandle));
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "getTag", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.INT_TYPE, new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "getOwner", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "getName", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "getDesc", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "isInterface", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.BOOLEAN_TYPE, new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitMethodInsn(183, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.targetHandle), "<init>", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.VOID_TYPE, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.INT_TYPE, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.BOOLEAN_TYPE), false);
            methodVisitor.visitInsn(176);
            return new Size(7, 1);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.sourceHandle.equals(((HandleTranslator)o).sourceHandle) && this.targetHandle.equals(((HandleTranslator)o).targetHandle));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.sourceHandle.hashCode()) * 31 + this.targetHandle.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ConstantDynamicTranslator implements ByteCodeAppender
    {
        protected static final String NAME = "constantDyanmic";
        private final Class<?> sourceConstantDynamic;
        private final Class<?> targetConstantDynamic;
        private final Class<?> sourceHandle;
        private final Class<?> targetHandle;
        
        protected ConstantDynamicTranslator(final Class<?> sourceConstantDynamic, final Class<?> targetConstantDynamic, final Class<?> sourceHandle, final Class<?> targetHandle) {
            this.sourceConstantDynamic = sourceConstantDynamic;
            this.targetConstantDynamic = targetConstantDynamic;
            this.sourceHandle = sourceHandle;
            this.targetHandle = targetHandle;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label loop = new Label();
            final Label end = new Label();
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getBootstrapMethodArgumentCount", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.INT_TYPE, new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitTypeInsn(189, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Object.class));
            methodVisitor.visitVarInsn(58, 1);
            methodVisitor.visitInsn(3);
            methodVisitor.visitVarInsn(54, 2);
            methodVisitor.visitLabel(loop);
            implementationContext.getFrameGeneration().append(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE)), instrumentedMethod.getParameters().asTypeList());
            methodVisitor.visitVarInsn(21, 2);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitInsn(190);
            methodVisitor.visitJumpInsn(162, end);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(21, 2);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitVarInsn(21, 2);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getBootstrapMethodArgument", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.INT_TYPE), false);
            methodVisitor.visitMethodInsn(184, implementationContext.getInstrumentedType().getInternalName(), "ldc", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class)), false);
            methodVisitor.visitInsn(83);
            methodVisitor.visitIincInsn(2, 1);
            methodVisitor.visitJumpInsn(167, loop);
            methodVisitor.visitLabel(end);
            implementationContext.getFrameGeneration().chop(methodVisitor, 1, CompoundList.of((List<? extends TypeDescription>)instrumentedMethod.getParameters().asTypeList(), TypeDescription.ForLoadedType.of(Object[].class)));
            methodVisitor.visitTypeInsn(187, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.targetConstantDynamic));
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getName", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getDescriptor", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getBootstrapMethod", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.sourceHandle), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitMethodInsn(184, implementationContext.getInstrumentedType().getInternalName(), "handle", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.targetHandle), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.sourceHandle)), false);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitMethodInsn(183, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.targetConstantDynamic), "<init>", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.VOID_TYPE, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.targetHandle), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object[].class)), false);
            methodVisitor.visitInsn(176);
            methodVisitor.visitMaxs(6, 3);
            return new Size(6, 3);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.sourceConstantDynamic.equals(((ConstantDynamicTranslator)o).sourceConstantDynamic) && this.targetConstantDynamic.equals(((ConstantDynamicTranslator)o).targetConstantDynamic) && this.sourceHandle.equals(((ConstantDynamicTranslator)o).sourceHandle) && this.targetHandle.equals(((ConstantDynamicTranslator)o).targetHandle));
        }
        
        @Override
        public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.sourceConstantDynamic.hashCode()) * 31 + this.targetConstantDynamic.hashCode()) * 31 + this.sourceHandle.hashCode()) * 31 + this.targetHandle.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ConstantTranslator implements ByteCodeAppender
    {
        protected static final String NAME = "constant";
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final Class<?> sourceHandle;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final Class<?> targetHandle;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final Class<?> sourceType;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final Class<?> targetType;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final Class<?> sourceConstantDynamic;
        @MaybeNull
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
        private final Class<?> targetConstantDynamic;
        
        protected ConstantTranslator(@MaybeNull final Class<?> sourceHandle, @MaybeNull final Class<?> targetHandle, @MaybeNull final Class<?> sourceType, @MaybeNull final Class<?> targetType, @MaybeNull final Class<?> sourceConstantDynamic, @MaybeNull final Class<?> targetConstantDynamic) {
            this.sourceHandle = sourceHandle;
            this.targetHandle = targetHandle;
            this.sourceType = sourceType;
            this.targetType = targetType;
            this.sourceConstantDynamic = sourceConstantDynamic;
            this.targetConstantDynamic = targetConstantDynamic;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label noType = new Label();
            final Label noHandle = new Label();
            final Label noConstantDynamic = new Label();
            if (this.sourceType != null && this.targetType != null) {
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitTypeInsn(193, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceType));
                methodVisitor.visitJumpInsn(153, noType);
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceType));
                methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceType), "getDescriptor", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
                methodVisitor.visitMethodInsn(184, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.targetType), "getType", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.targetType), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class)), false);
                methodVisitor.visitInsn(176);
                methodVisitor.visitLabel(noType);
                implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            }
            if (this.sourceHandle != null && this.targetHandle != null) {
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitTypeInsn(193, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle));
                methodVisitor.visitJumpInsn(153, noHandle);
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle));
                methodVisitor.visitMethodInsn(184, implementationContext.getInstrumentedType().getInternalName(), "handle", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.targetHandle), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.sourceHandle)), false);
                methodVisitor.visitInsn(176);
                methodVisitor.visitLabel(noHandle);
                implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            }
            if (this.sourceConstantDynamic != null && this.targetConstantDynamic != null) {
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitTypeInsn(193, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic));
                methodVisitor.visitJumpInsn(153, noConstantDynamic);
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic));
                methodVisitor.visitMethodInsn(184, implementationContext.getInstrumentedType().getInternalName(), "constantDyanmic", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.targetConstantDynamic), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.sourceConstantDynamic)), false);
                methodVisitor.visitInsn(176);
                methodVisitor.visitLabel(noConstantDynamic);
                implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            }
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitInsn(176);
            return new Size(1, 1);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null) {
                return false;
            }
            if (this.getClass() != o.getClass()) {
                return false;
            }
            final Class<?> sourceHandle = this.sourceHandle;
            final Class<?> sourceHandle2 = ((ConstantTranslator)o).sourceHandle;
            final Class<?> clazz2;
            final Class<?> clazz = clazz2 = sourceHandle;
            Label_0065: {
                if (sourceHandle2 != null) {
                    if (clazz2 != null) {
                        if (!clazz.equals(sourceHandle2)) {
                            return false;
                        }
                        break Label_0065;
                    }
                }
                else if (clazz2 == null) {
                    break Label_0065;
                }
                return false;
            }
            final Class<?> targetHandle = this.targetHandle;
            final Class<?> targetHandle2 = ((ConstantTranslator)o).targetHandle;
            final Class<?> clazz4;
            final Class<?> clazz3 = clazz4 = targetHandle;
            Label_0104: {
                if (targetHandle2 != null) {
                    if (clazz4 != null) {
                        if (!clazz3.equals(targetHandle2)) {
                            return false;
                        }
                        break Label_0104;
                    }
                }
                else if (clazz4 == null) {
                    break Label_0104;
                }
                return false;
            }
            final Class<?> sourceType = this.sourceType;
            final Class<?> sourceType2 = ((ConstantTranslator)o).sourceType;
            final Class<?> clazz6;
            final Class<?> clazz5 = clazz6 = sourceType;
            Label_0143: {
                if (sourceType2 != null) {
                    if (clazz6 != null) {
                        if (!clazz5.equals(sourceType2)) {
                            return false;
                        }
                        break Label_0143;
                    }
                }
                else if (clazz6 == null) {
                    break Label_0143;
                }
                return false;
            }
            final Class<?> targetType = this.targetType;
            final Class<?> targetType2 = ((ConstantTranslator)o).targetType;
            final Class<?> clazz8;
            final Class<?> clazz7 = clazz8 = targetType;
            Label_0182: {
                if (targetType2 != null) {
                    if (clazz8 != null) {
                        if (!clazz7.equals(targetType2)) {
                            return false;
                        }
                        break Label_0182;
                    }
                }
                else if (clazz8 == null) {
                    break Label_0182;
                }
                return false;
            }
            final Class<?> sourceConstantDynamic = this.sourceConstantDynamic;
            final Class<?> sourceConstantDynamic2 = ((ConstantTranslator)o).sourceConstantDynamic;
            final Class<?> clazz10;
            final Class<?> clazz9 = clazz10 = sourceConstantDynamic;
            Label_0221: {
                if (sourceConstantDynamic2 != null) {
                    if (clazz10 != null) {
                        if (!clazz9.equals(sourceConstantDynamic2)) {
                            return false;
                        }
                        break Label_0221;
                    }
                }
                else if (clazz10 == null) {
                    break Label_0221;
                }
                return false;
            }
            final Class<?> targetConstantDynamic = this.targetConstantDynamic;
            final Class<?> targetConstantDynamic2 = ((ConstantTranslator)o).targetConstantDynamic;
            final Class<?> clazz12;
            final Class<?> clazz11 = clazz12 = targetConstantDynamic;
            if (targetConstantDynamic2 != null) {
                if (clazz12 != null) {
                    if (!clazz11.equals(targetConstantDynamic2)) {
                        return false;
                    }
                    return true;
                }
            }
            else if (clazz12 == null) {
                return true;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            final int n = this.getClass().hashCode() * 31;
            final Class<?> sourceHandle = this.sourceHandle;
            if (sourceHandle != null) {
                final int n2 = n + sourceHandle.hashCode();
            }
            final int n3 = n * 31;
            final Class<?> targetHandle = this.targetHandle;
            if (targetHandle != null) {
                final int n4 = n3 + targetHandle.hashCode();
            }
            final int n5 = n3 * 31;
            final Class<?> sourceType = this.sourceType;
            if (sourceType != null) {
                final int n6 = n5 + sourceType.hashCode();
            }
            final int n7 = n5 * 31;
            final Class<?> targetType = this.targetType;
            if (targetType != null) {
                final int n8 = n7 + targetType.hashCode();
            }
            final int n9 = n7 * 31;
            final Class<?> sourceConstantDynamic = this.sourceConstantDynamic;
            if (sourceConstantDynamic != null) {
                final int n10 = n9 + sourceConstantDynamic.hashCode();
            }
            final int n11 = n9 * 31;
            final Class<?> targetConstantDynamic = this.targetConstantDynamic;
            if (targetConstantDynamic != null) {
                final int n12 = n11 + targetConstantDynamic.hashCode();
            }
            return n11;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ConstantArrayTranslator implements ByteCodeAppender
    {
        protected static final String NAME = "constants";
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label nullCheck = new Label();
            final Label loop = new Label();
            final Label end = new Label();
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitJumpInsn(199, nullCheck);
            methodVisitor.visitInsn(1);
            methodVisitor.visitInsn(176);
            methodVisitor.visitLabel(nullCheck);
            implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitInsn(190);
            methodVisitor.visitTypeInsn(189, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Object.class));
            methodVisitor.visitVarInsn(58, 1);
            methodVisitor.visitInsn(3);
            methodVisitor.visitVarInsn(54, 2);
            methodVisitor.visitLabel(loop);
            implementationContext.getFrameGeneration().append(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE)), instrumentedMethod.getParameters().asTypeList());
            methodVisitor.visitVarInsn(21, 2);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitInsn(190);
            methodVisitor.visitJumpInsn(162, end);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(21, 2);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitVarInsn(21, 2);
            methodVisitor.visitInsn(50);
            methodVisitor.visitMethodInsn(184, implementationContext.getInstrumentedType().getInternalName(), "constant", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(Object.class)), false);
            methodVisitor.visitInsn(83);
            methodVisitor.visitIincInsn(2, 1);
            methodVisitor.visitJumpInsn(167, loop);
            methodVisitor.visitLabel(end);
            implementationContext.getFrameGeneration().chop(methodVisitor, 1, CompoundList.of((List<? extends TypeDescription>)instrumentedMethod.getParameters().asTypeList(), TypeDescription.ForLoadedType.of(Object[].class)));
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitInsn(176);
            return new Size(4, 3);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass());
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class FrameTranslator implements ByteCodeAppender
    {
        protected static final String NAME = "frames";
        private final Class<?> sourceLabel;
        private final Class<?> targetLabel;
        
        protected FrameTranslator(final Class<?> sourceLabel, final Class<?> targetLabel) {
            this.sourceLabel = sourceLabel;
            this.targetLabel = targetLabel;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label nullCheck = new Label();
            final Label loop = new Label();
            final Label store = new Label();
            final Label end = new Label();
            final Label label = new Label();
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitJumpInsn(199, nullCheck);
            methodVisitor.visitInsn(1);
            methodVisitor.visitInsn(176);
            methodVisitor.visitLabel(nullCheck);
            implementationContext.getFrameGeneration().same(methodVisitor, CompoundList.of(implementationContext.getInstrumentedType(), (List<? extends TypeDescription>)instrumentedMethod.getParameters().asTypeList()));
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitInsn(190);
            methodVisitor.visitTypeInsn(189, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(Object.class));
            methodVisitor.visitVarInsn(58, 2);
            methodVisitor.visitInsn(3);
            methodVisitor.visitVarInsn(54, 3);
            methodVisitor.visitLabel(loop);
            implementationContext.getFrameGeneration().append(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE)), CompoundList.of(implementationContext.getInstrumentedType(), (List<? extends TypeDescription>)instrumentedMethod.getParameters().asTypeList()));
            methodVisitor.visitVarInsn(21, 3);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitInsn(190);
            methodVisitor.visitJumpInsn(162, end);
            methodVisitor.visitVarInsn(25, 2);
            methodVisitor.visitVarInsn(21, 3);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(21, 3);
            methodVisitor.visitInsn(50);
            methodVisitor.visitTypeInsn(193, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceLabel));
            methodVisitor.visitJumpInsn(153, label);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(21, 3);
            methodVisitor.visitInsn(50);
            methodVisitor.visitTypeInsn(192, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceLabel));
            methodVisitor.visitMethodInsn(183, implementationContext.getInstrumentedType().getInternalName(), "label", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.targetLabel), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.sourceLabel)), false);
            methodVisitor.visitJumpInsn(167, store);
            methodVisitor.visitLabel(label);
            implementationContext.getFrameGeneration().full(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE)), CompoundList.of((List<? extends TypeDefinition>)Collections.singletonList(implementationContext.getInstrumentedType()), (List<? extends TypeDefinition>)instrumentedMethod.getParameters().asTypeList(), (List<? extends TypeDefinition>)Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE))));
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(21, 3);
            methodVisitor.visitInsn(50);
            methodVisitor.visitLabel(store);
            implementationContext.getFrameGeneration().full(methodVisitor, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE), TypeDescription.ForLoadedType.of(Object.class)), CompoundList.of((List<? extends TypeDefinition>)Collections.singletonList(implementationContext.getInstrumentedType()), (List<? extends TypeDefinition>)instrumentedMethod.getParameters().asTypeList(), (List<? extends TypeDefinition>)Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE))));
            methodVisitor.visitInsn(83);
            methodVisitor.visitIincInsn(3, 1);
            methodVisitor.visitJumpInsn(167, loop);
            methodVisitor.visitLabel(end);
            implementationContext.getFrameGeneration().chop(methodVisitor, 1, CompoundList.of((List<? extends TypeDefinition>)Collections.singletonList(implementationContext.getInstrumentedType()), (List<? extends TypeDefinition>)instrumentedMethod.getParameters().asTypeList(), (List<? extends TypeDefinition>)Collections.singletonList(TypeDescription.ForLoadedType.of(Object[].class))));
            methodVisitor.visitVarInsn(25, 2);
            methodVisitor.visitInsn(176);
            return new Size(5, 4);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.sourceLabel.equals(((FrameTranslator)o).sourceLabel) && this.targetLabel.equals(((FrameTranslator)o).targetLabel));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.sourceLabel.hashCode()) * 31 + this.targetLabel.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class TypePathTranslator implements ByteCodeAppender
    {
        protected static final String NAME = "typePath";
        private final Class<?> sourceTypePath;
        private final Class<?> targetTypePath;
        
        protected TypePathTranslator(final Class<?> sourceTypePath, final Class<?> targetTypePath) {
            this.sourceTypePath = sourceTypePath;
            this.targetTypePath = targetTypePath;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label nullCheck = new Label();
            final Label end = new Label();
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitJumpInsn(199, nullCheck);
            methodVisitor.visitInsn(1);
            methodVisitor.visitJumpInsn(167, end);
            implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            methodVisitor.visitLabel(nullCheck);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.sourceTypePath), "toString", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class), new ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type[0]), false);
            methodVisitor.visitMethodInsn(184, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getInternalName(this.targetTypePath), "fromString", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.targetTypePath), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(String.class)), false);
            methodVisitor.visitLabel(end);
            implementationContext.getFrameGeneration().same1(methodVisitor, TypeDescription.ForLoadedType.of(this.targetTypePath), instrumentedMethod.getParameters().asTypeList());
            methodVisitor.visitInsn(176);
            return new Size(1, 2);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.sourceTypePath.equals(((TypePathTranslator)o).sourceTypePath) && this.targetTypePath.equals(((TypePathTranslator)o).targetTypePath));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.sourceTypePath.hashCode()) * 31 + this.targetTypePath.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class AttributeTranslator implements ByteCodeAppender
    {
        protected static final String NAME = "attribute";
        private final Class<?> sourceAttribute;
        private final Class<?> targetAttribute;
        private final TypeDescription sourceWrapper;
        private final TypeDescription targetWrapper;
        
        protected AttributeTranslator(final Class<?> sourceAttribute, final Class<?> targetAttribute, final TypeDescription sourceWrapper, final TypeDescription targetWrapper) {
            this.sourceAttribute = sourceAttribute;
            this.targetAttribute = targetAttribute;
            this.sourceWrapper = sourceWrapper;
            this.targetWrapper = targetWrapper;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final Label nullCheck = new Label();
            final Label wrapperCheck = new Label();
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitJumpInsn(199, nullCheck);
            methodVisitor.visitInsn(1);
            methodVisitor.visitInsn(176);
            methodVisitor.visitLabel(nullCheck);
            implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitTypeInsn(193, this.targetWrapper.getInternalName());
            methodVisitor.visitJumpInsn(153, wrapperCheck);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitTypeInsn(192, this.targetWrapper.getInternalName());
            methodVisitor.visitFieldInsn(180, this.targetWrapper.getInternalName(), "delegate", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getDescriptor(this.sourceAttribute));
            methodVisitor.visitInsn(176);
            methodVisitor.visitLabel(wrapperCheck);
            implementationContext.getFrameGeneration().same(methodVisitor, instrumentedMethod.getParameters().asTypeList());
            methodVisitor.visitTypeInsn(187, this.sourceWrapper.getInternalName());
            methodVisitor.visitInsn(89);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(183, this.sourceWrapper.getInternalName(), "<init>", ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getMethodDescriptor(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.VOID_TYPE, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.getType(this.targetAttribute)), false);
            methodVisitor.visitInsn(176);
            return new Size(3, 1);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.sourceAttribute.equals(((AttributeTranslator)o).sourceAttribute) && this.targetAttribute.equals(((AttributeTranslator)o).targetAttribute) && this.sourceWrapper.equals(((AttributeTranslator)o).sourceWrapper) && this.targetWrapper.equals(((AttributeTranslator)o).targetWrapper));
        }
        
        @Override
        public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.sourceAttribute.hashCode()) * 31 + this.targetAttribute.hashCode()) * 31 + this.sourceWrapper.hashCode()) * 31 + this.targetWrapper.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class CreateClassVisitorFactory<S> implements PrivilegedAction<ClassVisitorFactory<S>>
    {
        private final Class<S> classVisitor;
        private final ByteBuddy byteBuddy;
        
        protected CreateClassVisitorFactory(final Class<S> classVisitor, final ByteBuddy byteBuddy) {
            this.classVisitor = classVisitor;
            this.byteBuddy = byteBuddy;
        }
        
        public ClassVisitorFactory<S> run() {
            if (!ClassVisitor.class.getSimpleName().equals(this.classVisitor.getSimpleName())) {
                throw new IllegalArgumentException("Expected a class named " + ClassVisitor.class.getSimpleName() + ": " + this.classVisitor);
            }
            try {
                final String prefix = this.classVisitor.getPackage().getName();
                final Map<Class<?>, Class<?>> utilities = new HashMap<Class<?>, Class<?>>();
                for (final Class<?> type : Arrays.asList(Attribute.class, Label.class, ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.class, TypePath.class, Handle.class, ConstantDynamic.class)) {
                    Class<?> utility;
                    try {
                        utility = Class.forName(prefix + "." + type.getSimpleName(), false, this.classVisitor.getClassLoader());
                    }
                    catch (final ClassNotFoundException ignored) {
                        continue;
                    }
                    utilities.put(type, utility);
                }
                if (utilities.containsKey(Label.class)) {
                    utilities.put(Label[].class, Class.forName("[L" + utilities.get(Label.class).getName() + ";", false, this.classVisitor.getClassLoader()));
                }
                final Map<Class<?>, Class<?>> equivalents = new HashMap<Class<?>, Class<?>>();
                final Map<Class<?>, DynamicType.Builder<?>> builders = new HashMap<Class<?>, DynamicType.Builder<?>>();
                for (final Class<?> type2 : Arrays.asList(ClassVisitor.class, AnnotationVisitor.class, ModuleVisitor.class, RecordComponentVisitor.class, FieldVisitor.class, MethodVisitor.class)) {
                    Class<?> equivalent;
                    try {
                        equivalent = Class.forName(prefix + "." + type2.getSimpleName(), false, this.classVisitor.getClassLoader());
                    }
                    catch (final ClassNotFoundException ignored2) {
                        continue;
                    }
                    DynamicType.Builder<?> wrapper;
                    DynamicType.Builder<?> unwrapper;
                    if (type2 == MethodVisitor.class) {
                        wrapper = toMethodVisitorBuilder(this.byteBuddy, type2, equivalent, TypePath.class, utilities.get(TypePath.class), Label.class, utilities.get(Label.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.class, utilities.get(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.class), Handle.class, utilities.get(Handle.class), ConstantDynamic.class, utilities.get(ConstantDynamic.class));
                        unwrapper = toMethodVisitorBuilder(this.byteBuddy, equivalent, type2, utilities.get(TypePath.class), TypePath.class, utilities.get(Label.class), Label.class, utilities.get(ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.class), ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type.class, utilities.get(Handle.class), Handle.class, utilities.get(ConstantDynamic.class), ConstantDynamic.class);
                    }
                    else {
                        wrapper = toVisitorBuilder(this.byteBuddy, type2, equivalent, TypePath.class, utilities.get(TypePath.class), new Implementation.Simple(new StackManipulation[] { MethodReturn.VOID }));
                        unwrapper = toVisitorBuilder(this.byteBuddy, equivalent, type2, utilities.get(TypePath.class), TypePath.class, new Implementation.Simple(new StackManipulation[] { MethodReturn.VOID }));
                    }
                    equivalents.put(type2, equivalent);
                    builders.put(type2, wrapper);
                    builders.put(equivalent, unwrapper);
                }
                final List<DynamicType> dynamicTypes = new ArrayList<DynamicType>();
                final Map<Class<?>, TypeDescription> generated = new HashMap<Class<?>, TypeDescription>();
                DynamicType sourceAttribute;
                DynamicType targetAttribute;
                if (utilities.containsKey(Attribute.class)) {
                    final DynamicType.Builder<?> source = this.byteBuddy.subclass((Class<?>)Attribute.class, ConstructorStrategy.Default.NO_CONSTRUCTORS);
                    final DynamicType.Builder<?> target = this.byteBuddy.subclass(utilities.get(Attribute.class), ConstructorStrategy.Default.NO_CONSTRUCTORS);
                    sourceAttribute = toAttributeWrapper(source, Attribute.class, utilities.get(Attribute.class), source.toTypeDescription(), target.toTypeDescription());
                    dynamicTypes.add(sourceAttribute);
                    targetAttribute = toAttributeWrapper(target, utilities.get(Attribute.class), Attribute.class, target.toTypeDescription(), source.toTypeDescription());
                    dynamicTypes.add(targetAttribute);
                }
                else {
                    sourceAttribute = null;
                    targetAttribute = null;
                }
                for (final Map.Entry<Class<?>, Class<?>> entry : equivalents.entrySet()) {
                    DynamicType.Builder<?> wrapper2 = builders.get(entry.getKey());
                    DynamicType.Builder<?> unwrapper2 = builders.get(entry.getValue());
                    for (final Method method : entry.getKey().getMethods()) {
                        if (method.getDeclaringClass() != Object.class) {
                            final Class<?>[] parameter = method.getParameterTypes();
                            final Class<?>[] match = new Class[parameter.length];
                            final List<MethodCall.ArgumentLoader.Factory> left = new ArrayList<MethodCall.ArgumentLoader.Factory>(parameter.length);
                            final List<MethodCall.ArgumentLoader.Factory> right = new ArrayList<MethodCall.ArgumentLoader.Factory>(match.length);
                            boolean unsupported = false;
                            boolean unresolved = false;
                            int offset = 1;
                            for (int index = 0; index < parameter.length; ++index) {
                                if (entry.getKey() == MethodVisitor.class && parameter[index] == Label.class) {
                                    match[index] = utilities.get(Label.class);
                                    left.add(toConvertedParameter(builders.get(entry.getKey()).toTypeDescription(), match[index], "label", offset, true));
                                    right.add(toConvertedParameter(builders.get(entry.getValue()).toTypeDescription(), parameter[index], "label", offset, true));
                                }
                                else if (entry.getKey() == MethodVisitor.class && parameter[index] == Label[].class) {
                                    match[index] = utilities.get(Label[].class);
                                    left.add(toConvertedParameter(builders.get(entry.getKey()).toTypeDescription(), match[index], "labels", offset, true));
                                    right.add(toConvertedParameter(builders.get(entry.getValue()).toTypeDescription(), parameter[index], "labels", offset, true));
                                }
                                else if (parameter[index] == TypePath.class) {
                                    match[index] = utilities.get(TypePath.class);
                                    left.add(toConvertedParameter(builders.get(entry.getKey()).toTypeDescription(), match[index], "typePath", offset, false));
                                    right.add(toConvertedParameter(builders.get(entry.getValue()).toTypeDescription(), parameter[index], "typePath", offset, false));
                                }
                                else if (entry.getKey() == MethodVisitor.class && parameter[index] == Handle.class) {
                                    match[index] = utilities.get(Handle.class);
                                    left.add(toConvertedParameter(builders.get(entry.getKey()).toTypeDescription(), match[index], "handle", offset, false));
                                    right.add(toConvertedParameter(builders.get(entry.getValue()).toTypeDescription(), parameter[index], "handle", offset, false));
                                }
                                else if (entry.getKey() == MethodVisitor.class && parameter[index] == Object.class) {
                                    match[index] = Object.class;
                                    left.add(toConvertedParameter(builders.get(entry.getKey()).toTypeDescription(), Object.class, "constant", offset, false));
                                    right.add(toConvertedParameter(builders.get(entry.getValue()).toTypeDescription(), Object.class, "constant", offset, false));
                                }
                                else if (entry.getKey() == MethodVisitor.class && parameter[index] == Object[].class) {
                                    match[index] = Object[].class;
                                    if (method.getName().equals("visitFrame")) {
                                        left.add(toConvertedParameter(builders.get(entry.getKey()).toTypeDescription(), Object[].class, "frames", offset, true));
                                        right.add(toConvertedParameter(builders.get(entry.getValue()).toTypeDescription(), Object[].class, "frames", offset, true));
                                    }
                                    else {
                                        left.add(toConvertedParameter(builders.get(entry.getKey()).toTypeDescription(), Object[].class, "constants", offset, false));
                                        right.add(toConvertedParameter(builders.get(entry.getValue()).toTypeDescription(), Object[].class, "constants", offset, false));
                                    }
                                }
                                else if (parameter[index] == Attribute.class) {
                                    match[index] = utilities.get(Attribute.class);
                                    if (sourceAttribute != null && targetAttribute != null) {
                                        left.add(toConvertedParameter(targetAttribute.getTypeDescription(), utilities.get(Attribute.class), "attribute", offset, false));
                                        right.add(toConvertedParameter(sourceAttribute.getTypeDescription(), Attribute.class, "attribute", offset, false));
                                    }
                                    else {
                                        unsupported = true;
                                    }
                                }
                                else {
                                    match[index] = parameter[index];
                                    left.add(new MethodCall.ArgumentLoader.ForMethodParameter.Factory(index));
                                    right.add(new MethodCall.ArgumentLoader.ForMethodParameter.Factory(index));
                                }
                                if (match[index] == null) {
                                    unresolved = true;
                                    break;
                                }
                                offset += ((parameter[index] == Long.TYPE || parameter[index] == Double.TYPE) ? 2 : 1);
                            }
                            Method target2;
                            if (unresolved) {
                                target2 = null;
                                unsupported = true;
                            }
                            else {
                                try {
                                    target2 = entry.getValue().getMethod(method.getName(), (Class[])match);
                                }
                                catch (final NoSuchMethodException ignored3) {
                                    target2 = null;
                                    unsupported = true;
                                }
                            }
                            if (unsupported) {
                                wrapper2 = wrapper2.method(ElementMatchers.is(method)).intercept(ExceptionMethod.throwing(UnsupportedOperationException.class));
                                if (target2 != null) {
                                    unwrapper2 = unwrapper2.method(ElementMatchers.is(target2)).intercept(ExceptionMethod.throwing(UnsupportedOperationException.class));
                                }
                            }
                            else {
                                MethodCall wrapping = MethodCall.invoke(target2).onField("delegate").with(left);
                                MethodCall unwrapping = MethodCall.invoke(method).onField("delegate").with(right);
                                final Class<?> returned = equivalents.get(method.getReturnType());
                                if (returned != null) {
                                    wrapping = MethodCall.invoke((MethodDescription)builders.get(method.getReturnType()).toTypeDescription().getDeclaredMethods().filter(ElementMatchers.named("wrap")).getOnly()).withMethodCall(wrapping);
                                    unwrapping = MethodCall.invoke((MethodDescription)builders.get(returned).toTypeDescription().getDeclaredMethods().filter(ElementMatchers.named("wrap")).getOnly()).withMethodCall(unwrapping);
                                }
                                wrapper2 = wrapper2.method(ElementMatchers.is(method)).intercept(wrapping);
                                unwrapper2 = unwrapper2.method(ElementMatchers.is(target2)).intercept(unwrapping);
                            }
                        }
                    }
                    final DynamicType left2 = wrapper2.make();
                    final DynamicType right2 = unwrapper2.make();
                    generated.put(entry.getKey(), left2.getTypeDescription());
                    generated.put(entry.getValue(), right2.getTypeDescription());
                    dynamicTypes.add(left2);
                    dynamicTypes.add(right2);
                }
                final ClassLoader classLoader = new MultipleParentClassLoader.Builder(false).appendMostSpecific(ClassVisitor.class, this.classVisitor).build();
                final ClassVisitorFactory<S> factory = (ClassVisitorFactory<S>)this.byteBuddy.subclass(ClassVisitorFactory.class, ConstructorStrategy.Default.IMITATE_SUPER_CLASS_OPENING).method(ElementMatchers.named("wrap")).intercept(MethodCall.construct((MethodDescription)generated.get(this.classVisitor).getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly()).withArgument(0)).method(ElementMatchers.named("unwrap")).intercept(MethodCall.construct((MethodDescription)generated.get(ClassVisitor.class).getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly()).withArgument(0).withAssigner(Assigner.DEFAULT, Assigner.Typing.DYNAMIC)).make().include(dynamicTypes).load(classLoader).getLoaded().getConstructor(Class.class).newInstance(this.classVisitor);
                if (classLoader instanceof MultipleParentClassLoader && classLoader != ClassVisitor.class.getClassLoader() && classLoader != this.classVisitor.getClassLoader() && !((MultipleParentClassLoader)classLoader).seal()) {
                    throw new IllegalStateException("Failed to seal multiple parent class loader: " + classLoader);
                }
                return factory;
            }
            catch (final Exception exception) {
                throw new IllegalArgumentException("Failed to generate factory for " + this.classVisitor.getName(), exception);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classVisitor.equals(((CreateClassVisitorFactory)o).classVisitor) && this.byteBuddy.equals(((CreateClassVisitorFactory)o).byteBuddy));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.classVisitor.hashCode()) * 31 + this.byteBuddy.hashCode();
        }
    }
}
