// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.InstanceCheck;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class EqualsMethod implements Implementation
{
    private static final MethodDescription.InDefinedShape EQUALS;
    private final SuperClassCheck superClassCheck;
    private final TypeCompatibilityCheck typeCompatibilityCheck;
    private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> ignored;
    private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> nonNullable;
    private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> identity;
    private final Comparator<? super FieldDescription.InDefinedShape> comparator;
    
    protected EqualsMethod(final SuperClassCheck superClassCheck) {
        this(superClassCheck, TypeCompatibilityCheck.EXACT, ElementMatchers.none(), ElementMatchers.none(), ElementMatchers.none(), NaturalOrderComparator.INSTANCE);
    }
    
    private EqualsMethod(final SuperClassCheck superClassCheck, final TypeCompatibilityCheck typeCompatibilityCheck, final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> ignored, final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> nonNullable, final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> identity, final Comparator<? super FieldDescription.InDefinedShape> comparator) {
        this.superClassCheck = superClassCheck;
        this.typeCompatibilityCheck = typeCompatibilityCheck;
        this.ignored = ignored;
        this.nonNullable = nonNullable;
        this.identity = identity;
        this.comparator = comparator;
    }
    
    public static EqualsMethod requiringSuperClassEquality() {
        return new EqualsMethod(SuperClassCheck.ENABLED);
    }
    
    public static EqualsMethod isolated() {
        return new EqualsMethod(SuperClassCheck.DISABLED);
    }
    
    public EqualsMethod withIgnoredFields(final ElementMatcher<? super FieldDescription.InDefinedShape> ignored) {
        return new EqualsMethod(this.superClassCheck, this.typeCompatibilityCheck, this.ignored.or(ignored), this.nonNullable, this.identity, this.comparator);
    }
    
    public EqualsMethod withNonNullableFields(final ElementMatcher<? super FieldDescription.InDefinedShape> nonNullable) {
        return new EqualsMethod(this.superClassCheck, this.typeCompatibilityCheck, this.ignored, this.nonNullable.or(nonNullable), this.identity, this.comparator);
    }
    
    public EqualsMethod withIdentityFields(final ElementMatcher<? super FieldDescription.InDefinedShape> identity) {
        return new EqualsMethod(this.superClassCheck, this.typeCompatibilityCheck, this.ignored, this.nonNullable, this.identity.or(identity), this.comparator);
    }
    
    public EqualsMethod withPrimitiveTypedFieldsFirst() {
        return this.withFieldOrder(TypePropertyComparator.FOR_PRIMITIVE_TYPES);
    }
    
    public EqualsMethod withEnumerationTypedFieldsFirst() {
        return this.withFieldOrder(TypePropertyComparator.FOR_ENUMERATION_TYPES);
    }
    
    public EqualsMethod withPrimitiveWrapperTypedFieldsFirst() {
        return this.withFieldOrder(TypePropertyComparator.FOR_PRIMITIVE_WRAPPER_TYPES);
    }
    
    public EqualsMethod withStringTypedFieldsFirst() {
        return this.withFieldOrder(TypePropertyComparator.FOR_STRING_TYPES);
    }
    
    public EqualsMethod withFieldOrder(final Comparator<? super FieldDescription.InDefinedShape> comparator) {
        return new EqualsMethod(this.superClassCheck, this.typeCompatibilityCheck, this.ignored, this.nonNullable, this.identity, new CompoundComparator((Comparator<? super FieldDescription.InDefinedShape>[])new Comparator[] { this.comparator, comparator }));
    }
    
    public Implementation withSubclassEquality() {
        return new EqualsMethod(this.superClassCheck, TypeCompatibilityCheck.SUBCLASS, this.ignored, this.nonNullable, this.identity, this.comparator);
    }
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return instrumentedType;
    }
    
    public ByteCodeAppender appender(final Target implementationTarget) {
        if (implementationTarget.getInstrumentedType().isInterface()) {
            throw new IllegalStateException("Cannot implement meaningful equals method for " + implementationTarget.getInstrumentedType());
        }
        final List<FieldDescription.InDefinedShape> fields = new ArrayList<FieldDescription.InDefinedShape>(implementationTarget.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.not(ElementMatchers.isStatic().or((ElementMatcher<? super Object>)this.ignored))));
        Collections.sort(fields, this.comparator);
        return new Appender(implementationTarget.getInstrumentedType(), new StackManipulation.Compound(new StackManipulation[] { this.superClassCheck.resolve(implementationTarget.getInstrumentedType()), MethodVariableAccess.loadThis(), MethodVariableAccess.REFERENCE.loadFrom(1), ConditionalReturn.onIdentity().returningTrue(), this.typeCompatibilityCheck.resolve(implementationTarget.getInstrumentedType()) }), fields, this.nonNullable, this.identity);
    }
    
    static {
        EQUALS = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isEquals()).getOnly();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.superClassCheck.equals(((EqualsMethod)o).superClassCheck) && this.typeCompatibilityCheck.equals(((EqualsMethod)o).typeCompatibilityCheck) && this.ignored.equals(((EqualsMethod)o).ignored) && this.nonNullable.equals(((EqualsMethod)o).nonNullable) && this.identity.equals(((EqualsMethod)o).identity) && this.comparator.equals(((EqualsMethod)o).comparator));
    }
    
    @Override
    public int hashCode() {
        return (((((this.getClass().hashCode() * 31 + this.superClassCheck.hashCode()) * 31 + this.typeCompatibilityCheck.hashCode()) * 31 + this.ignored.hashCode()) * 31 + this.nonNullable.hashCode()) * 31 + this.identity.hashCode()) * 31 + this.comparator.hashCode();
    }
    
    protected enum SuperClassCheck
    {
        DISABLED {
            @Override
            protected StackManipulation resolve(final TypeDescription instrumentedType) {
                return StackManipulation.Trivial.INSTANCE;
            }
        }, 
        ENABLED {
            @Override
            protected StackManipulation resolve(final TypeDescription instrumentedType) {
                final TypeDefinition superClass = instrumentedType.getSuperClass();
                if (superClass == null) {
                    throw new IllegalStateException(instrumentedType + " does not declare a super class");
                }
                return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodVariableAccess.REFERENCE.loadFrom(1), MethodInvocation.invoke(EqualsMethod.EQUALS).special(superClass.asErasure()), ConditionalReturn.onZeroInteger() });
            }
        };
        
        protected abstract StackManipulation resolve(final TypeDescription p0);
    }
    
    protected enum TypeCompatibilityCheck
    {
        EXACT {
            public StackManipulation resolve(final TypeDescription instrumentedType) {
                return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.REFERENCE.loadFrom(1), ConditionalReturn.onNullValue(), MethodVariableAccess.REFERENCE.loadFrom(0), MethodInvocation.invoke(EqualsMethod$TypeCompatibilityCheck$1.GET_CLASS), MethodVariableAccess.REFERENCE.loadFrom(1), MethodInvocation.invoke(EqualsMethod$TypeCompatibilityCheck$1.GET_CLASS), ConditionalReturn.onNonIdentity() });
            }
        }, 
        SUBCLASS {
            @Override
            protected StackManipulation resolve(final TypeDescription instrumentedType) {
                return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.REFERENCE.loadFrom(1), InstanceCheck.of(instrumentedType), ConditionalReturn.onZeroInteger() });
            }
        };
        
        protected static final MethodDescription.InDefinedShape GET_CLASS;
        
        protected abstract StackManipulation resolve(final TypeDescription p0);
        
        static {
            GET_CLASS = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.named("getClass")).getOnly();
        }
    }
    
    protected enum ValueComparator implements StackManipulation
    {
        LONG {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitInsn(148);
                return new Size(-2, 0);
            }
        }, 
        FLOAT {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/lang/Float", "compare", "(FF)I", false);
                return new Size(-1, 0);
            }
        }, 
        DOUBLE {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/lang/Double", "compare", "(DD)I", false);
                return new Size(-2, 0);
            }
        }, 
        BOOLEAN_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "equals", "([Z[Z)Z", false);
                return new Size(-1, 0);
            }
        }, 
        BYTE_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "equals", "([B[B)Z", false);
                return new Size(-1, 0);
            }
        }, 
        SHORT_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "equals", "([S[S)Z", false);
                return new Size(-1, 0);
            }
        }, 
        CHARACTER_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "equals", "([C[C)Z", false);
                return new Size(-1, 0);
            }
        }, 
        INTEGER_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "equals", "([I[I)Z", false);
                return new Size(-1, 0);
            }
        }, 
        LONG_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "equals", "([J[J)Z", false);
                return new Size(-1, 0);
            }
        }, 
        FLOAT_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "equals", "([F[F)Z", false);
                return new Size(-1, 0);
            }
        }, 
        DOUBLE_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "equals", "([D[D)Z", false);
                return new Size(-1, 0);
            }
        }, 
        REFERENCE_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "equals", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", false);
                return new Size(-1, 0);
            }
        }, 
        NESTED_ARRAY {
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                methodVisitor.visitMethodInsn(184, "java/util/Arrays", "deepEquals", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", false);
                return new Size(-1, 0);
            }
        };
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
        public static StackManipulation of(final TypeDefinition typeDefinition) {
            if (typeDefinition.represents(Boolean.TYPE) || typeDefinition.represents(Byte.TYPE) || typeDefinition.represents(Short.TYPE) || typeDefinition.represents(Character.TYPE) || typeDefinition.represents(Integer.TYPE)) {
                return ConditionalReturn.onNonEqualInteger();
            }
            if (typeDefinition.represents(Long.TYPE)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.LONG, ConditionalReturn.onNonZeroInteger() });
            }
            if (typeDefinition.represents(Float.TYPE)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.FLOAT, ConditionalReturn.onNonZeroInteger() });
            }
            if (typeDefinition.represents(Double.TYPE)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.DOUBLE, ConditionalReturn.onNonZeroInteger() });
            }
            if (typeDefinition.represents(boolean[].class)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.BOOLEAN_ARRAY, ConditionalReturn.onZeroInteger() });
            }
            if (typeDefinition.represents(byte[].class)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.BYTE_ARRAY, ConditionalReturn.onZeroInteger() });
            }
            if (typeDefinition.represents(short[].class)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.SHORT_ARRAY, ConditionalReturn.onZeroInteger() });
            }
            if (typeDefinition.represents(char[].class)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.CHARACTER_ARRAY, ConditionalReturn.onZeroInteger() });
            }
            if (typeDefinition.represents(int[].class)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.INTEGER_ARRAY, ConditionalReturn.onZeroInteger() });
            }
            if (typeDefinition.represents(long[].class)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.LONG_ARRAY, ConditionalReturn.onZeroInteger() });
            }
            if (typeDefinition.represents(float[].class)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.FLOAT_ARRAY, ConditionalReturn.onZeroInteger() });
            }
            if (typeDefinition.represents(double[].class)) {
                return new StackManipulation.Compound(new StackManipulation[] { ValueComparator.DOUBLE_ARRAY, ConditionalReturn.onZeroInteger() });
            }
            if (typeDefinition.isArray()) {
                return new StackManipulation.Compound(new StackManipulation[] { typeDefinition.getComponentType().isArray() ? ValueComparator.NESTED_ARRAY : ValueComparator.REFERENCE_ARRAY, ConditionalReturn.onZeroInteger() });
            }
            return new StackManipulation.Compound(new StackManipulation[] { MethodInvocation.invoke(EqualsMethod.EQUALS).virtual(typeDefinition.asErasure()), ConditionalReturn.onZeroInteger() });
        }
        
        public boolean isValid() {
            return true;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class Appender implements ByteCodeAppender
    {
        private final TypeDescription instrumentedType;
        private final StackManipulation baseline;
        private final List<FieldDescription.InDefinedShape> fieldDescriptions;
        private final ElementMatcher<? super FieldDescription.InDefinedShape> nonNullable;
        private final ElementMatcher<? super FieldDescription.InDefinedShape> identity;
        
        protected Appender(final TypeDescription instrumentedType, final StackManipulation baseline, final List<FieldDescription.InDefinedShape> fieldDescriptions, final ElementMatcher<? super FieldDescription.InDefinedShape> nonNullable, final ElementMatcher<? super FieldDescription.InDefinedShape> identity) {
            this.instrumentedType = instrumentedType;
            this.baseline = baseline;
            this.fieldDescriptions = fieldDescriptions;
            this.nonNullable = nonNullable;
            this.identity = identity;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
            if (instrumentedMethod.isStatic()) {
                throw new IllegalStateException("Hash code method must not be static: " + instrumentedMethod);
            }
            if (instrumentedMethod.getParameters().size() != 1 || instrumentedMethod.getParameters().getOnly().getType().isPrimitive()) {
                throw new IllegalStateException();
            }
            if (!instrumentedMethod.getReturnType().represents(Boolean.TYPE)) {
                throw new IllegalStateException("Hash code method does not return primitive boolean: " + instrumentedMethod);
            }
            final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(3 + this.fieldDescriptions.size() * 8);
            stackManipulations.add(this.baseline);
            int padding = 0;
            for (final FieldDescription.InDefinedShape fieldDescription : this.fieldDescriptions) {
                stackManipulations.add(MethodVariableAccess.loadThis());
                stackManipulations.add(FieldAccess.forField(fieldDescription).read());
                stackManipulations.add(MethodVariableAccess.REFERENCE.loadFrom(1));
                stackManipulations.add(TypeCasting.to(this.instrumentedType));
                stackManipulations.add(FieldAccess.forField(fieldDescription).read());
                if (!fieldDescription.getType().isPrimitive() && this.identity.matches(fieldDescription)) {
                    stackManipulations.add(ConditionalReturn.onNonIdentity());
                }
                else {
                    final NullValueGuard nullValueGuard = (fieldDescription.getType().isPrimitive() || fieldDescription.getType().isArray() || this.nonNullable.matches(fieldDescription)) ? NullValueGuard.NoOp.INSTANCE : new NullValueGuard.UsingJump(instrumentedMethod);
                    stackManipulations.add(nullValueGuard.before());
                    stackManipulations.add(ValueComparator.of(fieldDescription.getType()));
                    stackManipulations.add(nullValueGuard.after());
                    padding = Math.max(padding, nullValueGuard.getRequiredVariablePadding());
                }
            }
            stackManipulations.add(IntegerConstant.forValue(true));
            stackManipulations.add(MethodReturn.INTEGER);
            return new Size(new StackManipulation.Compound(stackManipulations).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize() + padding);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Appender)o).instrumentedType) && this.baseline.equals(((Appender)o).baseline) && this.fieldDescriptions.equals(((Appender)o).fieldDescriptions) && this.nonNullable.equals(((Appender)o).nonNullable) && this.identity.equals(((Appender)o).identity));
        }
        
        @Override
        public int hashCode() {
            return ((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.baseline.hashCode()) * 31 + this.fieldDescriptions.hashCode()) * 31 + this.nonNullable.hashCode()) * 31 + this.identity.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ConditionalReturn extends StackManipulation.AbstractBase
    {
        private final int jumpCondition;
        private final int value;
        
        protected ConditionalReturn(final int jumpCondition) {
            this(jumpCondition, 3);
        }
        
        private ConditionalReturn(final int jumpCondition, final int value) {
            this.jumpCondition = jumpCondition;
            this.value = value;
        }
        
        protected static ConditionalReturn onZeroInteger() {
            return new ConditionalReturn(154);
        }
        
        protected static ConditionalReturn onNonZeroInteger() {
            return new ConditionalReturn(153);
        }
        
        protected static ConditionalReturn onNullValue() {
            return new ConditionalReturn(199);
        }
        
        protected static ConditionalReturn onNonIdentity() {
            return new ConditionalReturn(165);
        }
        
        protected static ConditionalReturn onIdentity() {
            return new ConditionalReturn(166);
        }
        
        protected static ConditionalReturn onNonEqualInteger() {
            return new ConditionalReturn(159);
        }
        
        protected StackManipulation returningTrue() {
            return new ConditionalReturn(this.jumpCondition, 4);
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
            final Label label = new Label();
            methodVisitor.visitJumpInsn(this.jumpCondition, label);
            methodVisitor.visitInsn(this.value);
            methodVisitor.visitInsn(172);
            methodVisitor.visitLabel(label);
            implementationContext.getFrameGeneration().same(methodVisitor, Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
            return new StackManipulation.Size(-1, 1);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.jumpCondition == ((ConditionalReturn)o).jumpCondition && this.value == ((ConditionalReturn)o).value);
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.jumpCondition) * 31 + this.value;
        }
    }
    
    protected enum NaturalOrderComparator implements Comparator<FieldDescription.InDefinedShape>
    {
        INSTANCE;
        
        public int compare(final FieldDescription.InDefinedShape left, final FieldDescription.InDefinedShape right) {
            return 0;
        }
    }
    
    protected enum TypePropertyComparator implements Comparator<FieldDescription.InDefinedShape>
    {
        FOR_PRIMITIVE_TYPES {
            @Override
            protected boolean resolve(final TypeDefinition typeDefinition) {
                return typeDefinition.isPrimitive();
            }
        }, 
        FOR_ENUMERATION_TYPES {
            @Override
            protected boolean resolve(final TypeDefinition typeDefinition) {
                return typeDefinition.isEnum();
            }
        }, 
        FOR_STRING_TYPES {
            @Override
            protected boolean resolve(final TypeDefinition typeDefinition) {
                return typeDefinition.represents(String.class);
            }
        }, 
        FOR_PRIMITIVE_WRAPPER_TYPES {
            @Override
            protected boolean resolve(final TypeDefinition typeDefinition) {
                return typeDefinition.asErasure().isPrimitiveWrapper();
            }
        };
        
        public int compare(final FieldDescription.InDefinedShape left, final FieldDescription.InDefinedShape right) {
            if (this.resolve(left.getType()) && !this.resolve(right.getType())) {
                return -1;
            }
            if (!this.resolve(left.getType()) && this.resolve(right.getType())) {
                return 1;
            }
            return 0;
        }
        
        protected abstract boolean resolve(final TypeDefinition p0);
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    @SuppressFBWarnings(value = { "SE_COMPARATOR_SHOULD_BE_SERIALIZABLE" }, justification = "Not used within a serializable instance")
    protected static class CompoundComparator implements Comparator<FieldDescription.InDefinedShape>
    {
        private final List<Comparator<? super FieldDescription.InDefinedShape>> comparators;
        
        protected CompoundComparator(final Comparator<? super FieldDescription.InDefinedShape>... comparator) {
            this(Arrays.asList(comparator));
        }
        
        protected CompoundComparator(final List<? extends Comparator<? super FieldDescription.InDefinedShape>> comparators) {
            this.comparators = new ArrayList<Comparator<? super FieldDescription.InDefinedShape>>();
            for (final Comparator<? super FieldDescription.InDefinedShape> comparator : comparators) {
                if (comparator instanceof CompoundComparator) {
                    this.comparators.addAll(((CompoundComparator)comparator).comparators);
                }
                else {
                    if (comparator instanceof NaturalOrderComparator) {
                        continue;
                    }
                    this.comparators.add(comparator);
                }
            }
        }
        
        public int compare(final FieldDescription.InDefinedShape left, final FieldDescription.InDefinedShape right) {
            for (final Comparator<? super FieldDescription.InDefinedShape> comparator : this.comparators) {
                final int comparison = comparator.compare(left, right);
                if (comparison != 0) {
                    return comparison;
                }
            }
            return 0;
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.comparators.hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.comparators.equals(((CompoundComparator)o).comparators));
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
            private final Label firstValueNull;
            private final Label secondValueNull;
            private final Label endOfBlock;
            
            protected UsingJump(final MethodDescription instrumentedMethod) {
                this.instrumentedMethod = instrumentedMethod;
                this.firstValueNull = new Label();
                this.secondValueNull = new Label();
                this.endOfBlock = new Label();
            }
            
            public StackManipulation before() {
                return new BeforeInstruction();
            }
            
            public StackManipulation after() {
                return new AfterInstruction();
            }
            
            public int getRequiredVariablePadding() {
                return 2;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedMethod.equals(((UsingJump)o).instrumentedMethod) && this.firstValueNull.equals(((UsingJump)o).firstValueNull) && this.secondValueNull.equals(((UsingJump)o).secondValueNull) && this.endOfBlock.equals(((UsingJump)o).endOfBlock));
            }
            
            @Override
            public int hashCode() {
                return (((this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.firstValueNull.hashCode()) * 31 + this.secondValueNull.hashCode()) * 31 + this.endOfBlock.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
            protected class BeforeInstruction extends StackManipulation.AbstractBase
            {
                final /* synthetic */ UsingJump this$0;
                
                public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Context implementationContext) {
                    methodVisitor.visitVarInsn(58, UsingJump.this.instrumentedMethod.getStackSize());
                    methodVisitor.visitVarInsn(58, UsingJump.this.instrumentedMethod.getStackSize() + 1);
                    methodVisitor.visitVarInsn(25, UsingJump.this.instrumentedMethod.getStackSize() + 1);
                    methodVisitor.visitVarInsn(25, UsingJump.this.instrumentedMethod.getStackSize());
                    methodVisitor.visitJumpInsn(198, UsingJump.this.secondValueNull);
                    methodVisitor.visitJumpInsn(198, UsingJump.this.firstValueNull);
                    methodVisitor.visitVarInsn(25, UsingJump.this.instrumentedMethod.getStackSize() + 1);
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
                    methodVisitor.visitJumpInsn(167, UsingJump.this.endOfBlock);
                    methodVisitor.visitLabel(UsingJump.this.secondValueNull);
                    implementationContext.getFrameGeneration().same1(methodVisitor, TypeDescription.ForLoadedType.of(Object.class), Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
                    methodVisitor.visitJumpInsn(198, UsingJump.this.endOfBlock);
                    methodVisitor.visitLabel(UsingJump.this.firstValueNull);
                    implementationContext.getFrameGeneration().same(methodVisitor, Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitInsn(172);
                    methodVisitor.visitLabel(UsingJump.this.endOfBlock);
                    implementationContext.getFrameGeneration().same(methodVisitor, Arrays.asList(implementationContext.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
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
}
