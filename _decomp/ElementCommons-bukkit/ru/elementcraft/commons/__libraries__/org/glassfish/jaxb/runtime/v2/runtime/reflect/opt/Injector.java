// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import java.security.PrivilegedActionException;
import java.security.ProtectionDomain;
import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.WeakHashMap;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;
import java.util.HashMap;
import java.util.Arrays;
import java.util.logging.Level;
import java.lang.reflect.Method;
import java.util.logging.Logger;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

final class Injector
{
    private static final ReentrantReadWriteLock irwl;
    private static final Lock ir;
    private static final Lock iw;
    private static final Map<ClassLoader, WeakReference<Injector>> injectors;
    private static final Logger logger;
    private final Map<String, Class> classes;
    private final ReentrantReadWriteLock rwl;
    private final Lock r;
    private final Lock w;
    private final ClassLoader parent;
    private final boolean loadable;
    private static Method defineClass;
    private static Method resolveClass;
    private static Method findLoadedClass;
    private static Object U;
    
    static Class inject(final ClassLoader cl, final String className, final byte[] image) {
        final Injector injector = get(cl);
        if (injector != null) {
            return injector.inject(className, image);
        }
        return null;
    }
    
    static Class find(final ClassLoader cl, final String className) {
        final Injector injector = get(cl);
        if (injector != null) {
            return injector.find(className);
        }
        return null;
    }
    
    private static Injector get(final ClassLoader cl) {
        Injector injector = null;
        Injector.ir.lock();
        WeakReference<Injector> wr;
        try {
            wr = Injector.injectors.get(cl);
        }
        finally {
            Injector.ir.unlock();
        }
        if (wr != null) {
            injector = wr.get();
        }
        if (injector == null) {
            try {
                wr = new WeakReference<Injector>(injector = new Injector(cl));
                Injector.iw.lock();
                try {
                    if (!Injector.injectors.containsKey(cl)) {
                        Injector.injectors.put(cl, wr);
                    }
                }
                finally {
                    Injector.iw.unlock();
                }
            }
            catch (final SecurityException e) {
                Injector.logger.log(Level.FINE, "Unable to set up a back-door for the injector", e);
                return null;
            }
        }
        return injector;
    }
    
    private static Class classForNames(final String... names) throws ClassNotFoundException {
        final int length = names.length;
        int i = 0;
        while (i < length) {
            final String name = names[i];
            try {
                return Class.forName(name);
            }
            catch (final ClassNotFoundException ex) {
                ++i;
                continue;
            }
            break;
        }
        throw new ClassNotFoundException(String.format("No class found for supplied FQDNs %s", Arrays.toString(names)));
    }
    
    private static Method getMethod(final Class<?> c, final String methodname, final Class<?>... params) {
        try {
            final Method m = c.getDeclaredMethod(methodname, params);
            m.setAccessible(true);
            return m;
        }
        catch (final NoSuchMethodException e) {
            throw new NoSuchMethodError(e.getMessage());
        }
    }
    
    private Injector(final ClassLoader parent) {
        this.classes = new HashMap<String, Class>();
        this.rwl = new ReentrantReadWriteLock();
        this.r = this.rwl.readLock();
        this.w = this.rwl.writeLock();
        this.parent = parent;
        assert parent != null;
        boolean loadableCheck = false;
        try {
            loadableCheck = (parent.loadClass(Accessor.class.getName()) == Accessor.class);
        }
        catch (final ClassNotFoundException ex) {}
        this.loadable = loadableCheck;
    }
    
