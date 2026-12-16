// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.lang.reflect.Array;

public class NativeJavaArray extends NativeJavaObject
{
    static final long serialVersionUID = -924022554283675333L;
    Object array;
    int length;
    Class<?> cls;
    
    @Override
    public String getClassName() {
        return "JavaArray";
    }
    
    public static NativeJavaArray wrap(final Scriptable scope, final Object array) {
        return new NativeJavaArray(scope, array);
    }
    
    @Override
    public Object unwrap() {
        return this.array;
    }
    
    public NativeJavaArray(final Scriptable scope, final Object array) {
        super(scope, null, ScriptRuntime.ObjectClass);
        final Class<?> cl = array.getClass();
        if (!cl.isArray()) {
            throw new RuntimeException("Array expected");
        }
        this.array = array;
        this.length = Array.getLength(array);
        this.cls = cl.getComponentType();
    }
    
    @Override
    public boolean has(final String id, final Scriptable start) {
        return id.equals("length") || super.has(id, start);
    }
    
    @Override
    public boolean has(final int index, final Scriptable start) {
        return index >= 0 && index < this.length;
    }
    
    @Override
    public Object get(final String id, final Scriptable start) {
        if (id.equals("length")) {
            return this.length;
        }
        final Object result = super.get(id, start);
        if (result == NativeJavaArray.NOT_FOUND && !ScriptableObject.hasProperty(this.getPrototype(), id)) {
            throw Context.reportRuntimeError2("msg.java.member.not.found", this.array.getClass().getName(), id);
        }
        return result;
    }
    
    @Override
    public Object get(final int index, final Scriptable start) {
        if (index >= 0 && index < this.length) {
            final Context cx = Context.getContext();
            final Object obj = Array.get(this.array, index);
            return cx.getWrapFactory().wrap(cx, this, obj, this.cls);
        }
        return Undefined.instance;
    }
    
    @Override
    public void put(final String id, final Scriptable start, final Object value) {
        if (!id.equals("length")) {
            throw Context.reportRuntimeError1("msg.java.array.member.not.found", id);
        }
    }
    
    @Override
    public void put(final int index, final Scriptable start, final Object value) {
        if (index >= 0 && index < this.length) {
            Array.set(this.array, index, Context.jsToJava(value, this.cls));
            return;
        }
        throw Context.reportRuntimeError2("msg.java.array.index.out.of.bounds", String.valueOf(index), String.valueOf(this.length - 1));
    }
    
    @Override
    public Object getDefaultValue(final Class<?> hint) {
        if (hint == null || hint == ScriptRuntime.StringClass) {
            return this.array.toString();
        }
        if (hint == ScriptRuntime.BooleanClass) {
            return Boolean.TRUE;
        }
        if (hint == ScriptRuntime.NumberClass) {
            return ScriptRuntime.NaNobj;
        }
        return this;
    }
    
    @Override
    public Object[] getIds() {
        final Object[] result = new Object[this.length];
        int i = this.length;
        while (--i >= 0) {
            result[i] = i;
        }
        return result;
    }
    
    @Override
    public boolean hasInstance(final Scriptable value) {
        if (!(value instanceof Wrapper)) {
            return false;
        }
        final Object instance = ((Wrapper)value).unwrap();
        return this.cls.isInstance(instance);
    }
    
    @Override
    public Scriptable getPrototype() {
        if (this.prototype == null) {
            this.prototype = ScriptableObject.getArrayPrototype(this.getParentScope());
        }
        return this.prototype;
    }
}
