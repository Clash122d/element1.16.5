// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class WrapFactory
{
    private boolean javaPrimitiveWrap;
    
    public WrapFactory() {
        this.javaPrimitiveWrap = true;
    }
    
    public Object wrap(final Context cx, final Scriptable scope, final Object obj, final Class<?> staticType) {
        if (obj == null || obj == Undefined.instance || obj instanceof Scriptable) {
            return obj;
        }
        if (staticType != null && staticType.isPrimitive()) {
            if (staticType == Void.TYPE) {
                return Undefined.instance;
            }
            if (staticType == Character.TYPE) {
                return obj;
            }
            return obj;
        }
        else {
            if (!this.isJavaPrimitiveWrap()) {
                if (obj instanceof String || obj instanceof Number || obj instanceof Boolean) {
                    return obj;
                }
                if (obj instanceof Character) {
                    return String.valueOf((char)obj);
                }
            }
            final Class<?> cls = obj.getClass();
            if (cls.isArray()) {
                return NativeJavaArray.wrap(scope, obj);
            }
            return this.wrapAsJavaObject(cx, scope, obj, staticType);
        }
    }
    
    public Scriptable wrapNewObject(final Context cx, final Scriptable scope, final Object obj) {
        if (obj instanceof Scriptable) {
            return (Scriptable)obj;
        }
        final Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            return NativeJavaArray.wrap(scope, obj);
        }
        return this.wrapAsJavaObject(cx, scope, obj, null);
    }
    
    public Scriptable wrapAsJavaObject(final Context cx, final Scriptable scope, final Object javaObject, final Class<?> staticType) {
        return new NativeJavaObject(scope, javaObject, staticType);
    }
    
    public Scriptable wrapJavaClass(final Context cx, final Scriptable scope, final Class<?> javaClass) {
        return new NativeJavaClass(scope, javaClass);
    }
    
    public final boolean isJavaPrimitiveWrap() {
        return this.javaPrimitiveWrap;
    }
    
    public final void setJavaPrimitiveWrap(final boolean value) {
        final Context cx = Context.getCurrentContext();
        if (cx != null && cx.isSealed()) {
            Context.onSealedMutation();
        }
        this.javaPrimitiveWrap = value;
    }
}
