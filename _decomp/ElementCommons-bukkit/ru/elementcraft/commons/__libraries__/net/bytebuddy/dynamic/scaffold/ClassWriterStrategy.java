// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.AsmClassWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;

@Deprecated
public interface ClassWriterStrategy
{
    ClassWriter resolve(final int p0, final TypePool p1);
    
    ClassWriter resolve(final int p0, final TypePool p1, final ClassReader p2);
    
    @Deprecated
    public enum Default implements ClassWriterStrategy
    {
        CONSTANT_POOL_RETAINING {
            public ClassWriter resolve(final int flags, final TypePool typePool, final ClassReader classReader) {
                return new FrameComputingClassWriter(classReader, flags, typePool);
            }
        }, 
        CONSTANT_POOL_DISCARDING {
            public ClassWriter resolve(final int flags, final TypePool typePool, final ClassReader classReader) {
                return this.resolve(flags, typePool);
            }
        };
        
        public ClassWriter resolve(final int flags, final TypePool typePool) {
            return new FrameComputingClassWriter(flags, typePool);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Delegating implements AsmClassWriter.Factory
    {
        private final ClassWriterStrategy classWriterStrategy;
        
        public Delegating(final ClassWriterStrategy classWriterStrategy) {
            this.classWriterStrategy = classWriterStrategy;
        }
        
        public AsmClassWriter make(final int flags) {
            return this.make(flags, TypePool.Empty.INSTANCE);
        }
        
        public AsmClassWriter make(final int flags, final AsmClassReader classReader) {
            return this.make(flags, classReader, TypePool.Empty.INSTANCE);
        }
        
        public AsmClassWriter make(final int flags, final TypePool typePool) {
            return new AsmClassWriter.Default(this.classWriterStrategy.resolve(flags, typePool));
        }
        
        public AsmClassWriter make(final int flags, final AsmClassReader classReader, final TypePool typePool) {
            final ClassReader unwrapped = classReader.unwrap(ClassReader.class);
            return new AsmClassWriter.Default((unwrapped == null) ? this.classWriterStrategy.resolve(flags, typePool) : this.classWriterStrategy.resolve(flags, typePool, unwrapped));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classWriterStrategy.equals(((Delegating)o).classWriterStrategy));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classWriterStrategy.hashCode();
        }
    }
    
    @Deprecated
    public static class FrameComputingClassWriter extends AsmClassWriter.FrameComputingClassWriter
    {
        public FrameComputingClassWriter(final int flags, final TypePool typePool) {
            super(flags, typePool);
        }
        
        public FrameComputingClassWriter(final ClassReader classReader, final int flags, final TypePool typePool) {
            super(classReader, flags, typePool);
        }
    }
}
