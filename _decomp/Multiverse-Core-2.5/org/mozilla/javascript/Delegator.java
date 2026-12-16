// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class Delegator implements Function
{
    protected Scriptable obj;
    
    public Delegator() {
        this.obj = null;
    }
    
    public Delegator(final Scriptable obj) {
        this.obj = null;
        this.obj = obj;
    }
    
    protected Delegator newInstance() {
        try {
            return (Delegator)this.getClass().newInstance();
        }
        catch (final Exception ex) {
            throw Context.throwAsScriptRuntimeEx(ex);
        }
    }
    
    public Scriptable getDelegee() {
        return this.obj;
    }
    
    public void setDelegee(final Scriptable obj) {
        this.obj = obj;
    }
    
    @Override
    public String getClassName() {
        return this.obj.getClassName();
    }
    
    @Override
    public Object get(final String name, final Scriptable start) {
        return this.obj.get(name, start);
    }
    
    @Override
    public Object get(final int index, final Scriptable start) {
        return this.obj.get(index, start);
    }
    
    @Override
    public boolean has(final String name, final Scriptable start) {
        return this.obj.has(name, start);
    }
    
    @Override
    public boolean has(final int index, final Scriptable start) {
        return this.obj.has(index, start);
    }
    
    @Override
    public void put(final String name, final Scriptable start, final Object value) {
        this.obj.put(name, start, value);
    }
    
    @Override
    public void put(final int index, final Scriptable start, final Object value) {
        this.obj.put(index, start, value);
    }
    
    @Override
    public void delete(final String name) {
        this.obj.delete(name);
    }
    
    @Override
    public void delete(final int index) {
        this.obj.delete(index);
    }
    
    @Override
    public Scriptable getPrototype() {
        return this.obj.getPrototype();
    }
    
    @Override
    public void setPrototype(final Scriptable prototype) {
        this.obj.setPrototype(prototype);
    }
    
    @Override
    public Scriptable getParentScope() {
        return this.obj.getParentScope();
    }
    
    @Override
    public void setParentScope(final Scriptable parent) {
        this.obj.setParentScope(parent);
    }
    
    @Override
    public Object[] getIds() {
        return this.obj.getIds();
    }
    
    @Override
    public Object getDefaultValue(final Class<?> hint) {
        return (hint == null || hint == ScriptRuntime.ScriptableClass || hint == ScriptRuntime.FunctionClass) ? this : this.obj.getDefaultValue(hint);
    }
    
    @Override
    public boolean hasInstance(final Scriptable instance) {
        return this.obj.hasInstance(instance);
    }
    
    @Override
    public Object call(final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        return ((Function)this.obj).call(cx, scope, thisObj, args);
    }
    
    @Override
    public Scriptable construct(final Context cx, final Scriptable scope, final Object[] args) {
        if (this.obj == null) {
            final Delegator n = this.newInstance();
            Scriptable delegee;
            if (args.length == 0) {
                delegee = new NativeObject();
            }
            else {
                delegee = ScriptRuntime.toObject(cx, scope, args[0]);
            }
            n.setDelegee(delegee);
            return n;
        }
        return ((Function)this.obj).construct(cx, scope, args);
    }
}
