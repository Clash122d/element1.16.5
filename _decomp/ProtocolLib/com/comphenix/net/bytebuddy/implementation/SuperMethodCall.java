// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation;

import com.comphenix.net.bytebuddy.implementation.bytecode.Removal;
import com.comphenix.net.bytebuddy.description.type.TypeDefinition;
import com.comphenix.net.bytebuddy.implementation.bytecode.member.MethodReturn;
import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import com.comphenix.net.bytebuddy.dynamic.scaffold.InstrumentedType;

public enum SuperMethodCall implements Implementation.Composable
{
    INSTANCE;
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return instrumentedType;
    }
    
    public ByteCodeAppender appender(final Implementation.Target implementationTarget) {
        return new Appender(implementationTarget, Appender.TerminationHandler.RETURNING);
    }
    
    public Implementation andThen(final Implementation implementation) {
        return new Implementation.Compound(new Implementation[] { WithoutReturn.INSTANCE, implementation });
    }
    
    public Implementation.Composable andThen(final Implementation.Composable implementation) {
        return new Implementation.Compound.Composable(WithoutReturn.INSTANCE, implementation);
    }
    
    protected enum WithoutReturn implements Implementation
    {
        INSTANCE;
        
        public InstrumentedType prepare(final InstrumentedType instrumentedType) {
            return instrumentedType;
        }
        
        public ByteCodeAppender appender(final Target implementationTarget) {
            return new Appender(implementationTarget, Appender.TerminationHandler.DROPPING);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class Appender implements ByteCodeAppender
    {
        private final Implementation.Target implementationTarget;
        private final TerminationHandler terminationHandler;
        
        protected Appender(final Implementation.Target implementationTarget, final TerminationHandler terminationHandler) {
            this.implementationTarget = implementationTarget;
            this.terminationHandler = terminationHandler;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            final StackManipulation superMethodCall = this.implementationTarget.invokeDominant(instrumentedMethod.asSignatureToken()).withCheckedCompatibilityTo(instrumentedMethod.asTypeToken());
            if (!superMethodCall.isValid()) {
                throw new IllegalStateException("Cannot call super (or default) method for " + instrumentedMethod);
            }
            final StackManipulation.Size size = new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.allArgumentsOf(instrumentedMethod).prependThisReference(), superMethodCall, this.terminationHandler.of(instrumentedMethod) }).apply(methodVisitor, implementationContext);
            return new Size(size.getMaximalSize(), instrumentedMethod.getStackSize());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.terminationHandler.equals(((Appender)o).terminationHandler) && this.implementationTarget.equals(((Appender)o).implementationTarget));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + this.terminationHandler.hashCode();
        }
        
        protected enum TerminationHandler
        {
            RETURNING {
                @Override
                protected StackManipulation of(final MethodDescription methodDescription) {
                    return MethodReturn.of(methodDescription.getReturnType());
                }
            }, 
            DROPPING {
                @Override
                protected StackManipulation of(final MethodDescription methodDescription) {
                    return Removal.of(methodDescription.getReturnType());
                }
            };
            
            protected abstract StackManipulation of(final MethodDescription p0);
        }
    }
}
