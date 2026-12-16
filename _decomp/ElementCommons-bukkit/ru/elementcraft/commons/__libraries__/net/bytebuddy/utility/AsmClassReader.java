// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Attribute;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;

public interface AsmClassReader
{
    @MaybeNull
     <T> T unwrap(final Class<T> p0);
    
    void accept(final ClassVisitor p0, final int p1);
    
    public static class Default implements AsmClassReader
    {
        private static final Attribute[] NO_ATTRIBUTES;
        private final ClassReader classReader;
        
        public Default(final ClassReader classReader) {
            this.classReader = classReader;
        }
        
        @MaybeNull
        public <T> T unwrap(final Class<T> type) {
            return type.isInstance(this.classReader) ? type.cast(this.classReader) : null;
        }
        
        public void accept(final ClassVisitor classVisitor, final int flags) {
            this.classReader.accept(classVisitor, Default.NO_ATTRIBUTES, flags);
        }
        
        static {
            NO_ATTRIBUTES = new Attribute[0];
        }
    }
    
    public interface Factory
    {
        AsmClassReader make(final byte[] p0);
        
        AsmClassReader make(final byte[] p0, final boolean p1);
        
        public enum Default implements Factory
        {
            INSTANCE;
            
            public AsmClassReader make(final byte[] binaryRepresentation) {
                return new AsmClassReader.Default(OpenedClassReader.of(binaryRepresentation));
            }
            
            public AsmClassReader make(final byte[] binaryRepresentation, final boolean experimental) {
                return new AsmClassReader.Default(OpenedClassReader.of(binaryRepresentation, experimental));
            }
        }
    }
}