    private Class inject(final String className, final byte[] image) {
        if (!this.loadable) {
            return null;
        }
        boolean wlocked = false;
        boolean rlocked = false;
        try {
            this.r.lock();
            rlocked = true;
            Class c = this.classes.get(className);
            this.r.unlock();
            rlocked = false;
            if (c == null && Injector.findLoadedClass != null) {
                try {
                    c = (Class)Injector.findLoadedClass.invoke(this.parent, className.replace('/', '.'));
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    Injector.logger.log(Level.FINE, "Unable to find " + className, (Throwable)e);
                }
                catch (final InvocationTargetException e2) {
                    final Throwable t = e2.getTargetException();
                    Injector.logger.log(Level.FINE, "Unable to find " + className, t);
                }
                if (c != null) {
                    this.w.lock();
                    wlocked = true;
                    this.classes.put(className, c);
                    this.w.unlock();
                    wlocked = false;
                    return c;
                }
            }
            if (c == null) {
                this.r.lock();
                rlocked = true;
                c = this.classes.get(className);
                this.r.unlock();
                rlocked = false;
                if (c == null) {
                    try {
                        if (Injector.resolveClass != null) {
                            c = (Class)Injector.defineClass.invoke(this.parent, className.replace('/', '.'), image, 0, image.length);
                            Injector.resolveClass.invoke(this.parent, c);
                        }
                        else {
                            c = (Class)Injector.defineClass.invoke(Injector.U, className.replace('/', '.'), image, 0, image.length, this.parent, Injector.class.getProtectionDomain());
                        }
                    }
                    catch (final IllegalAccessException | LinkageError | SecurityException e3) {
                        Injector.logger.log(Level.FINE, "Unable to inject " + className, e3);
                        return null;
                    }
                    catch (final InvocationTargetException e2) {
                        final Throwable t = e2.getTargetException();
                        if (t instanceof LinkageError) {
                            Injector.logger.log(Level.FINE, "duplicate class definition bug occured? Please report this : " + className, t);
                        }
                        else {
                            Injector.logger.log(Level.FINE, "Unable to inject " + className, t);
                        }
                        return null;
                    }
                    this.w.lock();
                    wlocked = true;
                    if (!this.classes.containsKey(className)) {
                        this.classes.put(className, c);
                    }
                    this.w.unlock();
                    wlocked = false;
                }
            }
            return c;
        }
        finally {
            if (rlocked) {
                this.r.unlock();
            }
            if (wlocked) {
                this.w.unlock();
            }
        }
    }
    
    private Class find(final String className) {
        this.r.lock();
        try {
            return this.classes.get(className);
        }
        finally {
            this.r.unlock();
        }
    }
    
    static {
        irwl = new ReentrantReadWriteLock();
        ir = Injector.irwl.readLock();
        iw = Injector.irwl.writeLock();
        injectors = new WeakHashMap<ClassLoader, WeakReference<Injector>>();
        logger = Logger.getLogger(Injector.class.getName());
        try {
            final Method[] m = AccessController.doPrivileged((PrivilegedAction<Method[]>)new PrivilegedAction<Method[]>() {
                @Override
                public Method[] run() {
                    return new Method[] { Injector.getMethod(ClassLoader.class, "defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE), Injector.getMethod(ClassLoader.class, "resolveClass", Class.class), Injector.getMethod(ClassLoader.class, "findLoadedClass", String.class) };
                }
            });
            Injector.defineClass = m[0];
            Injector.resolveClass = m[1];
            Injector.findLoadedClass = m[2];
        }
        catch (final Throwable t) {
            try {
                Injector.U = AccessController.doPrivileged((PrivilegedExceptionAction<Object>)new PrivilegedExceptionAction() {
                    @Override
                    public Object run() throws Exception {
                        final Class u = Injector.classForNames("sun.misc.Unsafe", "jdk.internal.misc.Unsafe");
                        final Field theUnsafe = u.getDeclaredField("theUnsafe");
                        theUnsafe.setAccessible(true);
                        return theUnsafe.get(null);
                    }
                });
                Injector.defineClass = AccessController.doPrivileged((PrivilegedExceptionAction<Method>)new PrivilegedExceptionAction<Method>() {
                    @Override
                    public Method run() throws Exception {
                        try {
                            return Injector.U.getClass().getMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ClassLoader.class, ProtectionDomain.class);
                        }
                        catch (final NoSuchMethodException | SecurityException ex) {
                            throw ex;
                        }
                    }
                });
            }
            catch (final SecurityException | PrivilegedActionException ex) {
                Logger.getLogger(Injector.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
