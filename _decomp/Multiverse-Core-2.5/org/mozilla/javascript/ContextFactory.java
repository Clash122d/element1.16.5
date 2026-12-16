// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.security.AccessController;
import java.security.PrivilegedAction;
import org.mozilla.javascript.xml.XMLLib;

public class ContextFactory
{
    private static volatile boolean hasCustomGlobal;
    private static ContextFactory global;
    private volatile boolean sealed;
    private final Object listenersLock;
    private volatile Object listeners;
    private boolean disabledListening;
    private ClassLoader applicationClassLoader;
    
    static {
        ContextFactory.global = new ContextFactory();
    }
    
    public ContextFactory() {
        this.listenersLock = new Object();
    }
    
    public static ContextFactory getGlobal() {
        return ContextFactory.global;
    }
    
    public static boolean hasExplicitGlobal() {
        return ContextFactory.hasCustomGlobal;
    }
    
    public static synchronized void initGlobal(final ContextFactory factory) {
        if (factory == null) {
            throw new IllegalArgumentException();
        }
        if (ContextFactory.hasCustomGlobal) {
            throw new IllegalStateException();
        }
        ContextFactory.hasCustomGlobal = true;
        ContextFactory.global = factory;
    }
    
    public static synchronized GlobalSetter getGlobalSetter() {
        if (ContextFactory.hasCustomGlobal) {
            throw new IllegalStateException();
        }
        ContextFactory.hasCustomGlobal = true;
        class GlobalSetterImpl implements GlobalSetter
        {
            @Override
            public void setContextFactoryGlobal(final ContextFactory factory) {
                ContextFactory.access$0((factory == null) ? new ContextFactory() : factory);
            }
            
            @Override
            public ContextFactory getContextFactoryGlobal() {
                return ContextFactory.global;
            }
        }
        return new GlobalSetterImpl();
    }
    
    protected Context makeContext() {
        return new Context(this);
    }
    
    protected boolean hasFeature(final Context cx, final int featureIndex) {
        switch (featureIndex) {
            case 1: {
                final int version = cx.getLanguageVersion();
                return version == 100 || version == 110 || version == 120;
            }
            case 2: {
                return false;
            }
            case 3: {
                return true;
            }
            case 4: {
                final int version = cx.getLanguageVersion();
                return version == 120;
            }
            case 5: {
                return true;
            }
            case 6: {
                final int version = cx.getLanguageVersion();
                return version == 0 || version >= 160;
            }
            case 7: {
                return false;
            }
            case 8: {
                return false;
            }
            case 9: {
                return false;
            }
            case 10: {
                return false;
            }
            case 11: {
                return false;
            }
            case 12: {
                return false;
            }
            case 13: {
                return false;
            }
            case 14: {
                return true;
            }
            case 15: {
                return cx.getLanguageVersion() <= 170;
            }
            case 16: {
                return cx.getLanguageVersion() >= 200;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(featureIndex));
            }
        }
    }
    
    private boolean isDom3Present() {
        final Class<?> nodeClass = Kit.classOrNull("org.w3c.dom.Node");
        if (nodeClass == null) {
            return false;
        }
        try {
            nodeClass.getMethod("getUserData", String.class);
            return true;
        }
        catch (final NoSuchMethodException e) {
            return false;
        }
    }
    
    protected XMLLib.Factory getE4xImplementationFactory() {
        if (this.isDom3Present()) {
            return XMLLib.Factory.create("org.mozilla.javascript.xmlimpl.XMLLibImpl");
        }
        return null;
    }
    
    protected GeneratedClassLoader createClassLoader(final ClassLoader parent) {
        return AccessController.doPrivileged((PrivilegedAction<GeneratedClassLoader>)new PrivilegedAction<DefiningClassLoader>() {
            @Override
            public DefiningClassLoader run() {
                return new DefiningClassLoader(parent);
            }
        });
    }
    
    public final ClassLoader getApplicationClassLoader() {
        return this.applicationClassLoader;
    }
    
    public final void initApplicationClassLoader(final ClassLoader loader) {
        if (loader == null) {
            throw new IllegalArgumentException("loader is null");
        }
        if (!Kit.testIfCanLoadRhinoClasses(loader)) {
            throw new IllegalArgumentException("Loader can not resolve Rhino classes");
        }
        if (this.applicationClassLoader != null) {
            throw new IllegalStateException("applicationClassLoader can only be set once");
        }
        this.checkNotSealed();
        this.applicationClassLoader = loader;
    }
    
    protected Object doTopCall(final Callable callable, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        final Object result = callable.call(cx, scope, thisObj, args);
        return (result instanceof ConsString) ? result.toString() : result;
    }
    
    protected void observeInstructionCount(final Context cx, final int instructionCount) {
    }
    
    protected void onContextCreated(final Context cx) {
        final Object listeners = this.listeners;
        int i = 0;
        while (true) {
            final Listener l = (Listener)Kit.getListener(listeners, i);
            if (l == null) {
                break;
            }
            l.contextCreated(cx);
            ++i;
        }
    }
    
    protected void onContextReleased(final Context cx) {
        final Object listeners = this.listeners;
        int i = 0;
        while (true) {
            final Listener l = (Listener)Kit.getListener(listeners, i);
            if (l == null) {
                break;
            }
            l.contextReleased(cx);
            ++i;
        }
    }
    
    public final void addListener(final Listener listener) {
        this.checkNotSealed();
        synchronized (this.listenersLock) {
            if (this.disabledListening) {
                throw new IllegalStateException();
            }
            this.listeners = Kit.addListener(this.listeners, listener);
            monitorexit(this.listenersLock);
        }
    }
    
    public final void removeListener(final Listener listener) {
        this.checkNotSealed();
        synchronized (this.listenersLock) {
            if (this.disabledListening) {
                throw new IllegalStateException();
            }
            this.listeners = Kit.removeListener(this.listeners, listener);
            monitorexit(this.listenersLock);
        }
    }
    
    final void disableContextListening() {
        this.checkNotSealed();
        synchronized (this.listenersLock) {
            this.disabledListening = true;
            this.listeners = null;
            monitorexit(this.listenersLock);
        }
    }
    
    public final boolean isSealed() {
        return this.sealed;
    }
    
    public final void seal() {
        this.checkNotSealed();
        this.sealed = true;
    }
    
    protected final void checkNotSealed() {
        if (this.sealed) {
            throw new IllegalStateException();
        }
    }
    
    public final Object call(final ContextAction action) {
        return Context.call(this, action);
    }
    
    public Context enterContext() {
        return this.enterContext(null);
    }
    
    @Deprecated
    public final Context enter() {
        return this.enterContext(null);
    }
    
    @Deprecated
    public final void exit() {
        Context.exit();
    }
    
    public final Context enterContext(final Context cx) {
        return Context.enter(cx, this);
    }
    
    static /* synthetic */ void access$0(final ContextFactory global) {
        ContextFactory.global = global;
    }
    
    public interface GlobalSetter
    {
        void setContextFactoryGlobal(final ContextFactory p0);
        
        ContextFactory getContextFactoryGlobal();
    }
    
    public interface Listener
    {
        void contextCreated(final Context p0);
        
        void contextReleased(final Context p0);
    }
}
