// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.util.EnumMap;

public class TopLevel extends IdScriptableObject
{
    static final long serialVersionUID = -4648046356662472260L;
    private EnumMap<Builtins, BaseFunction> ctors;
    private EnumMap<NativeErrors, BaseFunction> errors;
    
    @Override
    public String getClassName() {
        return "global";
    }
    
    public void cacheBuiltins() {
        this.ctors = new EnumMap<Builtins, BaseFunction>(Builtins.class);
        Builtins[] values;
        for (int length = (values = Builtins.values()).length, i = 0; i < length; ++i) {
            final Builtins builtin = values[i];
            final Object value = ScriptableObject.getProperty(this, builtin.name());
            if (value instanceof BaseFunction) {
                this.ctors.put(builtin, (BaseFunction)value);
            }
        }
        this.errors = new EnumMap<NativeErrors, BaseFunction>(NativeErrors.class);
        NativeErrors[] values2;
        for (int length2 = (values2 = NativeErrors.values()).length, j = 0; j < length2; ++j) {
            final NativeErrors error = values2[j];
            final Object value = ScriptableObject.getProperty(this, error.name());
            if (value instanceof BaseFunction) {
                this.errors.put(error, (BaseFunction)value);
            }
        }
    }
    
    public static Function getBuiltinCtor(final Context cx, final Scriptable scope, final Builtins type) {
        assert scope.getParentScope() == null;
        if (scope instanceof TopLevel) {
            final Function result = ((TopLevel)scope).getBuiltinCtor(type);
            if (result != null) {
                return result;
            }
        }
        return ScriptRuntime.getExistingCtor(cx, scope, type.name());
    }
    
    static Function getNativeErrorCtor(final Context cx, final Scriptable scope, final NativeErrors type) {
        assert scope.getParentScope() == null;
        if (scope instanceof TopLevel) {
            final Function result = ((TopLevel)scope).getNativeErrorCtor(type);
            if (result != null) {
                return result;
            }
        }
        return ScriptRuntime.getExistingCtor(cx, scope, type.name());
    }
    
    public static Scriptable getBuiltinPrototype(final Scriptable scope, final Builtins type) {
        assert scope.getParentScope() == null;
        if (scope instanceof TopLevel) {
            final Scriptable result = ((TopLevel)scope).getBuiltinPrototype(type);
            if (result != null) {
                return result;
            }
        }
        return ScriptableObject.getClassPrototype(scope, type.name());
    }
    
    public BaseFunction getBuiltinCtor(final Builtins type) {
        return (this.ctors != null) ? this.ctors.get(type) : null;
    }
    
    BaseFunction getNativeErrorCtor(final NativeErrors type) {
        return (this.errors != null) ? this.errors.get(type) : null;
    }
    
    public Scriptable getBuiltinPrototype(final Builtins type) {
        final BaseFunction func = this.getBuiltinCtor(type);
        final Object proto = (func != null) ? func.getPrototypeProperty() : null;
        return (proto instanceof Scriptable) ? ((Scriptable)proto) : null;
    }
    
    public enum Builtins
    {
        Object("Object", 0), 
        Array("Array", 1), 
        Function("Function", 2), 
        String("String", 3), 
        Number("Number", 4), 
        Boolean("Boolean", 5), 
        RegExp("RegExp", 6), 
        Error("Error", 7);
        
        private Builtins(final String name, final int ordinal) {
        }
    }
    
    enum NativeErrors
    {
        Error("Error", 0), 
        EvalError("EvalError", 1), 
        RangeError("RangeError", 2), 
        ReferenceError("ReferenceError", 3), 
        SyntaxError("SyntaxError", 4), 
        TypeError("TypeError", 5), 
        URIError("URIError", 6), 
        InternalError("InternalError", 7), 
        JavaException("JavaException", 8);
        
        private NativeErrors(final String name, final int ordinal) {
        }
    }
}
