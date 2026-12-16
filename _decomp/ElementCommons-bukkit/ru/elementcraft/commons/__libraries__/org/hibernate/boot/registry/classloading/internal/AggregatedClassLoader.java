// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ExceptionHelper;
import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class AggregatedClassLoader extends ClassLoader
{
    private final ClassLoader[] individualClassLoaders;
    private final TcclLookupPrecedence tcclLookupPrecedence;
    
    public AggregatedClassLoader(final LinkedHashSet<ClassLoader> orderedClassLoaderSet, final TcclLookupPrecedence precedence) {
        super(null);
        this.individualClassLoaders = orderedClassLoaderSet.toArray(new ClassLoader[orderedClassLoaderSet.size()]);
        this.tcclLookupPrecedence = precedence;
    }
    
    Iterator<ClassLoader> newClassLoaderIterator() {
        final ClassLoader threadClassLoader = locateTCCL();
        if (this.tcclLookupPrecedence == TcclLookupPrecedence.NEVER || threadClassLoader == null) {
            return this.newTcclNeverIterator();
        }
        if (this.tcclLookupPrecedence == TcclLookupPrecedence.AFTER) {
            return this.newTcclAfterIterator(threadClassLoader);
        }
        if (this.tcclLookupPrecedence == TcclLookupPrecedence.BEFORE) {
            return this.newTcclBeforeIterator(threadClassLoader);
        }
        throw new RuntimeException("Unknown precedence: " + this.tcclLookupPrecedence);
    }
    
    private Iterator<ClassLoader> newTcclBeforeIterator(final ClassLoader threadContextClassLoader) {
        final ClassLoader systemClassLoader = locateSystemClassLoader();
        return new Iterator<ClassLoader>() {
            private int currentIndex = 0;
            private boolean tcCLReturned = false;
            private boolean sysCLReturned = false;
            
            @Override
            public boolean hasNext() {
                return !this.tcCLReturned || this.currentIndex < AggregatedClassLoader.this.individualClassLoaders.length || (!this.sysCLReturned && systemClassLoader != null);
            }
            
            @Override
            public ClassLoader next() {
                if (!this.tcCLReturned) {
                    this.tcCLReturned = true;
                    return threadContextClassLoader;
                }
                if (this.currentIndex < AggregatedClassLoader.this.individualClassLoaders.length) {
                    ++this.currentIndex;
                    return AggregatedClassLoader.this.individualClassLoaders[this.currentIndex - 1];
                }
                if (!this.sysCLReturned && systemClassLoader != null) {
                    this.sysCLReturned = true;
                    return systemClassLoader;
                }
                throw new IllegalStateException("No more item");
            }
        };
    }
    
    private Iterator<ClassLoader> newTcclAfterIterator(final ClassLoader threadContextClassLoader) {
        final ClassLoader systemClassLoader = locateSystemClassLoader();
        return new Iterator<ClassLoader>() {
            private int currentIndex = 0;
            private boolean tcCLReturned = false;
            private boolean sysCLReturned = false;
            
            @Override
            public boolean hasNext() {
                return this.currentIndex < AggregatedClassLoader.this.individualClassLoaders.length || !this.tcCLReturned || (!this.sysCLReturned && systemClassLoader != null);
            }
            
            @Override
            public ClassLoader next() {
                if (this.currentIndex < AggregatedClassLoader.this.individualClassLoaders.length) {
                    ++this.currentIndex;
                    return AggregatedClassLoader.this.individualClassLoaders[this.currentIndex - 1];
                }
                if (!this.tcCLReturned) {
                    this.tcCLReturned = true;
                    return threadContextClassLoader;
                }
                if (!this.sysCLReturned && systemClassLoader != null) {
                    this.sysCLReturned = true;
                    return systemClassLoader;
                }
                throw new IllegalStateException("No more item");
            }
        };
    }
    
    private Iterator<ClassLoader> newTcclNeverIterator() {
        final ClassLoader systemClassLoader = locateSystemClassLoader();
        return new Iterator<ClassLoader>() {
            private int currentIndex = 0;
            private boolean sysCLReturned = false;
            
            @Override
            public boolean hasNext() {
                return this.currentIndex < AggregatedClassLoader.this.individualClassLoaders.length || (!this.sysCLReturned && systemClassLoader != null);
            }
            
            @Override
            public ClassLoader next() {
                if (this.currentIndex < AggregatedClassLoader.this.individualClassLoaders.length) {
                    ++this.currentIndex;
                    return AggregatedClassLoader.this.individualClassLoaders[this.currentIndex - 1];
                }
                if (!this.sysCLReturned && systemClassLoader != null) {
                    this.sysCLReturned = true;
                    return systemClassLoader;
                }
                throw new IllegalStateException("No more item");
            }
        };
    }
    
    @Override
    public Enumeration<URL> getResources(final String name) throws IOException {
        final LinkedHashSet<URL> resourceUrls = new LinkedHashSet<URL>();
        final Iterator<ClassLoader> clIterator = this.newClassLoaderIterator();
        while (clIterator.hasNext()) {
            final ClassLoader classLoader = clIterator.next();
            final Enumeration<URL> urls = classLoader.getResources(name);
            while (urls.hasMoreElements()) {
                resourceUrls.add(urls.nextElement());
            }
        }
        return new Enumeration<URL>() {
            final Iterator<URL> resourceUrlIterator = resourceUrls.iterator();
            
            @Override
            public boolean hasMoreElements() {
                return this.resourceUrlIterator.hasNext();
            }
            
            @Override
            public URL nextElement() {
                return this.resourceUrlIterator.next();
            }
        };
    }
    
    @Override
    protected URL findResource(final String name) {
        final Iterator<ClassLoader> clIterator = this.newClassLoaderIterator();
        while (clIterator.hasNext()) {
            final ClassLoader classLoader = clIterator.next();
            final URL resource = classLoader.getResource(name);
            if (resource != null) {
                return resource;
            }
        }
        return super.findResource(name);
    }
    
    @Override
    protected Class<?> findClass(final String name) throws ClassNotFoundException {
        final Iterator<ClassLoader> clIterator = this.newClassLoaderIterator();
        Throwable t = null;
        while (clIterator.hasNext()) {
            final ClassLoader classLoader = clIterator.next();
            try {
                return classLoader.loadClass(name);
            }
            catch (final Exception ex) {
                ExceptionHelper.combine((t == null) ? (t = new Throwable()) : t, ex);
            }
            catch (final LinkageError le) {
                ExceptionHelper.combine((t == null) ? (t = new Throwable()) : t, le);
            }
        }
        throw new ClassNotFoundException("Could not load requested class : " + name, (t != null && t.getSuppressed().length > 0) ? t : null);
    }
    
    private static ClassLoader locateSystemClassLoader() {
        try {
            return ClassLoader.getSystemClassLoader();
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    private static ClassLoader locateTCCL() {
        try {
            return Thread.currentThread().getContextClassLoader();
        }
        catch (final Exception e) {
            return null;
        }
    }
}
