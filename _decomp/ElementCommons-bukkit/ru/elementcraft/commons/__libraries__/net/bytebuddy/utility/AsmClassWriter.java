// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;

public interface AsmClassWriter
{
    ClassVisitor getVisitor();
    
    byte[] getBinaryRepresentation();
    
    public static class Default implements AsmClassWriter
    {
        private final ClassWriter classWriter;
        
        public Default(final ClassWriter classWriter) {
            this.classWriter = classWriter;
        }
        
        public ClassVisitor getVisitor() {
            return this.classWriter;
        }
        
        public byte[] getBinaryRepresentation() {
            return this.classWriter.toByteArray();
        }
    }
    
    public static class FrameComputingClassWriter extends ClassWriter
    {
        private final TypePool typePool;
        
        public FrameComputingClassWriter(final int flags, final TypePool typePool) {
            super(flags);
            this.typePool = typePool;
        }
        
        public FrameComputingClassWriter(final ClassReader classReader, final int flags, final TypePool typePool) {
            super(classReader, flags);
            this.typePool = typePool;
        }
        
        @Override
        protected String getCommonSuperClass(final String leftTypeName, final String rightTypeName) {
            TypeDescription leftType = this.typePool.describe(leftTypeName.replace('/', '.')).resolve();
            final TypeDescription rightType = this.typePool.describe(rightTypeName.replace('/', '.')).resolve();
            if (leftType.isAssignableFrom(rightType)) {
                return leftType.getInternalName();
            }
            if (leftType.isAssignableTo(rightType)) {
                return rightType.getInternalName();
            }
            if (leftType.isInterface() || rightType.isInterface()) {
                return TypeDescription.ForLoadedType.of(Object.class).getInternalName();
            }
            do {
                final TypeDescription.Generic superClass = leftType.getSuperClass();
                if (superClass == null) {
                    return TypeDescription.ForLoadedType.of(Object.class).getInternalName();
                }
                leftType = superClass.asErasure();
            } while (!leftType.isAssignableFrom(rightType));
            return leftType.getInternalName();
        }
    }
    
    public interface Factory
    {
        AsmClassWriter make(final int p0);
        
        AsmClassWriter make(final int p0, final AsmClassReader p1);
        
        AsmClassWriter make(final int p0, final TypePool p1);
        
        AsmClassWriter make(final int p0, final AsmClassReader p1, final TypePool p2);
        
        public enum Default implements Factory
        {
            INSTANCE;
            
            public AsmClassWriter make(final int flags) {
                return this.make(flags, TypePool.Empty.INSTANCE);
            }
            
            public AsmClassWriter make(final int flags, final AsmClassReader classReader) {
                return this.make(flags, classReader, TypePool.Empty.INSTANCE);
            }
            
            public AsmClassWriter make(final int flags, final TypePool typePool) {
                return new AsmClassWriter.Default(new FrameComputingClassWriter(flags, typePool));
            }
            
            public AsmClassWriter make(final int flags, final AsmClassReader classReader, final TypePool typePool) {
                final ClassReader unwrapped = classReader.unwrap(ClassReader.class);
                return new AsmClassWriter.Default((unwrapped == null) ? new FrameComputingClassWriter(flags, typePool) : new FrameComputingClassWriter(unwrapped, flags, typePool));
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Suppressing implements Factory
        {
            private final Factory delegate;
            
            public Suppressing(final Factory delegate) {
                this.delegate = delegate;
            }
            
            public AsmClassWriter make(final int flags) {
                return this.delegate.make(flags);
            }
            
            public AsmClassWriter make(final int flags, final AsmClassReader classReader) {
                return this.delegate.make(flags);
            }
            
            public AsmClassWriter make(final int flags, final TypePool typePool) {
                return this.delegate.make(flags, typePool);
            }
            
            public AsmClassWriter make(final int flags, final AsmClassReader classReader, final TypePool typePool) {
                return this.delegate.make(flags, typePool);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((Suppressing)o).delegate));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.delegate.hashCode();
            }
        }
    }
}
