// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.scripting;

import com.google.common.base.Throwables;
import javax.script.ScriptException;
import javax.script.CompiledScript;
import javax.script.Invocable;
import javax.script.ScriptEngine;
import javax.script.Bindings;

public class SimpleScript implements Script
{
    private final Bindings bindings;
    private final ScriptEngine engine;
    private final Invocable invocable;
    private final Object root;
    
    public SimpleScript(final CompiledScript src, final ContextProvider[] providers) throws ScriptException {
        this.engine = src.getEngine();
        this.invocable = (Invocable)this.engine;
        this.bindings = this.engine.createBindings();
        for (final ContextProvider provider : providers) {
            provider.provide(this);
        }
        this.root = src.eval(this.bindings);
    }
    
    @Override
    public <T> T convertToInterface(final Object obj, final Class<T> expected) {
        if (obj == null || expected == null) {
            throw new IllegalArgumentException("arguments should not be null");
        }
        if (expected.isAssignableFrom(obj.getClass())) {
            return expected.cast(obj);
        }
        synchronized (this.engine) {
            final Bindings old = this.engine.getBindings(100);
            this.engine.setBindings(this.bindings, 100);
            final T t = this.invocable.getInterface(expected);
            this.engine.setBindings(old, 100);
            return t;
        }
    }
    
    @Override
    public Object getAttribute(final String name) {
        if (name == null) {
            throw new IllegalArgumentException("name should not be null");
        }
        return this.bindings.get(name);
    }
    
    @Override
    public Object invoke(final Object instance, final String name, final Object... args) {
        if (instance == null || name == null) {
            throw new IllegalArgumentException("instance and method name should not be null");
        }
        try {
            synchronized (this.engine) {
                final Bindings old = this.engine.getBindings(100);
                this.engine.setBindings(this.bindings, 100);
                final Object ret = this.invocable.invokeMethod(instance, name, args);
                this.engine.setBindings(old, 100);
                return ret;
            }
        }
        catch (final ScriptException e) {
            Throwables.getRootCause((Throwable)e).printStackTrace();
        }
        catch (final NoSuchMethodException e2) {
            throw new RuntimeException(e2);
        }
        return null;
    }
    
    @Override
    public Object invoke(final String name, final Object... args) {
        if (name == null) {
            throw new IllegalArgumentException("name should not be null");
        }
        try {
            synchronized (this.engine) {
                final Bindings old = this.engine.getBindings(100);
                this.engine.setBindings(this.bindings, 100);
                final Object ret = this.invocable.invokeFunction(name, args);
                this.engine.setBindings(old, 100);
                return ret;
            }
        }
        catch (final ScriptException e) {
            Throwables.getRootCause((Throwable)e).printStackTrace();
        }
        catch (final NoSuchMethodException e2) {
            throw new RuntimeException(e2);
        }
        return null;
    }
    
    @Override
    public void setAttribute(final String name, final Object value) {
        if (name == null || value == null) {
            throw new IllegalArgumentException("arguments should not be null");
        }
        this.bindings.put(name, value);
    }
}
