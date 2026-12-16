// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Removal;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public abstract class InvocationHandlerAdapter implements Implementation.Composable
{
    private static final TypeDescription.Generic INVOCATION_HANDLER_TYPE;
    private static final boolean UNCACHED = false;
    private static final boolean CACHED = true;
    private static final boolean UNPRIVILEGED = false;
    private static final boolean PRIVILEGED = true;
    private static final boolean RETURNING = true;
    private static final boolean DROPPING = false;
    protected final String fieldName;
    protected final boolean cached;
    protected final boolean privileged;
    protected final boolean returning;
    protected final Assigner assigner;
    
    protected InvocationHandlerAdapter(final String fieldName, final boolean cached, final boolean privileged, final boolean returning, final Assigner assigner) {
        this.fieldName = fieldName;
        this.cached = cached;
        this.privileged = privileged;
        this.returning = returning;
        this.assigner = assigner;
    }
    
    public static InvocationHandlerAdapter of(final InvocationHandler invocationHandler) {
        return of(invocationHandler, "invocationHandler$" + RandomString.hashOf(invocationHandler));
    }
    
    public static InvocationHandlerAdapter of(final InvocationHandler invocationHandler, final String fieldName) {
        return new ForInstance(fieldName, true, false, true, Assigner.DEFAULT, invocationHandler);
    }
    
    public static InvocationHandlerAdapter toField(final String name) {
        return toField(name, FieldLocator.ForClassHierarchy.Factory.INSTANCE);
    }
    
    public static InvocationHandlerAdapter toField(final String name, final FieldLocator.Factory fieldLocatorFactory) {
        return new ForField(name, true, false, true, Assigner.DEFAULT, fieldLocatorFactory);
    }
    
    private List<StackManipulation> argumentValuesOf(final MethodDescription instrumentedMethod) {
        final TypeList.Generic parameterTypes = instrumentedMethod.getParameters().asTypeList();
        final List<StackManipulation> instruction = new ArrayList<StackManipulation>(parameterTypes.size());
        int currentIndex = 1;
        for (final TypeDescription.Generic parameterType : parameterTypes) {
            instruction.add(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.of(parameterType).loadFrom(currentIndex), this.assigner.assign(parameterType, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Assigner.Typing.STATIC) }));
            currentIndex += parameterType.getStackSize().getSize();
        }
        return instruction;
    }
    
    public abstract WithoutPrivilegeConfiguration withoutMethodCache();
    
    public abstract Implementation withAssigner(final Assigner p0);
    
    public abstract AssignerConfigurable withPrivilegedLookup();
    
    protected ByteCodeAppender.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod, final StackManipulation preparingManipulation, final FieldDescription fieldDescription) {
        if (instrumentedMethod.isStatic() || instrumentedMethod.isConstructor()) {
            throw new IllegalStateException("It is not possible to apply an invocation handler onto the static method or constructor " + instrumentedMethod);
        }
        final MethodConstant.CanCache methodConstant = this.privileged ? MethodConstant.ofPrivileged(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)instrumentedMethod).asDefined()) : MethodConstant.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)instrumentedMethod).asDefined());
        final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { preparingManipulation, FieldAccess.forField(fieldDescription).read(), MethodVariableAccess.loadThis(), this.cached ? methodConstant.cached() : methodConstant, instrumentedMethod.getParameters().isEmpty() ? NullConstant.INSTANCE : ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)).withValues(this.argumentValuesOf(instrumentedMethod)), MethodInvocation.invoke((MethodDescription)InvocationHandlerAdapter.INVOCATION_HANDLER_TYPE.getDeclaredMethods().filter(ElementMatchers.isAbstract()).getOnly()), this.returning ? new StackManipulation.Compound(new StackManipulation[] { this.assigner.assign(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), instrumentedMethod.getReturnType(), Assigner.Typing.DYNAMIC), MethodReturn.of(instrumentedMethod.getReturnType()) }) : Removal.SINGLE }).apply(methodVisitor, implementationContext);
        return new ByteCodeAppender.Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
    }
    
    static {
        INVOCATION_HANDLER_TYPE = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(InvocationHandler.class);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.cached == ((InvocationHandlerAdapter)o).cached && this.privileged == ((InvocationHandlerAdapter)o).privileged && this.returning == ((InvocationHandlerAdapter)o).returning && this.fieldName.equals(((InvocationHandlerAdapter)o).fieldName) && this.assigner.equals(((InvocationHandlerAdapter)o).assigner));
    }
    
    @Override
    public int hashCode() {
        return ((((this.getClass().hashCode() * 31 + this.fieldName.hashCode()) * 31 + (this.cached ? 1 : 0)) * 31 + (this.privileged ? 1 : 0)) * 31 + (this.returning ? 1 : 0)) * 31 + this.assigner.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ForInstance extends InvocationHandlerAdapter implements WithoutPrivilegeConfiguration
    {
        private static final String PREFIX = "invocationHandler";
        protected final InvocationHandler invocationHandler;
        
        protected ForInstance(final String fieldName, final boolean cached, final boolean privileged, final boolean returning, final Assigner assigner, final InvocationHandler invocationHandler) {
            super(fieldName, cached, privileged, returning, assigner);
            this.invocationHandler = invocationHandler;
        }
        
        @Override
        public WithoutPrivilegeConfiguration withoutMethodCache() {
            return new ForInstance(this.fieldName, false, this.privileged, this.returning, this.assigner, this.invocationHandler);
        }
        
        @Override
        public Implementation.Composable withAssigner(final Assigner assigner) {
            return new ForInstance(this.fieldName, this.cached, this.privileged, this.returning, assigner, this.invocationHandler);
        }
        
        @Override
        public AssignerConfigurable withPrivilegedLookup() {
            return new ForInstance(this.fieldName, this.cached, true, this.returning, this.assigner, this.invocationHandler);
        }
        
        public Implementation andThen(final Implementation implementation) {
            return new Implementation.Compound(new Implementation[] { new ForInstance(this.fieldName, this.cached, this.privileged, false, this.assigner, this.invocationHandler), implementation });
        }
        
        public Implementation.Composable andThen(final Implementation.Composable implementation) {
            return new Implementation.Compound.Composable(new ForInstance(this.fieldName, this.cached, this.privileged, false, this.assigner, this.invocationHandler), implementation);
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            if (!instrumentedType.getDeclaredFields().filter(ElementMatchers.named(this.fieldName).and((ElementMatcher<? super Object>)ElementMatchers.fieldType(InvocationHandlerAdapter.INVOCATION_HANDLER_TYPE.asErasure()))).isEmpty()) {
                throw new IllegalStateException("Field with name " + this.fieldName + " and type " + InvocationHandlerAdapter.INVOCATION_HANDLER_TYPE.asErasure() + " already declared by " + instrumentedType);
            }
            return instrumentedType.withField(new FieldDescription.Token(this.fieldName, 4169, InvocationHandlerAdapter.INVOCATION_HANDLER_TYPE)).withInitializer(new LoadedTypeInitializer.ForStaticField(this.fieldName, this.invocationHandler));
        }
        
        public ByteCodeAppender appender(final Implementation.Target implementationTarget) {
            return new Appender(implementationTarget.getInstrumentedType());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.invocationHandler.equals(((ForInstance)o).invocationHandler)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.invocationHandler.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class Appender implements ByteCodeAppender
        {
            private final TypeDescription instrumentedType;
            final /* synthetic */ ForInstance this$0;
            
            protected Appender(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
                return ForInstance.this.apply(methodVisitor, implementationContext, instrumentedMethod, StackManipulation.Trivial.INSTANCE, (FieldDescription)this.instrumentedType.getDeclaredFields().filter(ElementMatchers.named(ForInstance.this.fieldName).and((ElementMatcher<? super Object>)ElementMatchers.genericFieldType(InvocationHandlerAdapter.INVOCATION_HANDLER_TYPE))).getOnly());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Appender)o).instrumentedType) && ForInstance.this.equals(((Appender)o).this$0));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + ForInstance.this.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ForField extends InvocationHandlerAdapter implements WithoutPrivilegeConfiguration
    {
        private final FieldLocator.Factory fieldLocatorFactory;
        
        protected ForField(final String fieldName, final boolean cached, final boolean privileged, final boolean returning, final Assigner assigner, final FieldLocator.Factory fieldLocatorFactory) {
            super(fieldName, cached, privileged, returning, assigner);
            this.fieldLocatorFactory = fieldLocatorFactory;
        }
        
        @Override
        public WithoutPrivilegeConfiguration withoutMethodCache() {
            return new ForField(this.fieldName, false, this.privileged, this.returning, this.assigner, this.fieldLocatorFactory);
        }
        
        @Override
        public Implementation.Composable withAssigner(final Assigner assigner) {
            return new ForField(this.fieldName, this.cached, this.privileged, this.returning, assigner, this.fieldLocatorFactory);
        }
        
        @Override
        public AssignerConfigurable withPrivilegedLookup() {
            return new ForField(this.fieldName, this.cached, true, this.returning, this.assigner, this.fieldLocatorFactory);
        }
        
        public Implementation andThen(final Implementation implementation) {
            return new Implementation.Compound(new Implementation[] { new ForField(this.fieldName, this.cached, this.privileged, false, this.assigner, this.fieldLocatorFactory), implementation });
        }
        
        public Implementation.Composable andThen(final Implementation.Composable implementation) {
            return new Implementation.Compound.Composable(new ForField(this.fieldName, this.cached, this.privileged, false, this.assigner, this.fieldLocatorFactory), implementation);
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public ByteCodeAppender appender(final Implementation.Target implementationTarget) {
            final FieldLocator.Resolution resolution = this.fieldLocatorFactory.make(implementationTarget.getInstrumentedType()).locate(this.fieldName);
            if (!resolution.isResolved()) {
                throw new IllegalStateException("Could not find a field named '" + this.fieldName + "' for " + implementationTarget.getInstrumentedType());
            }
            if (!resolution.getField().getType().asErasure().isAssignableTo(InvocationHandler.class)) {
                throw new IllegalStateException("Field " + resolution.getField() + " does not declare a type that is assignable to invocation handler");
            }
            return new Appender(resolution.getField());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.fieldLocatorFactory.equals(((ForField)o).fieldLocatorFactory)));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.fieldLocatorFactory.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class Appender implements ByteCodeAppender
        {
            private final FieldDescription fieldDescription;
            final /* synthetic */ ForField this$0;
            
            protected Appender(final FieldDescription fieldDescription) {
                this.fieldDescription = fieldDescription;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
                return ForField.this.apply(methodVisitor, implementationContext, instrumentedMethod, this.fieldDescription.isStatic() ? StackManipulation.Trivial.INSTANCE : MethodVariableAccess.loadThis(), this.fieldDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldDescription.equals(((Appender)o).fieldDescription) && ForField.this.equals(((Appender)o).this$0));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + ForField.this.hashCode();
            }
        }
    }
    
    public interface WithoutPrivilegeConfiguration extends AssignerConfigurable
    {
        AssignerConfigurable withPrivilegedLookup();
    }
    
    public interface AssignerConfigurable extends Implementation.Composable
    {
        Implementation.Composable withAssigner(final Assigner p0);
    }
}
