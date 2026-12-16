// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Addition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Multiplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class HashCodeMethod implements Implementation
{
    private static final int DEFAULT_OFFSET = 17;
    private static final int DEFAULT_MULTIPLIER = 31;
    private static final MethodDescription.InDefinedShape HASH_CODE;
    private static final MethodDescription.InDefinedShape GET_CLASS;
    private final OffsetProvider offsetProvider;
    private final int multiplier;
    private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> ignored;
    private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> nonNullable;
    private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> identity;
    
    protected HashCodeMethod(final OffsetProvider offsetProvider) {
        this(offsetProvider, 31, ElementMatchers.none(), ElementMatchers.none(), ElementMatchers.none());
    }
    
    private HashCodeMethod(final OffsetProvider offsetProvider, final int multiplier, final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> ignored, final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> nonNullable, final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> identity) {
        this.offsetProvider = offsetProvider;
        this.multiplier = multiplier;
        this.ignored = ignored;
        this.nonNullable = nonNullable;
        this.identity = identity;
    }
    
    public static HashCodeMethod usingSuperClassOffset() {
        return new HashCodeMethod(OffsetProvider.ForSuperMethodCall.INSTANCE);
    }
    
    public static HashCodeMethod usingTypeHashOffset(final boolean dynamic) {
        return new HashCodeMethod(dynamic ? OffsetProvider.ForDynamicTypeHash.INSTANCE : OffsetProvider.ForStaticTypeHash.INSTANCE);
    }
    
    public static HashCodeMethod usingDefaultOffset() {
        return usingOffset(17);
    }
    
    public static HashCodeMethod usingOffset(final int value) {
        return new HashCodeMethod(new OffsetProvider.ForFixedValue(value));
    }
    
    public HashCodeMethod withIgnoredFields(final ElementMatcher<? super FieldDescription.InDefinedShape> ignored) {
        return new HashCodeMethod(this.offsetProvider, this.multiplier, this.ignored.or(ignored), this.nonNullable, this.identity);
    }
    
    public HashCodeMethod withNonNullableFields(final ElementMatcher<? super FieldDescription.InDefinedShape> nonNullable) {
        return new HashCodeMethod(this.offsetProvider, this.multiplier, this.ignored, this.nonNullable.or(nonNullable), this.identity);
    }
    
    public HashCodeMethod withIdentityFields(final ElementMatcher<? super FieldDescription.InDefinedShape> identity) {
        return new HashCodeMethod(this.offsetProvider, this.multiplier, this.ignored, this.nonNullable, this.identity.or(identity));
    }
    
    public Implementation withMultiplier(final int multiplier) {
        if (multiplier == 0) {
            throw new IllegalArgumentException("Hash code multiplier must not be zero");
        }
        return new HashCodeMethod(this.offsetProvider, multiplier, this.ignored, this.nonNullable, this.identity);
    }
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return instrumentedType;
    }
    
    public ByteCodeAppender appender(final Target implementationTarget) {
        if (implementationTarget.getInstrumentedType().isInterface()) {
            throw new IllegalStateException("Cannot implement meaningful hash code method for " + implementationTarget.getInstrumentedType());
        }
        return new Appender(this.offsetProvider.resolve(implementationTarget.getInstrumentedType()), this.multiplier, implementationTarget.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.not(ElementMatchers.isStatic().or((ElementMatcher<? super Object>)this.ignored))), this.nonNullable, this.identity);
    }
    
    static {
        HASH_CODE = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isHashCode()).getOnly();
        GET_CLASS = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.named("getClass").and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0))).getOnly();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.multiplier == ((HashCodeMethod)o).multiplier && this.offsetProvider.equals(((HashCodeMethod)o).offsetProvider) && this.ignored.equals(((HashCodeMethod)o).ignored) && this.nonNullable.equals(((HashCodeMethod)o).nonNullable) && this.identity.equals(((HashCodeMethod)o).identity));
    }
    
    @Override
    public int hashCode() {
        return ((((this.getClass().hashCode() * 31 + this.offsetProvider.hashCode()) * 31 + this.multiplier) * 31 + this.ignored.hashCode()) * 31 + this.nonNullable.hashCode()) * 31 + this.identity.hashCode();
    }
    
    protected enum ValueTransformer implements StackManipulation
    {
        LONG {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitInsn(92);
                methodVisitor.visitIntInsn(16, 32);
                methodVisitor.visitInsn(125);
                methodVisitor.visitInsn(131);
                methodVisitor.visitInsn(136);
                return new Size(-1, 3);
            }
        }, 
        FLOAT {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/lang/Float", "floatToIntBits", "(F)I", false);
                return Size.ZERO;
            }
        }, 
        DOUBLE {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/lang/Double", "doubleToLongBits", "(D)J", false);
                methodVisitor.visitInsn(92);
                methodVisitor.visitIntInsn(16, 32);
                methodVisitor.visitInsn(125);
                methodVisitor.visitInsn(131);
                methodVisitor.visitInsn(136);
                return new Size(-1, 3);
            }
        }, 
        BOOLEAN_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([Z)I", false);
                return Size.ZERO;
            }
        }, 
        BYTE_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([B)I", false);
                return Size.ZERO;
            }
        }, 
        SHORT_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([S)I", false);
                return Size.ZERO;
            }
        }, 
        CHARACTER_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([C)I", false);
                return Size.ZERO;
            }
        }, 
        INTEGER_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([I)I", false);
                return Size.ZERO;
            }
        }, 
        LONG_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([J)I", false);
                return Size.ZERO;
            }
        }, 
        FLOAT_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([F)I", false);
                return Size.ZERO;
            }
        }, 
        DOUBLE_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([D)I", false);
                return Size.ZERO;
            }
        }, 
        REFERENCE_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([Ljava/lang/Object;)I", false);
                return Size.ZERO;
            }
        }, 
        NESTED_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "deepHashCode", "([Ljava/lang/Object;)I", false);
                return Size.ZERO;
            }
        }, 
        REFERENCE_IDENTITY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/lang/System", "identityHashCode", "(Ljava/lang/Object;)I", false);
                return Size.ZERO;
            }
        };
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public static StackManipulation of(final TypeDefinition typeDefinition) {
            if (typeDefinition.represents(Boolean.TYPE) || typeDefinition.represents(Byte.TYPE) || typeDefinition.represents(Short.TYPE) || typeDefinition.represents(Character.TYPE) || typeDefinition.represents(Integer.TYPE)) {
                return Trivial.INSTANCE;
            }
            if (typeDefinition.represents(Long.TYPE)) {
                return ValueTransformer.LONG;
            }
            if (typeDefinition.represents(Float.TYPE)) {
                return ValueTransformer.FLOAT;
            }
            if (typeDefinition.represents(Double.TYPE)) {
                return ValueTransformer.DOUBLE;
            }
            if (typeDefinition.represents(boolean[].class)) {
                return ValueTransformer.BOOLEAN_ARRAY;
            }
            if (typeDefinition.represents(byte[].class)) {
                return ValueTransformer.BYTE_ARRAY;
            }
            if (typeDefinition.represents(short[].class)) {
                return ValueTransformer.SHORT_ARRAY;
            }
            if (typeDefinition.represents(char[].class)) {
                return ValueTransformer.CHARACTER_ARRAY;
            }
            if (typeDefinition.represents(int[].class)) {
                return ValueTransformer.INTEGER_ARRAY;
            }
            if (typeDefinition.represents(long[].class)) {
                return ValueTransformer.LONG_ARRAY;
            }
            if (typeDefinition.represents(float[].class)) {
                return ValueTransformer.FLOAT_ARRAY;
            }
            if (typeDefinition.represents(double[].class)) {
                return ValueTransformer.DOUBLE_ARRAY;
            }
            if (typeDefinition.isArray()) {
                return typeDefinition.getComponentType().isArray() ? ValueTransformer.NESTED_ARRAY : ValueTransformer.REFERENCE_ARRAY;
            }
            return MethodInvocation.invoke(HashCodeMethod.HASH_CODE).virtual(typeDefinition.asErasure());
        }
        
        public boolean isValid() {
            return true;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class Appender implements ByteCodeAppender
    {
        private final StackManipulation initialValue;
        private final int multiplier;
        private final List<FieldDescription.InDefinedShape> fieldDescriptions;
        private final ElementMatcher<? super FieldDescription.InDefinedShape> nonNullable;
        private final ElementMatcher<? super FieldDescription.InDefinedShape> identity;
        
        protected Appender(final StackManipulation initialValue, final int multiplier, final List<FieldDescription.InDefinedShape> fieldDescriptions, final ElementMatcher<? super FieldDescription.InDefinedShape> nonNullable, final ElementMatcher<? super FieldDescription.InDefinedShape> identity) {
            this.initialValue = initialValue;
            this.multiplier = multiplier;
            this.fieldDescriptions = fieldDescriptions;
            this.nonNullable = nonNullable;
            this.identity = identity;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
            if (instrumentedMethod.isStatic()) {
                throw new IllegalStateException("Hash code method must not be static: " + instrumentedMethod);
            }
            if (!instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                throw new IllegalStateException("Hash code method does not return primitive integer: " + instrumentedMethod);
            }
            final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(2 + this.fieldDescriptions.size() * 8);
            stackManipulations.add(this.initialValue);
            int padding = 0;
            for (final FieldDescription.InDefinedShape fieldDescription : this.fieldDescriptions) {
                stackManipulations.add(IntegerConstant.forValue(this.multiplier));
                stackManipulations.add(Multiplication.INTEGER);
                stackManipulations.add(MethodVariableAccess.loadThis());
                stackManipulations.add(FieldAccess.forField(fieldDescription).read());
                if (!fieldDescription.getType().isPrimitive() && this.identity.matches(fieldDescription)) {
                    stackManipulations.add(ValueTransformer.REFERENCE_IDENTITY);
                    stackManipulations.add(Addition.INTEGER);
                }
                else {
                    final NullValueGuard nullValueGuard = (fieldDescription.getType().isPrimitive() || fieldDescription.getType().isArray() || this.nonNullable.matches(fieldDescription)) ? NullValueGuard.NoOp.INSTANCE : new NullValueGuard.UsingJump(instrumentedMethod);
                    stackManipulations.add(nullValueGuard.before());
                    stackManipulations.add(ValueTransformer.of(fieldDescription.getType()));
                    stackManipulations.add(Addition.INTEGER);
                    stackManipulations.add(nullValueGuard.after());
                    padding = Math.max(padding, nullValueGuard.getRequiredVariablePadding());
                }
            }
            stackManipulations.add(MethodReturn.INTEGER);
            return new Size(new StackManipulation.Compound(stackManipulations).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize() + padding);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.multiplier == ((Appender)o).multiplier && this.initialValue.equals(((Appender)o).initialValue) && this.fieldDescriptions.equals(((Appender)o).fieldDescriptions) && this.nonNullable.equals(((Appender)o).nonNullable) && this.identity.equals(((Appender)o).identity));
        }
        
        @Override
        public int hashCode() {
            return ((((this.getClass().hashCode() * 31 + this.initialValue.hashCode()) * 31 + this.multiplier) * 31 + this.fieldDescriptions.hashCode()) * 31 + this.nonNullable.hashCode()) * 31 + this.identity.hashCode();
        }
    }
    
    protected interface NullValueGuard
    {
        StackManipulation before();
        
        StackManipulation after();
        
        int getRequiredVariablePadding();
        
        public enum NoOp implements NullValueGuard
        {
            INSTANCE;
            
            public StackManipulation before() {
                return StackManipulation.Trivial.INSTANCE;
            }
            
            public StackManipulation after() {
                return StackManipulation.Trivial.INSTANCE;
            }
            
            public int getRequiredVariablePadding() {
                return StackSize.ZERO.getSize();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class UsingJump implements NullValueGuard
        {
            private final MethodDescription instrumentedMethod;
            private final Label label;
            
            protected UsingJump(final MethodDescription instrumentedMethod) {
                this.instrumentedMethod = instrumentedMethod;
                this.label = new Label();
            }
            
            public StackManipulation before() {
                return new BeforeInstruction();
            }
            
            public StackManipulation after() {
                return new AfterInstruction();
            }
            
            public int getRequiredVariablePadding() {
                return 1;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedMethod.equals(((UsingJump)o).instrumentedMethod) && this.label.equals(((UsingJump)o).label));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.label.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class BeforeInstruction extends StackManipulation.AbstractBase
            {
                final /* synthetic */ UsingJump this$0;
                
                public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                    methodVisitor.visitVarInsn(58, UsingJump.this.instrumentedMethod.getStackSize());
                    methodVisitor.visitVarInsn(25, UsingJump.this.instrumentedMethod.getStackSize());
                    methodVisitor.visitJumpInsn(198, UsingJump.this.label);
                    methodVisitor.visitVarInsn(25, UsingJump.this.instrumentedMethod.getStackSize());
                    return StackManipulation.Size.ZERO;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && UsingJump.this.equals(((BeforeInstruction)o).this$0));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + UsingJump.this.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class AfterInstruction extends StackManipulation.AbstractBase
            {
                final /* synthetic */ UsingJump this$0;
                
                public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                    methodVisitor.visitLabel(UsingJump.this.label);
                    implementationContext.getFrameGeneration().same1(methodVisitor, TypeDescription.ForLoadedType.of(Integer.TYPE), Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
                    return StackManipulation.Size.ZERO;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && UsingJump.this.equals(((AfterInstruction)o).this$0));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + UsingJump.this.hashCode();
                }
            }
        }
    }
    
    protected interface OffsetProvider
    {
        StackManipulation resolve(final TypeDescription p0);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForFixedValue implements OffsetProvider
        {
            private final int value;
            
            protected ForFixedValue(final int value) {
                this.value = value;
            }
            
            public StackManipulation resolve(final TypeDescription instrumentedType) {
                return IntegerConstant.forValue(this.value);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((ForFixedValue)o).value);
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.value;
            }
        }
        
        public enum ForSuperMethodCall implements OffsetProvider
        {
            INSTANCE;
            
            public StackManipulation resolve(final TypeDescription instrumentedType) {
                final TypeDefinition superClass = instrumentedType.getSuperClass();
                if (superClass == null) {
                    throw new IllegalStateException(instrumentedType + " does not declare a super class");
                }
                return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodInvocation.invoke(HashCodeMethod.HASH_CODE).special(superClass.asErasure()) });
            }
        }
        
        public enum ForStaticTypeHash implements OffsetProvider
        {
            INSTANCE;
            
            public StackManipulation resolve(final TypeDescription instrumentedType) {
                return new StackManipulation.Compound(new StackManipulation[] { ClassConstant.of(instrumentedType), MethodInvocation.invoke(HashCodeMethod.HASH_CODE).virtual(TypeDescription.ForLoadedType.of(Class.class)) });
            }
        }
        
        public enum ForDynamicTypeHash implements OffsetProvider
        {
            INSTANCE;
            
            public StackManipulation resolve(final TypeDescription instrumentedType) {
                return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodInvocation.invoke(HashCodeMethod.GET_CLASS).virtual(instrumentedType), MethodInvocation.invoke(HashCodeMethod.HASH_CODE).virtual(TypeDescription.ForLoadedType.of(Class.class)) });
            }
        }
    }
}
