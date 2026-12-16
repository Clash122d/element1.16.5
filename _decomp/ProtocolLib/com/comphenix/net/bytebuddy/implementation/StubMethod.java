// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation;

import com.comphenix.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import com.comphenix.net.bytebuddy.description.type.TypeDefinition;
import com.comphenix.net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import com.comphenix.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import com.comphenix.net.bytebuddy.implementation.bytecode.ByteCodeAppender;

public enum StubMethod implements Implementation.Composable, ByteCodeAppender
{
    INSTANCE;
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return instrumentedType;
    }
    
    public ByteCodeAppender appender(final Implementation.Target implementationTarget) {
        return this;
    }
    
    public Implementation andThen(final Implementation implementation) {
        return implementation;
    }
    
    public Implementation.Composable andThen(final Implementation.Composable implementation) {
        return implementation;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
        final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { DefaultValue.of(instrumentedMethod.getReturnType()), MethodReturn.of(instrumentedMethod.getReturnType()) }).apply(methodVisitor, implementationContext);
        return new Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
    }
}
