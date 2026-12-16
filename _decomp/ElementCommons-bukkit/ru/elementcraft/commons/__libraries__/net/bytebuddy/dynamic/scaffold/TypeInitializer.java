// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;

public interface TypeInitializer extends ByteCodeAppender
{
    boolean isDefined();
    
    TypeInitializer expandWith(final ByteCodeAppender p0);
    
    TypeWriter.MethodPool.Record wrap(final TypeWriter.MethodPool.Record p0);
    
    public enum None implements TypeInitializer
    {
        INSTANCE;
        
        public boolean isDefined() {
            return false;
        }
        
        public TypeInitializer expandWith(final ByteCodeAppender byteCodeAppenderFactory) {
            return new Simple(byteCodeAppenderFactory);
        }
        
        public TypeWriter.MethodPool.Record wrap(final TypeWriter.MethodPool.Record record) {
            return record;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            return Size.ZERO;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Simple implements TypeInitializer
    {
        private final ByteCodeAppender byteCodeAppender;
        
        public Simple(final ByteCodeAppender byteCodeAppender) {
            this.byteCodeAppender = byteCodeAppender;
        }
        
        public boolean isDefined() {
            return true;
        }
        
        public TypeInitializer expandWith(final ByteCodeAppender byteCodeAppender) {
            return new Simple(new Compound(new ByteCodeAppender[] { this.byteCodeAppender, byteCodeAppender }));
        }
        
        public TypeWriter.MethodPool.Record wrap(final TypeWriter.MethodPool.Record record) {
            return record.prepend(this.byteCodeAppender);
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            return this.byteCodeAppender.apply(methodVisitor, implementationContext, instrumentedMethod);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.byteCodeAppender.equals(((Simple)o).byteCodeAppender));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.byteCodeAppender.hashCode();
        }
    }
    
    public interface Drain
    {
        void apply(final ClassVisitor p0, final TypeInitializer p1, final Implementation.Context p2);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Default implements Drain
        {
            protected final TypeDescription instrumentedType;
            protected final TypeWriter.MethodPool methodPool;
            protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
            
            public Default(final TypeDescription instrumentedType, final TypeWriter.MethodPool methodPool, final AnnotationValueFilter.Factory annotationValueFilterFactory) {
                this.instrumentedType = instrumentedType;
                this.methodPool = methodPool;
                this.annotationValueFilterFactory = annotationValueFilterFactory;
            }
            
            public void apply(final ClassVisitor classVisitor, final TypeInitializer typeInitializer, final Implementation.Context implementationContext) {
                typeInitializer.wrap(this.methodPool.target(new MethodDescription.Latent.TypeInitializer(this.instrumentedType))).apply(classVisitor, implementationContext, this.annotationValueFilterFactory);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.instrumentedType.equals(((Default)o).instrumentedType) && this.methodPool.equals(((Default)o).methodPool) && this.annotationValueFilterFactory.equals(((Default)o).annotationValueFilterFactory));
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.methodPool.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode();
            }
        }
    }
}
