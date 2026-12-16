// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.TextConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Duplication;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.TypeCreation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Throw;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;

@HashCodeAndEqualsPlugin.Enhance
public class ExceptionMethod implements Implementation, ByteCodeAppender
{
    private final ConstructionDelegate constructionDelegate;
    
    public ExceptionMethod(final ConstructionDelegate constructionDelegate) {
        this.constructionDelegate = constructionDelegate;
    }
    
    public static Implementation throwing(final Class<? extends Throwable> throwableType) {
        return throwing(TypeDescription.ForLoadedType.of(throwableType));
    }
    
    public static Implementation throwing(final TypeDescription throwableType) {
        if (!throwableType.isAssignableTo(Throwable.class)) {
            throw new IllegalArgumentException(throwableType + " does not extend throwable");
        }
        return new ExceptionMethod(new ConstructionDelegate.ForDefaultConstructor(throwableType));
    }
    
    public static Implementation throwing(final Class<? extends Throwable> throwableType, final String message) {
        return throwing(TypeDescription.ForLoadedType.of(throwableType), message);
    }
    
    public static Implementation throwing(final TypeDescription throwableType, final String message) {
        if (!throwableType.isAssignableTo(Throwable.class)) {
            throw new IllegalArgumentException(throwableType + " does not extend throwable");
        }
        return new ExceptionMethod(new ConstructionDelegate.ForStringConstructor(throwableType, message));
    }
    
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return instrumentedType;
    }
    
    public ByteCodeAppender appender(final Target implementationTarget) {
        return this;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
        final StackManipulation.Size stackSize = new StackManipulation.Compound(new StackManipulation[] { this.constructionDelegate.make(), Throw.INSTANCE }).apply(methodVisitor, implementationContext);
        return new Size(stackSize.getMaximalSize(), instrumentedMethod.getStackSize());
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.constructionDelegate.equals(((ExceptionMethod)o).constructionDelegate));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.constructionDelegate.hashCode();
    }
    
    public interface ConstructionDelegate
    {
        StackManipulation make();
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForDefaultConstructor implements ConstructionDelegate
        {
            private final TypeDescription throwableType;
            private final MethodDescription targetConstructor;
            
            public ForDefaultConstructor(final TypeDescription throwableType) {
                this.throwableType = throwableType;
                this.targetConstructor = (MethodDescription)throwableType.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(0))).getOnly();
            }
            
            public StackManipulation make() {
                return new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(this.throwableType), Duplication.SINGLE, MethodInvocation.invoke(this.targetConstructor) });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.throwableType.equals(((ForDefaultConstructor)o).throwableType) && this.targetConstructor.equals(((ForDefaultConstructor)o).targetConstructor));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.throwableType.hashCode()) * 31 + this.targetConstructor.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForStringConstructor implements ConstructionDelegate
        {
            private final TypeDescription throwableType;
            private final MethodDescription targetConstructor;
            private final String message;
            
            public ForStringConstructor(final TypeDescription throwableType, final String message) {
                this.throwableType = throwableType;
                this.targetConstructor = (MethodDescription)throwableType.getDeclaredMethods().filter(ElementMatchers.isConstructor().and((ElementMatcher<? super Object>)ElementMatchers.takesArguments(String.class))).getOnly();
                this.message = message;
            }
            
            public StackManipulation make() {
                return new StackManipulation.Compound(new StackManipulation[] { TypeCreation.of(this.throwableType), Duplication.SINGLE, new TextConstant(this.message), MethodInvocation.invoke(this.targetConstructor) });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.message.equals(((ForStringConstructor)o).message) && this.throwableType.equals(((ForStringConstructor)o).throwableType) && this.targetConstructor.equals(((ForStringConstructor)o).targetConstructor));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.throwableType.hashCode()) * 31 + this.targetConstructor.hashCode()) * 31 + this.message.hashCode();
            }
        }
    }
}
