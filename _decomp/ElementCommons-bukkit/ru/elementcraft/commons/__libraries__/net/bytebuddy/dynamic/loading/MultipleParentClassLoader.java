// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.util.Set;
import java.util.HashSet;
import java.util.Collection;
import java.util.Arrays;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.UnknownNull;
import java.util.HashMap;
import java.util.Map;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.net.URL;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Method;
import java.util.List;

public class MultipleParentClassLoader extends InjectionClassLoader
{
    private final List<? extends ClassLoader> parents;
    
    @SuppressFBWarnings(value = { "DP_DO_INSIDE_DO_PRIVILEGED" }, justification = "Must be invoked from targeting class loader type.")
    private static void doRegisterAsParallelCapable() {
        try {
            final Method method = ClassLoader.class.getDeclaredMethod("registerAsParallelCapable", (Class<?>[])new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (final Throwable t) {}
    }
    
    public MultipleParentClassLoader(final List<? extends ClassLoader> parents) {
        this(ClassLoadingStrategy.BOOTSTRAP_LOADER, parents);
    }
    
    public MultipleParentClassLoader(@MaybeNull final ClassLoader parent, final List<? extends ClassLoader> parents) {
        this(parent, parents, true);
    }
    
    public MultipleParentClassLoader(@MaybeNull final ClassLoader parent, final List<? extends ClassLoader> parents, final boolean sealed) {
        super(parent, sealed);
        this.parents = parents;
    }
    
    @Override
    protected Class<?> loadClass(final String name, final boolean resolve) throws ClassNotFoundException {
        for (final ClassLoader parent : this.parents) {
            try {
                final Class<?> type = parent.loadClass(name);
                if (resolve) {
                    this.resolveClass(type);
                }
                return type;
            }
            catch (final ClassNotFoundException ex) {
                continue;
            }
            break;
        }
        return super.loadClass(name, resolve);
    }
    
    @Override
    public URL getResource(final String name) {
        for (final ClassLoader parent : this.parents) {
            final URL url = parent.getResource(name);
            if (url != null) {
                return url;
            }
        }
        return super.getResource(name);
    }
    
    @Override
    public Enumeration<URL> getResources(final String name) throws IOException {
        final List<Enumeration<URL>> enumerations = new ArrayList<Enumeration<URL>>(this.parents.size() + 1);
        for (final ClassLoader parent : this.parents) {
            enumerations.add(parent.getResources(name));
        }
        enumerations.add(super.getResources(name));
        return new CompoundEnumeration(enumerations);
    }
    
    @Override
    protected Map<String, Class<?>> doDefineClasses(final Map<String, byte[]> typeDefinitions) {
        final Map<String, Class<?>> types = new HashMap<String, Class<?>>();
        for (final Map.Entry<String, byte[]> entry : typeDefinitions.entrySet()) {
            types.put(entry.getKey(), this.defineClass(entry.getKey(), entry.getValue(), 0, entry.getValue().length));
        }
        return types;
    }
    
    static {
        doRegisterAsParallelCapable();
    }
    
    protected static class CompoundEnumeration implements Enumeration<URL>
    {
        private static final int FIRST = 0;
        private final List<Enumeration<URL>> enumerations;
        @UnknownNull
        private Enumeration<URL> current;
        
        protected CompoundEnumeration(final List<Enumeration<URL>> enumerations) {
            this.enumerations = enumerations;
        }
        
        public boolean hasMoreElements() {
            if (this.current != null && this.current.hasMoreElements()) {
                return true;
            }
            if (!this.enumerations.isEmpty()) {
                this.current = this.enumerations.remove(0);
                return this.hasMoreElements();
            }
            return false;
        }
        
        @SuppressFBWarnings(value = { "UWF_FIELD_NOT_INITIALIZED_IN_CONSTRUCTOR" }, justification = "Null reference is avoided by element check.")
        public URL nextElement() {
            if (this.hasMoreElements()) {
                return this.current.nextElement();
            }
            throw new NoSuchElementException();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Builder
    {
        private final boolean sealed;
        private final List<? extends ClassLoader> classLoaders;
        
        public Builder() {
            this(true);
        }
        
        public Builder(final boolean sealed) {
            this(Collections.emptyList(), sealed);
        }
        
        private Builder(final List<? extends ClassLoader> classLoaders, final boolean sealed) {
            this.classLoaders = classLoaders;
            this.sealed = sealed;
        }
        
        public Builder append(final Class<?>... type) {
            return this.append(Arrays.asList(type));
        }
        
        public Builder append(final Collection<? extends Class<?>> types) {
            final List<ClassLoader> classLoaders = new ArrayList<ClassLoader>(types.size());
            for (final Class<?> type : types) {
                classLoaders.add(type.getClassLoader());
            }
            return this.append(classLoaders);
        }
        
        public Builder append(final ClassLoader... classLoader) {
            return this.append(Arrays.asList(classLoader));
        }
        
        public Builder append(final List<? extends ClassLoader> classLoaders) {
            final List<ClassLoader> filtered = new ArrayList<ClassLoader>(this.classLoaders.size() + classLoaders.size());
            filtered.addAll(this.classLoaders);
            final Set<ClassLoader> registered = new HashSet<ClassLoader>(this.classLoaders);
            for (final ClassLoader classLoader : classLoaders) {
                if (classLoader != null && registered.add(classLoader)) {
                    filtered.add(classLoader);
                }
            }
            return new Builder(filtered, this.sealed);
        }
        
        public Builder appendMostSpecific(final Class<?>... type) {
            return this.appendMostSpecific(Arrays.asList(type));
        }
        
        public Builder appendMostSpecific(final Collection<? extends Class<?>> types) {
            final List<ClassLoader> classLoaders = new ArrayList<ClassLoader>(types.size());
            for (final Class<?> type : types) {
                classLoaders.add(type.getClassLoader());
            }
            return this.appendMostSpecific(classLoaders);
        }
        
        public Builder appendMostSpecific(final ClassLoader... classLoader) {
            return this.appendMostSpecific(Arrays.asList(classLoader));
        }
        
        public Builder appendMostSpecific(final List<? extends ClassLoader> classLoaders) {
            final List<ClassLoader> filtered = new ArrayList<ClassLoader>(this.classLoaders.size() + classLoaders.size());
            filtered.addAll(this.classLoaders);
        Label_0042:
            for (final ClassLoader classLoader : classLoaders) {
                if (classLoader == null) {
                    continue;
                }
                ClassLoader candidate = classLoader;
                do {
                    final Iterator<ClassLoader> iterator = filtered.iterator();
                    while (iterator.hasNext()) {
                        final ClassLoader previous = iterator.next();
                        if (previous.equals(candidate)) {
                            iterator.remove();
                        }
                    }
                } while ((candidate = candidate.getParent()) != null);
                final Iterator<ClassLoader> iterator3 = filtered.iterator();
            Label_0143:
                while (iterator3.hasNext()) {
                    ClassLoader previous = iterator3.next();
                    while (!previous.equals(classLoader)) {
                        if ((previous = previous.getParent()) == null) {
                            continue Label_0143;
                        }
                    }
                    continue Label_0042;
                }
                filtered.add(classLoader);
            }
            return new Builder(filtered, this.sealed);
        }
        
        public Builder filter(final ElementMatcher<? super ClassLoader> matcher) {
            final List<ClassLoader> classLoaders = new ArrayList<ClassLoader>(this.classLoaders.size());
            for (final ClassLoader classLoader : this.classLoaders) {
                if (matcher.matches(classLoader)) {
                    classLoaders.add(classLoader);
                }
            }
            return new Builder(classLoaders, this.sealed);
        }
        
        public ClassLoader build() {
            return (this.classLoaders.size() == 1) ? this.classLoaders.get(0) : this.doBuild(ClassLoadingStrategy.BOOTSTRAP_LOADER);
        }
        
        public ClassLoader build(final ClassLoader parent) {
            return (this.classLoaders.isEmpty() || (this.classLoaders.size() == 1 && this.classLoaders.contains(parent))) ? parent : this.filter(ElementMatchers.not(ElementMatchers.is(parent))).doBuild(parent);
        }
        
        @SuppressFBWarnings(value = { "DP_CREATE_CLASSLOADER_INSIDE_DO_PRIVILEGED" }, justification = "Assuring privilege is explicit user responsibility.")
        private ClassLoader doBuild(@MaybeNull final ClassLoader parent) {
            return new MultipleParentClassLoader(parent, this.classLoaders, this.sealed);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.sealed == ((Builder)o).sealed && this.classLoaders.equals(((Builder)o).classLoaders));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + (this.sealed ? 1 : 0)) * 31 + this.classLoaders.hashCode();
        }
    }
}
