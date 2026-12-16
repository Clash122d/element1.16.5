// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;

public enum MethodVariableAccess
{
    INTEGER(21, 54, StackSize.SINGLE), 
    LONG(22, 55, StackSize.DOUBLE), 
    FLOAT(23, 56, StackSize.SINGLE), 
    DOUBLE(24, 57, StackSize.DOUBLE), 
    REFERENCE(25, 58, StackSize.SINGLE);
    
    private final int loadOpcode;
    private final int storeOpcode;
    private final StackSize size;
    private static /* synthetic */ StackManipulation loadThis;
    
    private MethodVariableAccess(final int loadOpcode, final int storeOpcode, final StackSize stackSize) {
        this.loadOpcode = loadOpcode;
        this.size = stackSize;
        this.storeOpcode = storeOpcode;
    }
    
    public static MethodVariableAccess of(final TypeDefinition typeDefinition) {
        if (!typeDefinition.isPrimitive()) {
            return MethodVariableAccess.REFERENCE;
        }
        if (typeDefinition.represents(Long.TYPE)) {
            return MethodVariableAccess.LONG;
        }
        if (typeDefinition.represents(Double.TYPE)) {
            return MethodVariableAccess.DOUBLE;
        }
        if (typeDefinition.represents(Float.TYPE)) {
            return MethodVariableAccess.FLOAT;
        }
        if (typeDefinition.represents(Void.TYPE)) {
            throw new IllegalArgumentException("Variable type cannot be void");
        }
        return MethodVariableAccess.INTEGER;
    }
    
    public static MethodLoading allArgumentsOf(final MethodDescription methodDescription) {
        return new MethodLoading(methodDescription, MethodLoading.TypeCastingHandler.NoOp.INSTANCE);
    }
    
    @CachedReturnPlugin.Enhance("loadThis")
    public static StackManipulation loadThis() {
        StackManipulation loadThis = (MethodVariableAccess.loadThis != null) ? null : MethodVariableAccess.REFERENCE.loadFrom(0);
        if (loadThis == null) {
            loadThis = MethodVariableAccess.loadThis;
        }
        else {
            MethodVariableAccess.loadThis = loadThis;
        }
        return loadThis;
    }
    
    public StackManipulation loadFrom(final int offset) {
        return new OffsetLoading(offset);
    }
    
    public StackManipulation storeAt(final int offset) {
        return new OffsetWriting(offset);
    }
    
    public StackManipulation increment(final int offset, final int value) {
        if (this != MethodVariableAccess.INTEGER) {
            throw new IllegalStateException("Cannot increment type: " + this);
        }
        return new OffsetIncrementing(offset, value);
    }
    
    public static StackManipulation load(final ParameterDescription parameterDescription) {
        return of(parameterDescription.getType()).loadFrom(parameterDescription.getOffset());
    }
    
    public static StackManipulation store(final ParameterDescription parameterDescription) {
        return of(parameterDescription.getType()).storeAt(parameterDescription.getOffset());
    }
    
    public static StackManipulation increment(final ParameterDescription parameterDescription, final int value) {
        return of(parameterDescription.getType()).increment(parameterDescription.getOffset(), value);
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class MethodLoading extends StackManipulation.AbstractBase
    {
        private final MethodDescription methodDescription;
        private final TypeCastingHandler typeCastingHandler;
        
        protected MethodLoading(final MethodDescription methodDescription, final TypeCastingHandler typeCastingHandler) {
            this.methodDescription = methodDescription;
            this.typeCastingHandler = typeCastingHandler;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>();
            for (final ParameterDescription parameterDescription : this.methodDescription.getParameters()) {
                final TypeDescription parameterType = parameterDescription.getType().asErasure();
                stackManipulations.add(MethodVariableAccess.of(parameterType).loadFrom(parameterDescription.getOffset()));
                stackManipulations.add(this.typeCastingHandler.ofIndex(parameterType, parameterDescription.getIndex()));
            }
            return new StackManipulation.Compound(stackManipulations).apply(methodVisitor, implementationContext);
        }
        
        public StackManipulation prependThisReference() {
            return this.methodDescription.isStatic() ? this : new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.loadThis(), this });
        }
        
        public MethodLoading asBridgeOf(final MethodDescription bridgeTarget) {
            return new MethodLoading(this.methodDescription, new TypeCastingHandler.ForBridgeTarget(bridgeTarget));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((MethodLoading)o).methodDescription) && this.typeCastingHandler.equals(((MethodLoading)o).typeCastingHandler));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.typeCastingHandler.hashCode();
        }
        
        protected interface TypeCastingHandler
        {
            StackManipulation ofIndex(final TypeDescription p0, final int p1);
            
            public enum NoOp implements TypeCastingHandler
            {
                INSTANCE;
                
                public StackManipulation ofIndex(final TypeDescription parameterType, final int index) {
                    return StackManipulation.Trivial.INSTANCE;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForBridgeTarget implements TypeCastingHandler
            {
                private final MethodDescription bridgeTarget;
                
                public ForBridgeTarget(final MethodDescription bridgeTarget) {
                    this.bridgeTarget = bridgeTarget;
                }
                
                public StackManipulation ofIndex(final TypeDescription parameterType, final int index) {
                    final TypeDescription targetType = this.bridgeTarget.getParameters().get(index).getType().asErasure();
                    return parameterType.equals(targetType) ? StackManipulation.Trivial.INSTANCE : TypeCasting.to(targetType);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.bridgeTarget.equals(((ForBridgeTarget)o).bridgeTarget));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.bridgeTarget.hashCode();
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class OffsetLoading extends StackManipulation.AbstractBase
    {
        private final int offset;
        final /* synthetic */ MethodVariableAccess this$0;
        
        protected OffsetLoading(final int offset) {
            this.offset = offset;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitVarInsn(MethodVariableAccess.this.loadOpcode, this.offset);
            return MethodVariableAccess.this.size.toIncreasingSize();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.offset == ((OffsetLoading)o).offset && MethodVariableAccess.this.equals(((OffsetLoading)o).this$0));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.offset) * 31 + MethodVariableAccess.this.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class OffsetWriting extends StackManipulation.AbstractBase
    {
        private final int offset;
        final /* synthetic */ MethodVariableAccess this$0;
        
        protected OffsetWriting(final int offset) {
            this.offset = offset;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitVarInsn(MethodVariableAccess.this.storeOpcode, this.offset);
            return MethodVariableAccess.this.size.toDecreasingSize();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.offset == ((OffsetWriting)o).offset && MethodVariableAccess.this.equals(((OffsetWriting)o).this$0));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.offset) * 31 + MethodVariableAccess.this.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class OffsetIncrementing extends StackManipulation.AbstractBase
    {
        private final int offset;
        private final int value;
        
        protected OffsetIncrementing(final int offset, final int value) {
            this.offset = offset;
            this.value = value;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitIincInsn(this.offset, this.value);
            return StackManipulation.Size.ZERO;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.offset == ((OffsetIncrementing)o).offset && this.value == ((OffsetIncrementing)o).value);
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.offset) * 31 + this.value;
        }
    }
}
