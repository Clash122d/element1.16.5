// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.ConstantValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public abstract class FixedValue implements Implementation
{
    protected final Assigner assigner;
    protected final Assigner.Typing typing;
    
    protected FixedValue(final Assigner assigner, final Assigner.Typing typing) {
        this.assigner = assigner;
        this.typing = typing;
    }
    
    public static AssignerConfigurable value(final Object value) {
        final ConstantValue constant = ConstantValue.Simple.wrapOrNull(value);
        return (constant == null) ? reference(value) : new ForConstantValue(constant.toStackManipulation(), constant.getTypeDescription());
    }
    
    public static AssignerConfigurable reference(final Object value) {
        return reference(value, "value$" + RandomString.hashOf(value));
    }
    
    public static AssignerConfigurable reference(final Object value, final String name) {
        return new ForValue(value, name);
    }
    
    public static AssignerConfigurable value(final TypeDescription type) {
        return new ForConstantValue(ClassConstant.of(type), TypeDescription.ForLoadedType.of(Class.class));
    }
    
    public static AssignerConfigurable value(final ConstantValue constant) {
        return new ForConstantValue(constant.toStackManipulation(), constant.getTypeDescription());
    }
    
    public static AssignerConfigurable value(final JavaConstant constant) {
        return value((ConstantValue)constant);
    }
    
    public static AssignerConfigurable argument(final int index) {
        if (index < 0) {
            throw new IllegalArgumentException("Argument index cannot be negative: " + index);
        }
        return new ForArgument(index);
    }
    
    public static AssignerConfigurable self() {
        return new ForThisValue();
    }
    
    public static Implementation nullValue() {
        return ForNullValue.INSTANCE;
    }
    
    public static AssignerConfigurable originType() {
        return new ForOriginType();
    }
    
    protected ByteCodeAppender.Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod, final TypeDescription.Generic typeDescription, final StackManipulation stackManipulation) {
        final StackManipulation assignment = this.assigner.assign(typeDescription, instrumentedMethod.getReturnType(), this.typing);
        if (!assignment.isValid()) {
            throw new IllegalArgumentException("Cannot return value of type " + typeDescription + " for " + instrumentedMethod);
        }
        final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { stackManipulation, assignment, MethodReturn.of(instrumentedMethod.getReturnType()) }).apply(methodVisitor, implementationContext);
        return new ByteCodeAppender.Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((FixedValue)o).typing) && this.assigner.equals(((FixedValue)o).assigner));
    }
    
    @Override
    public int hashCode() {
        return (this.getClass().hashCode() * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
    }
    
    protected enum ForNullValue implements Implementation, ByteCodeAppender
    {
        INSTANCE;
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return this;
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
            if (instrumentedMethod.getReturnType().isPrimitive()) {
                throw new IllegalStateException("Cannot return null from " + instrumentedMethod);
            }
            return new ByteCodeAppender.Simple(new StackManipulation[] { NullConstant.INSTANCE, MethodReturn.REFERENCE }).apply(methodVisitor, implementationContext, instrumentedMethod);
        }
    }
    
    protected static class ForOriginType extends FixedValue implements AssignerConfigurable
    {
        protected ForOriginType() {
            this(Assigner.DEFAULT, Assigner.Typing.STATIC);
        }
        
        private ForOriginType(final Assigner assigner, final Assigner.Typing typing) {
            super(assigner, typing);
        }
        
        public Implementation withAssigner(final Assigner assigner, final Assigner.Typing typing) {
            return new ForOriginType(assigner, typing);
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(implementationTarget.getOriginType().asErasure());
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class Appender implements ByteCodeAppender
        {
            private final TypeDescription originType;
            final /* synthetic */ ForOriginType this$0;
            
            protected Appender(final TypeDescription originType) {
                this.originType = originType;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                return ForOriginType.this.apply(methodVisitor, implementationContext, instrumentedMethod, TypeDescription.ForLoadedType.of(Class.class).asGenericType(), ClassConstant.of(this.originType));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.originType.equals(((Appender)o).originType) && ForOriginType.this.equals(((Appender)o).this$0));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.originType.hashCode()) * 31 + ForOriginType.this.hashCode();
            }
        }
    }
    
    protected static class ForThisValue extends FixedValue implements AssignerConfigurable
    {
        protected ForThisValue() {
            super(Assigner.DEFAULT, Assigner.Typing.STATIC);
        }
        
        private ForThisValue(final Assigner assigner, final Assigner.Typing typing) {
            super(assigner, typing);
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(implementationTarget.getInstrumentedType());
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public Implementation withAssigner(final Assigner assigner, final Assigner.Typing typing) {
            return new ForThisValue(assigner, typing);
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Appender implements ByteCodeAppender
        {
            private final TypeDescription instrumentedType;
            
            protected Appender(final TypeDescription instrumentedType) {
                this.instrumentedType = instrumentedType;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                if (instrumentedMethod.isStatic() || !this.instrumentedType.isAssignableTo(instrumentedMethod.getReturnType().asErasure())) {
                    throw new IllegalStateException("Cannot return 'this' from " + instrumentedMethod);
                }
                return new ByteCodeAppender.Simple(new StackManipulation[] { MethodVariableAccess.loadThis(), MethodReturn.REFERENCE }).apply(methodVisitor, implementationContext, instrumentedMethod);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Appender)o).instrumentedType));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ForArgument extends FixedValue implements AssignerConfigurable, ByteCodeAppender
    {
        private final int index;
        
        protected ForArgument(final int index) {
            this(Assigner.DEFAULT, Assigner.Typing.STATIC, index);
        }
        
        private ForArgument(final Assigner assigner, final Assigner.Typing typing, final int index) {
            super(assigner, typing);
            this.index = index;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
            if (instrumentedMethod.getParameters().size() <= this.index) {
                throw new IllegalStateException(instrumentedMethod + " does not define a parameter with index " + this.index);
            }
            final ParameterDescription parameterDescription = instrumentedMethod.getParameters().get(this.index);
            final StackManipulation stackManipulation = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.load(parameterDescription), this.assigner.assign(parameterDescription.getType(), instrumentedMethod.getReturnType(), this.typing), MethodReturn.of(instrumentedMethod.getReturnType()) });
            if (!stackManipulation.isValid()) {
                throw new IllegalStateException("Cannot assign " + instrumentedMethod.getReturnType() + " to " + parameterDescription);
            }
            return new Size(stackManipulation.apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return this;
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public Implementation withAssigner(final Assigner assigner, final Assigner.Typing typing) {
            return new ForArgument(assigner, typing, this.index);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.index == ((ForArgument)o).index));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode() * 31 + this.index;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ForConstantValue extends FixedValue implements AssignerConfigurable, ByteCodeAppender
    {
        private final StackManipulation valueLoadInstruction;
        private final TypeDescription loadedType;
        
        protected ForConstantValue(final StackManipulation valueLoadInstruction, final Class<?> loadedType) {
            this(valueLoadInstruction, TypeDescription.ForLoadedType.of(loadedType));
        }
        
        protected ForConstantValue(final StackManipulation valueLoadInstruction, final TypeDescription loadedType) {
            this(Assigner.DEFAULT, Assigner.Typing.STATIC, valueLoadInstruction, loadedType);
        }
        
        private ForConstantValue(final Assigner assigner, final Assigner.Typing typing, final StackManipulation valueLoadInstruction, final TypeDescription loadedType) {
            super(assigner, typing);
            this.valueLoadInstruction = valueLoadInstruction;
            this.loadedType = loadedType;
        }
        
        public Implementation withAssigner(final Assigner assigner, final Assigner.Typing typing) {
            return new ForConstantValue(assigner, typing, this.valueLoadInstruction, this.loadedType);
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return this;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
            return this.apply(methodVisitor, implementationContext, instrumentedMethod, this.loadedType.asGenericType(), this.valueLoadInstruction);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.valueLoadInstruction.equals(((ForConstantValue)o).valueLoadInstruction) && this.loadedType.equals(((ForConstantValue)o).loadedType)));
        }
        
        @Override
        public int hashCode() {
            return (super.hashCode() * 31 + this.valueLoadInstruction.hashCode()) * 31 + this.loadedType.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ForValue extends FixedValue implements AssignerConfigurable
    {
        private static final String PREFIX = "value";
        private final String name;
        private final Object value;
        
        protected ForValue(final Object value, final String name) {
            this(Assigner.DEFAULT, Assigner.Typing.STATIC, value, name);
        }
        
        private ForValue(final Assigner assigner, final Assigner.Typing typing, final Object value, final String name) {
            super(assigner, typing);
            this.name = name;
            this.value = value;
        }
        
        public Implementation withAssigner(final Assigner assigner, final Assigner.Typing typing) {
            return new ForValue(assigner, typing, this.value, this.name);
        }
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType.withAuxiliaryField(new FieldDescription.Token(this.name, 4169, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.value.getClass())), this.value);
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new StaticFieldByteCodeAppender(implementationTarget.getInstrumentedType());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForValue)o).name) && this.value.equals(((ForValue)o).value)));
        }
        
        @Override
        public int hashCode() {
            return (super.hashCode() * 31 + this.name.hashCode()) * 31 + this.value.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        private class StaticFieldByteCodeAppender implements ByteCodeAppender
        {
            private final StackManipulation fieldGetAccess;
            
            private StaticFieldByteCodeAppender(final TypeDescription instrumentedType) {
                this.fieldGetAccess = FieldAccess.forField((FieldDescription.InDefinedShape)instrumentedType.getDeclaredFields().filter(ElementMatchers.named(ForValue.this.name)).getOnly()).read();
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
                return ForValue.this.apply(methodVisitor, implementationContext, instrumentedMethod, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(ForValue.this.value.getClass()), this.fieldGetAccess);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.fieldGetAccess.equals(((StaticFieldByteCodeAppender)o).fieldGetAccess));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.fieldGetAccess.hashCode();
            }
        }
    }
    
    public interface AssignerConfigurable extends Implementation
    {
        Implementation withAssigner(final Assigner p0, final Assigner.Typing p1);
    }
}
