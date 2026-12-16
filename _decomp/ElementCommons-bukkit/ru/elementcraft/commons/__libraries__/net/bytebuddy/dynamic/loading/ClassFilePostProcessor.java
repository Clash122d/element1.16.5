// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading;

import java.util.Collection;
import java.util.Collections;
import java.security.AllPermission;
import java.util.Enumeration;
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.CodeSource;
import java.lang.instrument.IllegalClassFormatException;
import java.lang.instrument.ClassFileTransformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.security.ProtectionDomain;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;

public interface ClassFilePostProcessor
{
    byte[] transform(@MaybeNull final ClassLoader p0, final String p1, @MaybeNull final ProtectionDomain p2, final byte[] p3);
    
    public enum NoOp implements ClassFilePostProcessor
    {
        INSTANCE;
        
        public byte[] transform(@MaybeNull final ClassLoader classLoader, final String name, @MaybeNull final ProtectionDomain protectionDomain, final byte[] binaryRepresentation) {
            return binaryRepresentation;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForClassFileTransformer implements ClassFilePostProcessor
    {
        protected static final ProtectionDomain ALL_PRIVILEGES;
        @AlwaysNull
        private static final Class<?> UNLOADED_TYPE;
        private final ClassFileTransformer classFileTransformer;
        
        public ForClassFileTransformer(final ClassFileTransformer classFileTransformer) {
            this.classFileTransformer = classFileTransformer;
        }
        
        public byte[] transform(@MaybeNull final ClassLoader classLoader, final String name, @MaybeNull final ProtectionDomain protectionDomain, final byte[] binaryRepresentation) {
            try {
                final byte[] transformed = this.classFileTransformer.transform(classLoader, name.replace('.', '/'), ForClassFileTransformer.UNLOADED_TYPE, (protectionDomain == null) ? ForClassFileTransformer.ALL_PRIVILEGES : protectionDomain, binaryRepresentation);
                return (transformed == null) ? binaryRepresentation : transformed;
            }
            catch (final IllegalClassFormatException exception) {
                throw new IllegalStateException("Failed to transform " + name, exception);
            }
        }
        
        static {
            ALL_PRIVILEGES = new ProtectionDomain(null, new AllPermissionsCollection());
            UNLOADED_TYPE = null;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classFileTransformer.equals(((ForClassFileTransformer)o).classFileTransformer));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class AllPermissionsCollection extends PermissionCollection
        {
            private static final long serialVersionUID = 1L;
            
            @Override
            public void add(final Permission permission) {
                throw new UnsupportedOperationException("add");
            }
            
            @Override
            public boolean implies(final Permission permission) {
                return true;
            }
            
            @Override
            public Enumeration<Permission> elements() {
                return (Enumeration<Permission>)Collections.enumeration(Collections.singleton(new AllPermission()));
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass());
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode();
            }
        }
    }
}
