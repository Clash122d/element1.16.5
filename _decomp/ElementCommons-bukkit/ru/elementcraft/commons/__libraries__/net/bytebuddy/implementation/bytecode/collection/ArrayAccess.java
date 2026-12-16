// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;

public enum ArrayAccess
{
    BYTE(51, 84, StackSize.SINGLE), 
    SHORT(53, 86, StackSize.SINGLE), 
    CHARACTER(52, 85, StackSize.SINGLE), 
    INTEGER(46, 79, StackSize.SINGLE), 
    LONG(47, 80, StackSize.DOUBLE), 
    FLOAT(48, 81, StackSize.SINGLE), 
    DOUBLE(49, 82, StackSize.DOUBLE), 
    REFERENCE(50, 83, StackSize.SINGLE);
    
    private final int loadOpcode;
    private final int storeOpcode;
    private final StackSize stackSize;
    
    private ArrayAccess(final int loadOpcode, final int storeOpcode, final StackSize stackSize) {
        this.loadOpcode = loadOpcode;
        this.storeOpcode = storeOpcode;
        this.stackSize = stackSize;
    }
    
    public static ArrayAccess of(final TypeDefinition componentType) {
        if (!componentType.isPrimitive()) {
            return ArrayAccess.REFERENCE;
        }
        if (componentType.represents(Boolean.TYPE) || componentType.represents(Byte.TYPE)) {
            return ArrayAccess.BYTE;
        }
        if (componentType.represents(Short.TYPE)) {
            return ArrayAccess.SHORT;
        }
        if (componentType.represents(Character.TYPE)) {
            return ArrayAccess.CHARACTER;
        }
        if (componentType.represents(Integer.TYPE)) {
            return ArrayAccess.INTEGER;
        }
        if (componentType.represents(Long.TYPE)) {
            return ArrayAccess.LONG;
        }
        if (componentType.represents(Float.TYPE)) {
            return ArrayAccess.FLOAT;
        }
        if (componentType.represents(Double.TYPE)) {
            return ArrayAccess.DOUBLE;
        }
        throw new IllegalArgumentException("Not a legal array type: " + componentType);
    }
    
    public StackManipulation load() {
        return new Loader();
    }
    
    public StackManipulation store() {
        return new Putter();
    }
    
    public StackManipulation forEach(final List<? extends StackManipulation> processInstructions) {
        final List<StackManipulation> stackManipulations = new ArrayList<StackManipulation>(processInstructions.size());
        int index = 0;
        for (final StackManipulation processInstruction : processInstructions) {
            stackManipulations.add(new StackManipulation.Compound(new StackManipulation[] { Duplication.SINGLE, IntegerConstant.forValue(index++), new Loader(), processInstruction }));
        }
        return new StackManipulation.Compound(stackManipulations);
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class Loader extends StackManipulation.AbstractBase
    {
        final /* synthetic */ ArrayAccess this$0;
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitInsn(ArrayAccess.this.loadOpcode);
            return ArrayAccess.this.stackSize.toIncreasingSize().aggregate(new StackManipulation.Size(-2, 0));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && ArrayAccess.this.equals(((Loader)o).this$0));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + ArrayAccess.this.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class Putter extends StackManipulation.AbstractBase
    {
        final /* synthetic */ ArrayAccess this$0;
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitInsn(ArrayAccess.this.storeOpcode);
            return ArrayAccess.this.stackSize.toDecreasingSize().aggregate(new StackManipulation.Size(-2, 0));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && ArrayAccess.this.equals(((Putter)o).this$0));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + ArrayAccess.this.hashCode();
        }
    }
}
