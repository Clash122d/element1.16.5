// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import java.util.Iterator;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.ConstantValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public abstract class FieldAccessor implements Implementation
{
    protected final FieldLocation fieldLocation;
    protected final Assigner assigner;
    protected final Assigner.Typing typing;
    
    protected FieldAccessor(final FieldLocation fieldLocation, final Assigner assigner, final Assigner.Typing typing) {
        this.fieldLocation = fieldLocation;
        this.assigner = assigner;
        this.typing = typing;
    }
    
    public static OwnerTypeLocatable ofField(final String name) {
        return of(new FieldNameExtractor.ForFixedValue(name));
    }
    
    public static OwnerTypeLocatable ofBeanProperty() {
        return of(FieldNameExtractor.ForBeanProperty.INSTANCE, FieldNameExtractor.ForBeanProperty.CAPITALIZED);
    }
    
    public static OwnerTypeLocatable of(final FieldNameExtractor fieldNameExtractor) {
        return of(Collections.singletonList(fieldNameExtractor));
    }
    
    public static OwnerTypeLocatable of(final FieldNameExtractor... fieldNameExtractor) {
        return of(Arrays.asList(fieldNameExtractor));
    }
    
    public static OwnerTypeLocatable of(final List<? extends FieldNameExtractor> fieldNameExtractors) {
        return new ForImplicitProperty(new FieldLocation.Relative(fieldNameExtractors));
    }
    
    public static AssignerConfigurable of(final Field field) {
        return of(new FieldDescription.ForLoadedField(field));
    }
    
    public static AssignerConfigurable of(final FieldDescription fieldDescription) {
        return new ForImplicitProperty(new FieldLocation.Absolute(fieldDescription));
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((FieldAccessor)o).typing) && this.fieldLocation.equals(((FieldAccessor)o).fieldLocation) && this.assigner.equals(((FieldAccessor)o).assigner));
    }
    
    @Override
    public int hashCode() {
        return ((this.getClass().hashCode() * 31 + this.fieldLocation.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
    }
    
    protected static class ForImplicitProperty extends FieldAccessor implements OwnerTypeLocatable
    {
        protected ForImplicitProperty(final FieldLocation fieldLocation) {
            this(fieldLocation, Assigner.DEFAULT, Assigner.Typing.STATIC);
        }
        
        private ForImplicitProperty(final FieldLocation fieldLocation, final Assigner assigner, final Assigner.Typing typing) {
            super(fieldLocation, assigner, typing);
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(this.fieldLocation.prepare(implementationTarget.getInstrumentedType()));
        }
        
        public Composable setsArgumentAt(final int index) {
            if (index < 0) {
                throw new IllegalArgumentException("A parameter index cannot be negative: " + index);
            }
            return new ForSetter.OfParameterValue(this.fieldLocation, this.assigner, this.typing, ForSetter.TerminationHandler.RETURNING, index);
        }
        
        public Composable setsDefaultValue() {
            return new ForSetter.OfDefaultValue(this.fieldLocation, this.assigner, this.typing, ForSetter.TerminationHandler.RETURNING);
        }
        
        public Composable setsValue(@MaybeNull final Object value) {
            if (value == null) {
                return this.setsDefaultValue();
            }
            final ConstantValue constant = ConstantValue.Simple.wrapOrNull(value);
            return (constant == null) ? this.setsReference(value) : this.setsValue(constant.toStackManipulation(), constant.getTypeDescription().asGenericType());
        }
        
        public Composable setsValue(final TypeDescription typeDescription) {
            return this.setsValue(ClassConstant.of(typeDescription), Class.class);
        }
        
        public Composable setsValue(final ConstantValue constant) {
            return this.setsValue(constant.toStackManipulation(), constant.getTypeDescription().asGenericType());
        }
        
        public Composable setsValue(final JavaConstant constant) {
            return this.setsValue((ConstantValue)constant);
        }
        
        public Composable setsValue(final StackManipulation stackManipulation, final Type type) {
            return this.setsValue(stackManipulation, TypeDefinition.Sort.describe(type));
        }
        
        public Composable setsValue(final StackManipulation stackManipulation, final TypeDescription.Generic typeDescription) {
            return new ForSetter.OfConstantValue(this.fieldLocation, this.assigner, this.typing, ForSetter.TerminationHandler.RETURNING, typeDescription, stackManipulation);
        }
        
        public Composable setsReference(final Object value) {
            return this.setsReference(value, "fixedFieldValue$" + RandomString.hashOf(value));
        }
        
        public Composable setsReference(final Object value, final String name) {
            return new ForSetter.OfReferenceValue(this.fieldLocation, this.assigner, this.typing, ForSetter.TerminationHandler.RETURNING, value, name);
        }
        
        public Composable setsFieldValueOf(final Field field) {
            return this.setsFieldValueOf(new FieldDescription.ForLoadedField(field));
        }
        
        public Composable setsFieldValueOf(final FieldDescription fieldDescription) {
            return new ForSetter.OfFieldValue(this.fieldLocation, this.assigner, this.typing, ForSetter.TerminationHandler.RETURNING, new FieldLocation.Absolute(fieldDescription));
        }
        
        public Composable setsFieldValueOf(final String fieldName) {
            return this.setsFieldValueOf(new FieldNameExtractor.ForFixedValue(fieldName));
        }
        
        public Composable setsFieldValueOf(final FieldNameExtractor fieldNameExtractor) {
            return new ForSetter.OfFieldValue(this.fieldLocation, this.assigner, this.typing, ForSetter.TerminationHandler.RETURNING, new FieldLocation.Relative(Collections.singletonList(fieldNameExtractor)));
        }
        
        public PropertyConfigurable withAssigner(final Assigner assigner, final Assigner.Typing typing) {
            return new ForImplicitProperty(this.fieldLocation, assigner, typing);
        }
        
        public AssignerConfigurable in(final Class<?> type) {
            return this.in(TypeDescription.ForLoadedType.of(type));
        }
        
        public AssignerConfigurable in(final TypeDescription typeDescription) {
            return this.in(new FieldLocator.ForExactType.Factory(typeDescription));
        }
        
        public AssignerConfigurable in(final FieldLocator.Factory fieldLocatorFactory) {
            return new ForImplicitProperty(this.fieldLocation.with(fieldLocatorFactory), this.assigner, this.typing);
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class Appender implements ByteCodeAppender
        {
            private final FieldLocation.Prepared fieldLocation;
            final /* synthetic */ ForImplicitProperty this$0;
            
            protected Appender(final FieldLocation.Prepared fieldLocation) {
                this.fieldLocation = fieldLocation;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                if (!instrumentedMethod.isMethod()) {
                    throw new IllegalArgumentException(instrumentedMethod + " does not describe a field getter or setter");
                }
                final FieldDescription fieldDescription = this.fieldLocation.resolve(instrumentedMethod);
                if (!fieldDescription.isStatic() && instrumentedMethod.isStatic()) {
                    throw new IllegalStateException("Cannot set instance field " + fieldDescription + " from " + instrumentedMethod);
                }
                final StackManipulation initialization = fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis();
                StackManipulation implementation;
                if (!instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                    implementation = new StackManipulation.Compound(new StackManipulation[] { initialization, FieldAccess.forField(fieldDescription).read(), ForImplicitProperty.this.assigner.assign(fieldDescription.getType(), instrumentedMethod.getReturnType(), ForImplicitProperty.this.typing), MethodReturn.of(instrumentedMethod.getReturnType()) });
                }
                else {
                    if (!instrumentedMethod.getReturnType().represents(Void.TYPE) || instrumentedMethod.getParameters().size() != 1) {
                        throw new IllegalArgumentException("Method " + instrumentedMethod + " is no bean accessor");
                    }
                    if (fieldDescription.isFinal() && instrumentedMethod.isMethod()) {
                        throw new IllegalStateException("Cannot set final field " + fieldDescription + " from " + instrumentedMethod);
                    }
                    implementation = new StackManipulation.Compound(new StackManipulation[] { initialization, MethodVariableAccess.load(instrumentedMethod.getParameters().get(0)), ForImplicitProperty.this.assigner.assign(instrumentedMethod.getParameters().get(0).getType(), fieldDescription.getType(), ForImplicitProperty.this.typing), FieldAccess.forField(fieldDescription).write(), MethodReturn.VOID });
                }
                if (!implementation.isValid()) {
                    throw new IllegalStateException("Cannot set or get value of " + instrumentedMethod + " using " + fieldDescription);
                }
                return new Size(implementation.apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldLocation.equals(((Appender)o).fieldLocation) && ForImplicitProperty.this.equals(((Appender)o).this$0));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.fieldLocation.hashCode()) * 31 + ForImplicitProperty.this.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected abstract static class ForSetter<T> extends FieldAccessor implements Composable
    {
        private final TerminationHandler terminationHandler;
        
        protected ForSetter(final FieldLocation fieldLocation, final Assigner assigner, final Assigner.Typing typing, final TerminationHandler terminationHandler) {
            super(fieldLocation, assigner, typing);
            this.terminationHandler = terminationHandler;
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(implementationTarget.getInstrumentedType(), this.initialize(implementationTarget.getInstrumentedType()), this.fieldLocation.prepare(implementationTarget.getInstrumentedType()));
        }
        
        @MaybeNull
        protected abstract T initialize(final TypeDescription p0);
        
        protected abstract StackManipulation resolve(@MaybeNull final T p0, final FieldDescription p1, final TypeDescription p2, final MethodDescription p3);
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.terminationHandler.equals(((ForSetter)o).terminationHandler)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.terminationHandler.hashCode();
        }
        
        protected enum TerminationHandler
        {
            RETURNING {
                @Override
                protected StackManipulation resolve(final MethodDescription instrumentedMethod) {
                    if (!instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                        throw new IllegalStateException("Cannot implement setter with return value for " + instrumentedMethod);
                    }
                    return MethodReturn.VOID;
                }
            }, 
            NON_OPERATIONAL {
                @Override
                protected StackManipulation resolve(final MethodDescription instrumentedMethod) {
                    return StackManipulation.Trivial.INSTANCE;
                }
            };
            
            protected abstract StackManipulation resolve(final MethodDescription p0);
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class OfParameterValue extends ForSetter<Void>
        {
            private final int index;
            
            protected OfParameterValue(final FieldLocation fieldLocation, final Assigner assigner, final Assigner.Typing typing, final TerminationHandler terminationHandler, final int index) {
                super(fieldLocation, assigner, typing, terminationHandler);
                this.index = index;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            @AlwaysNull
            @Override
            protected Void initialize(final TypeDescription instrumentedType) {
                return null;
            }
            
            @Override
            protected StackManipulation resolve(@MaybeNull final Void unused, final FieldDescription fieldDescription, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                if (instrumentedMethod.getParameters().size() <= this.index) {
                    throw new IllegalStateException(instrumentedMethod + " does not define a parameter with index " + this.index);
                }
                return new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.load(instrumentedMethod.getParameters().get(this.index)), this.assigner.assign(instrumentedMethod.getParameters().get(this.index).getType(), fieldDescription.getType(), this.typing) });
            }
            
            public Implementation andThen(final Implementation implementation) {
                return new Compound(new Implementation[] { new OfParameterValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL, this.index), implementation });
            }
            
            public Composable andThen(final Composable implementation) {
                return new Compound.Composable(new OfParameterValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL, this.index), implementation);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.index == ((OfParameterValue)o).index));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.index;
            }
        }
        
        protected static class OfDefaultValue extends ForSetter<Void>
        {
            protected OfDefaultValue(final FieldLocation fieldLocation, final Assigner assigner, final Assigner.Typing typing, final TerminationHandler terminationHandler) {
                super(fieldLocation, assigner, typing, terminationHandler);
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            @AlwaysNull
            @Override
            protected Void initialize(final TypeDescription instrumentedType) {
                return null;
            }
            
            @Override
            protected StackManipulation resolve(@MaybeNull final Void initialized, final FieldDescription fieldDescription, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                return DefaultValue.of(fieldDescription.getType());
            }
            
            public Implementation andThen(final Implementation implementation) {
                return new Compound(new Implementation[] { new OfDefaultValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL), implementation });
            }
            
            public Composable andThen(final Composable implementation) {
                return new Compound.Composable(new OfDefaultValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL), implementation);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class OfConstantValue extends ForSetter<Void>
        {
            private final TypeDescription.Generic typeDescription;
            private final StackManipulation stackManipulation;
            
            protected OfConstantValue(final FieldLocation fieldLocation, final Assigner assigner, final Assigner.Typing typing, final TerminationHandler terminationHandler, final TypeDescription.Generic typeDescription, final StackManipulation stackManipulation) {
                super(fieldLocation, assigner, typing, terminationHandler);
                this.typeDescription = typeDescription;
                this.stackManipulation = stackManipulation;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            @AlwaysNull
            @Override
            protected Void initialize(final TypeDescription instrumentedType) {
                return null;
            }
            
            @Override
            protected StackManipulation resolve(@MaybeNull final Void unused, final FieldDescription fieldDescription, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                return new StackManipulation.Compound(new StackManipulation[] { this.stackManipulation, this.assigner.assign(this.typeDescription, fieldDescription.getType(), this.typing) });
            }
            
            public Implementation andThen(final Implementation implementation) {
                return new Compound(new Implementation[] { new OfConstantValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL, this.typeDescription, this.stackManipulation), implementation });
            }
            
            public Composable andThen(final Composable implementation) {
                return new Compound.Composable(new OfConstantValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL, this.typeDescription, this.stackManipulation), implementation);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((OfConstantValue)o).typeDescription) && this.stackManipulation.equals(((OfConstantValue)o).stackManipulation)));
            }
            
            @Override
            public int hashCode() {
                return (super.hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.stackManipulation.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class OfReferenceValue extends ForSetter<FieldDescription.InDefinedShape>
        {
            protected static final String PREFIX = "fixedFieldValue";
            private final Object value;
            private final String name;
            
            protected OfReferenceValue(final FieldLocation fieldLocation, final Assigner assigner, final Assigner.Typing typing, final TerminationHandler terminationHandler, final Object value, final String name) {
                super(fieldLocation, assigner, typing, terminationHandler);
                this.value = value;
                this.name = name;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType.withAuxiliaryField(new FieldDescription.Token(this.name, 4105, TypeDescription.ForLoadedType.of(this.value.getClass()).asGenericType()), this.value);
            }
            
            @Override
            protected FieldDescription.InDefinedShape initialize(final TypeDescription instrumentedType) {
                return (FieldDescription.InDefinedShape)instrumentedType.getDeclaredFields().filter(ElementMatchers.named(this.name)).getOnly();
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Expects its own initialized value as argument")
            @Override
            protected StackManipulation resolve(@MaybeNull final FieldDescription.InDefinedShape target, final FieldDescription fieldDescription, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                if (fieldDescription.isFinal() && instrumentedMethod.isMethod()) {
                    throw new IllegalArgumentException("Cannot set final field " + fieldDescription + " from " + instrumentedMethod);
                }
                return new StackManipulation.Compound(new StackManipulation[] { FieldAccess.forField(target).read(), this.assigner.assign(TypeDescription.ForLoadedType.of(this.value.getClass()).asGenericType(), fieldDescription.getType(), this.typing) });
            }
            
            public Implementation andThen(final Implementation implementation) {
                return new Compound(new Implementation[] { new OfReferenceValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL, this.value, this.name), implementation });
            }
            
            public Composable andThen(final Composable implementation) {
                return new Compound.Composable(new OfReferenceValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL, this.value, this.name), implementation);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((OfReferenceValue)o).name) && this.value.equals(((OfReferenceValue)o).value)));
            }
            
            @Override
            public int hashCode() {
                return (super.hashCode() * 31 + this.value.hashCode()) * 31 + this.name.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class OfFieldValue extends ForSetter<FieldLocation.Prepared>
        {
            private final FieldLocation target;
            
            protected OfFieldValue(final FieldLocation fieldLocation, final Assigner assigner, final Assigner.Typing typing, final TerminationHandler terminationHandler, final FieldLocation target) {
                super(fieldLocation, assigner, typing, terminationHandler);
                this.target = target;
            }
            
            public InstrumentedType prepare(final InstrumentedType instrumentedType) {
                return instrumentedType;
            }
            
            @Override
            protected FieldLocation.Prepared initialize(final TypeDescription instrumentedType) {
                return this.target.prepare(instrumentedType);
            }
            
            @SuppressFBWarnings(value = { "NP_PARAMETER_MUST_BE_NONNULL_BUT_MARKED_AS_NULLABLE" }, justification = "Expects its own initialized value as argument")
            @Override
            protected StackManipulation resolve(@MaybeNull final FieldLocation.Prepared target, final FieldDescription fieldDescription, final TypeDescription instrumentedType, final MethodDescription instrumentedMethod) {
                final FieldDescription resolved = target.resolve(instrumentedMethod);
                if (!resolved.isStatic() && instrumentedMethod.isStatic()) {
                    throw new IllegalStateException("Cannot set instance field " + fieldDescription + " from " + instrumentedMethod);
                }
                return new StackManipulation.Compound(new StackManipulation[] { resolved.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), FieldAccess.forField(resolved).read(), this.assigner.assign(resolved.getType(), fieldDescription.getType(), this.typing) });
            }
            
            public Implementation andThen(final Implementation implementation) {
                return new Compound(new Implementation[] { new OfFieldValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL, this.target), implementation });
            }
            
            public Composable andThen(final Composable implementation) {
                return new Compound.Composable(new OfFieldValue(this.fieldLocation, this.assigner, this.typing, TerminationHandler.NON_OPERATIONAL, this.target), implementation);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((OfFieldValue)o).target)));
            }
            
            @Override
            public int hashCode() {
                return super.hashCode() * 31 + this.target.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class Appender implements ByteCodeAppender
        {
            private final TypeDescription instrumentedType;
            @MaybeNull
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            private final T initialized;
            private final FieldLocation.Prepared fieldLocation;
            final /* synthetic */ ForSetter this$0;
            
            protected Appender(@MaybeNull final TypeDescription instrumentedType, final T initialized, final FieldLocation.Prepared fieldLocation) {
                this.instrumentedType = instrumentedType;
                this.initialized = initialized;
                this.fieldLocation = fieldLocation;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                final FieldDescription fieldDescription = this.fieldLocation.resolve(instrumentedMethod);
                if (!fieldDescription.isStatic() && instrumentedMethod.isStatic()) {
                    throw new IllegalStateException("Cannot set instance field " + fieldDescription + " from " + instrumentedMethod);
                }
                if (fieldDescription.isFinal() && instrumentedMethod.isMethod()) {
                    throw new IllegalStateException("Cannot set final field " + fieldDescription + " from " + instrumentedMethod);
                }
                final StackManipulation stackManipulation = ForSetter.this.resolve(this.initialized, fieldDescription, this.instrumentedType, instrumentedMethod);
                if (!stackManipulation.isValid()) {
                    throw new IllegalStateException("Set value cannot be assigned to " + fieldDescription);
                }
                return new Size(new StackManipulation.Compound(new StackManipulation[] { instrumentedMethod.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), stackManipulation, FieldAccess.forField(fieldDescription).write(), ForSetter.this.terminationHandler.resolve(instrumentedMethod) }).apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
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
                if (!this.instrumentedType.equals(((Appender)o).instrumentedType)) {
                    return false;
                }
                final T initialized = this.initialized;
                final T initialized2 = ((Appender)o).initialized;
                final T t2;
                final T t = t2 = initialized;
                if (initialized2 != null) {
                    if (t2 != null) {
                        if (!t.equals(initialized2)) {
                            return false;
                        }
                        return this.fieldLocation.equals(((Appender)o).fieldLocation) && ForSetter.this.equals(((Appender)o).this$0);
                    }
                }
                else if (t2 == null) {
                    return this.fieldLocation.equals(((Appender)o).fieldLocation) && ForSetter.this.equals(((Appender)o).this$0);
                }
                return false;
            }
            
            @Override
            public int hashCode() {
                final int n = (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31;
                final T initialized = this.initialized;
                if (initialized != null) {
                    final int n2 = n + initialized.hashCode();
                }
                return (n * 31 + this.fieldLocation.hashCode()) * 31 + ForSetter.this.hashCode();
            }
        }
    }
    
    protected interface FieldLocation
    {
        FieldLocation with(final FieldLocator.Factory p0);
        
        Prepared prepare(final TypeDescription p0);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Absolute implements FieldLocation, Prepared
        {
            private final FieldDescription fieldDescription;
            
            protected Absolute(final FieldDescription fieldDescription) {
                this.fieldDescription = fieldDescription;
            }
            
            public FieldLocation with(final FieldLocator.Factory fieldLocatorFactory) {
                throw new IllegalStateException("Cannot specify a field locator factory for an absolute field location");
            }
            
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
            public Prepared prepare(final TypeDescription instrumentedType) {
                if (!this.fieldDescription.isStatic() && !instrumentedType.isAssignableTo(this.fieldDescription.getDeclaringType().asErasure())) {
                    throw new IllegalStateException(this.fieldDescription + " is not declared by " + instrumentedType);
                }
                if (!this.fieldDescription.isAccessibleTo(instrumentedType)) {
                    throw new IllegalStateException("Cannot access " + this.fieldDescription + " from " + instrumentedType);
                }
                return this;
            }
            
            public FieldDescription resolve(final MethodDescription instrumentedMethod) {
                return this.fieldDescription;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((Absolute)o).fieldDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Relative implements FieldLocation
        {
            private final List<? extends FieldNameExtractor> fieldNameExtractors;
            private final FieldLocator.Factory fieldLocatorFactory;
            
            protected Relative(final List<? extends FieldNameExtractor> fieldNameExtractors) {
                this(fieldNameExtractors, FieldLocator.ForClassHierarchy.Factory.INSTANCE);
            }
            
            private Relative(final List<? extends FieldNameExtractor> fieldNameExtractors, final FieldLocator.Factory fieldLocatorFactory) {
                this.fieldNameExtractors = fieldNameExtractors;
                this.fieldLocatorFactory = fieldLocatorFactory;
            }
            
            public FieldLocation with(final FieldLocator.Factory fieldLocatorFactory) {
                return new Relative(this.fieldNameExtractors, fieldLocatorFactory);
            }
            
            public FieldLocation.Prepared prepare(final TypeDescription instrumentedType) {
                return new Prepared(this.fieldNameExtractors, this.fieldLocatorFactory.make(instrumentedType));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldNameExtractors.equals(((Relative)o).fieldNameExtractors) && this.fieldLocatorFactory.equals(((Relative)o).fieldLocatorFactory));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.fieldNameExtractors.hashCode()) * 31 + this.fieldLocatorFactory.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class Prepared implements FieldLocation.Prepared
            {
                private final List<? extends FieldNameExtractor> fieldNameExtractors;
                private final FieldLocator fieldLocator;
                
                protected Prepared(final List<? extends FieldNameExtractor> fieldNameExtractors, final FieldLocator fieldLocator) {
                    this.fieldNameExtractors = fieldNameExtractors;
                    this.fieldLocator = fieldLocator;
                }
                
                public FieldDescription resolve(final MethodDescription instrumentedMethod) {
                    FieldLocator.Resolution resolution = FieldLocator.Resolution.Illegal.INSTANCE;
                    for (Iterator<? extends FieldNameExtractor> iterator = this.fieldNameExtractors.iterator(); iterator.hasNext() && !resolution.isResolved(); resolution = this.fieldLocator.locate(((FieldNameExtractor)iterator.next()).resolve(instrumentedMethod))) {}
                    if (!resolution.isResolved()) {
                        throw new IllegalStateException("Cannot resolve field for " + instrumentedMethod + " using " + this.fieldLocator);
                    }
                    return resolution.getField();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fieldNameExtractors.equals(((Prepared)o).fieldNameExtractors) && this.fieldLocator.equals(((Prepared)o).fieldLocator));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.fieldNameExtractors.hashCode()) * 31 + this.fieldLocator.hashCode();
                }
            }
        }
        
        public interface Prepared
        {
            FieldDescription resolve(final MethodDescription p0);
        }
    }
    
    public interface FieldNameExtractor
    {
        String resolve(final MethodDescription p0);
        
        public enum ForBeanProperty implements FieldNameExtractor
        {
            INSTANCE {
                @Override
                protected char resolve(final char character) {
                    return Character.toLowerCase(character);
                }
            }, 
            CAPITALIZED {
                @Override
                protected char resolve(final char character) {
                    return Character.toUpperCase(character);
                }
            };
            
            public String resolve(final MethodDescription methodDescription) {
                String name = methodDescription.getInternalName();
                int crop;
                if (name.startsWith("get") || name.startsWith("set")) {
                    crop = 3;
                }
                else {
                    if (!name.startsWith("is")) {
                        throw new IllegalArgumentException(methodDescription + " does not follow Java bean naming conventions");
                    }
                    crop = 2;
                }
                name = name.substring(crop);
                if (name.length() == 0) {
                    throw new IllegalArgumentException(methodDescription + " does not specify a bean name");
                }
                return this.resolve(name.charAt(0)) + name.substring(1);
            }
            
            protected abstract char resolve(final char p0);
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForFixedValue implements FieldNameExtractor
        {
            private final String name;
            
            protected ForFixedValue(final String name) {
                this.name = name;
            }
            
            public String resolve(final MethodDescription methodDescription) {
                return this.name;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForFixedValue)o).name));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.name.hashCode();
            }
        }
    }
    
    public interface OwnerTypeLocatable extends AssignerConfigurable
    {
        AssignerConfigurable in(final Class<?> p0);
        
        AssignerConfigurable in(final TypeDescription p0);
        
        AssignerConfigurable in(final FieldLocator.Factory p0);
    }
    
    public interface AssignerConfigurable extends PropertyConfigurable
    {
        PropertyConfigurable withAssigner(final Assigner p0, final Assigner.Typing p1);
    }
    
    public interface PropertyConfigurable extends Implementation
    {
        Composable setsArgumentAt(final int p0);
        
        Composable setsDefaultValue();
        
        Composable setsValue(final Object p0);
        
        Composable setsValue(final TypeDescription p0);
        
        Composable setsValue(final ConstantValue p0);
        
        Composable setsValue(final JavaConstant p0);
        
        Composable setsValue(final StackManipulation p0, final Type p1);
        
        Composable setsValue(final StackManipulation p0, final TypeDescription.Generic p1);
        
        Composable setsReference(final Object p0);
        
        Composable setsReference(final Object p0, final String p1);
        
        Composable setsFieldValueOf(final Field p0);
        
        Composable setsFieldValueOf(final FieldDescription p0);
        
        Composable setsFieldValueOf(final String p0);
        
        Composable setsFieldValueOf(final FieldNameExtractor p0);
    }
}
