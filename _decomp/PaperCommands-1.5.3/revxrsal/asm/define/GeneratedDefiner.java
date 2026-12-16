// 
// Decompiled by Procyon v0.6.0
// 

package revxrsal.asm.define;

import java.util.HashMap;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import java.util.Map;

final class GeneratedDefiner implements ClassDefiner
{
    private static final Map<ClassLoader, GClassLoader> loaders;
    
    @NotNull
    @Override
    public Class<?> defineClass(@NotNull final ClassLoader classLoader, @NotNull final String name, final byte[] data) {
        final GClassLoader loader = GeneratedDefiner.loaders.computeIfAbsent(classLoader, GClassLoader::new);
        synchronized (loader.getClassLoadingLock(name)) {
            if (loader.hasClass(name)) {
                throw new IllegalArgumentException("Class " + name + " is already defined in this class loader!");
            }
            final Class<?> c = loader.define(name, data);
            assert c.getName().equals(name);
            return c;
        }
    }
    
    static {
        loaders = new HashMap<ClassLoader, GClassLoader>();
    }
    
    private static class GClassLoader extends ClassLoader
    {
        private GClassLoader(final ClassLoader parent) {
            super(parent);
        }
        
        private Class<?> define(@NotNull final String name, final byte[] data) {
            synchronized (this.getClassLoadingLock(name)) {
                assert !this.hasClass(name);
                final Class<?> c = this.defineClass(name, data, 0, data.length);
                this.resolveClass(c);
                return c;
            }
        }
        
        @NotNull
        public Object getClassLoadingLock(@NotNull final String name) {
            return super.getClassLoadingLock(name);
        }
        
        public boolean hasClass(@NotNull final String name) {
            synchronized (this.getClassLoadingLock(name)) {
                try {
                    Class.forName(name);
                    return true;
                }
                catch (final ClassNotFoundException e) {
                    return false;
                }
            }
        }
        
        static {
            ClassLoader.registerAsParallelCapable();
        }
    }
}
