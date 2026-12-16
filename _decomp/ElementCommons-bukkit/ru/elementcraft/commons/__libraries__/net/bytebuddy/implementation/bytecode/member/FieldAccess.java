// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;

public enum FieldAccess
{
    STATIC(179, 178, StackSize.ZERO), 
    INSTANCE(181, 180, StackSize.SINGLE);
    
    private final int putterOpcode;
    private final int getterOpcode;
    private final int targetSizeChange;
    
    private FieldAccess(final int putterOpcode, final int getterOpcode, final StackSize targetSizeChange) {
        this.putterOpcode = putterOpcode;
        this.getterOpcode = getterOpcode;
        this.targetSizeChange = targetSizeChange.getSize();
    }
    
    public static StackManipulation forEnumeration(final EnumerationDescription enumerationDescription) {
        final FieldList<FieldDescription.InDefinedShape> fieldList = enumerationDescription.getEnumerationType().getDeclaredFields().filter(ElementMatchers.named(enumerationDescription.getValue()));
        return (fieldList.size() != 1 || !fieldList.getOnly().isStatic() || !fieldList.getOnly().isPublic() || !fieldList.getOnly().isEnum()) ? StackManipulation.Illegal.INSTANCE : FieldAccess.STATIC.new AccessDispatcher(fieldList.getOnly()).read();
    }
    
    public static Defined forField(final FieldDescription.InDefinedShape fieldDescription) {
        return fieldDescription.isStatic() ? FieldAccess.STATIC.new AccessDispatcher(fieldDescription) : FieldAccess.INSTANCE.new AccessDispatcher(fieldDescription);
    }
    
    public static Defined forField(final FieldDescription fieldDescription) {
        final FieldDescription.InDefinedShape declaredField = ((ByteCodeElement.TypeDependant<FieldDescription.InDefinedShape, S>)fieldDescription).asDefined();
        return fieldDescription.getType().asErasure().equals(declaredField.getType().asErasure()) ? forField(declaredField) : OfGenericField.of(fieldDescription, forField(declaredField));
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class OfGenericField implements Defined
    {
        private final TypeDefinition targetType;
        private final Defined defined;
        
        protected OfGenericField(final TypeDefinition targetType, final Defined defined) {
            this.targetType = targetType;
            this.defined = defined;
        }
        
        protected static Defined of(final FieldDescription fieldDescription, final Defined fieldAccess) {
            return new OfGenericField(fieldDescription.getType(), fieldAccess);
        }
        
        public StackManipulation read() {
            return new StackManipulation.Compound(new StackManipulation[] { this.defined.read(), TypeCasting.to(this.targetType) });
        }
        
        public StackManipulation write() {
            return this.defined.write();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.targetType.equals(((OfGenericField)o).targetType) && this.defined.equals(((OfGenericField)o).defined));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.defined.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class AccessDispatcher implements Defined
    {
        private final FieldDescription.InDefinedShape fieldDescription;
        final /* synthetic */ FieldAccess this$0;
        
        protected AccessDispatcher(final FieldDescription.InDefinedShape fieldDescription) {
            this.fieldDescription = fieldDescription;
        }
        
        public StackManipulation read() {
            return new FieldGetInstruction();
        }
        
        public StackManipulation write() {
            return new FieldPutInstruction();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && FieldAccess.this.equals(((AccessDispatcher)o).this$0) && this.fieldDescription.equals(((AccessDispatcher)o).fieldDescription));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + FieldAccess.this.hashCode();
        }
        
        private abstract class AbstractFieldInstruction extends StackManipulation.AbstractBase
        {
            public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                methodVisitor.visitFieldInsn(this.getOpcode(), AccessDispatcher.this.fieldDescription.getDeclaringType().getInternalName(), AccessDispatcher.this.fieldDescription.getInternalName(), AccessDispatcher.this.fieldDescription.getDescriptor());
                return this.resolveSize(AccessDispatcher.this.fieldDescription.getType().getStackSize());
            }
            
            protected abstract int getOpcode();
            
            protected abstract StackManipulation.Size resolveSize(final StackSize p0);
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class FieldGetInstruction extends AbstractFieldInstruction
        {
            final /* synthetic */ AccessDispatcher this$1;
            
            @Override
            protected int getOpcode() {
                return FieldAccess.this.getterOpcode;
            }
            
            @Override
            protected StackManipulation.Size resolveSize(final StackSize fieldSize) {
                final int sizeChange = fieldSize.getSize() - FieldAccess.this.targetSizeChange;
                return new StackManipulation.Size(sizeChange, sizeChange);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && AccessDispatcher.this.equals(((FieldGetInstruction)o).this$1));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + AccessDispatcher.this.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
        protected class FieldPutInstruction extends AbstractFieldInstruction
        {
            final /* synthetic */ AccessDispatcher this$1;
            
            @Override
            protected int getOpcode() {
                return FieldAccess.this.putterOpcode;
            }
            
            @Override
            protected StackManipulation.Size resolveSize(final StackSize fieldSize) {
                return new StackManipulation.Size(-1 * (fieldSize.getSize() + FieldAccess.this.targetSizeChange), 0);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && AccessDispatcher.this.equals(((FieldPutInstruction)o).this$1));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + AccessDispatcher.this.hashCode();
            }
        }
    }
    
    public interface Defined
    {
        StackManipulation read();
        
        StackManipulation write();
    }
}
