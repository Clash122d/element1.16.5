// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public final class NativeCall extends IdScriptableObject
{
    static final long serialVersionUID = -7471457301304454454L;
    private static final Object CALL_TAG;
    private static final int Id_constructor = 1;
    private static final int MAX_PROTOTYPE_ID = 1;
    NativeFunction function;
    Object[] originalArgs;
    boolean isStrict;
    private Arguments arguments;
    transient NativeCall parentActivationCall;
    
    static {
        CALL_TAG = "Call";
    }
    
    static void init(final Scriptable scope, final boolean sealed) {
        final NativeCall obj = new NativeCall();
        obj.exportAsJSClass(1, scope, sealed);
    }
    
    NativeCall() {
    }
    
    NativeCall(final NativeFunction function, final Scriptable scope, final Object[] args, final boolean isArrow, final boolean isStrict) {
        this.function = function;
        this.setParentScope(scope);
        this.originalArgs = ((args == null) ? ScriptRuntime.emptyArgs : args);
        this.isStrict = isStrict;
        final int paramAndVarCount = function.getParamAndVarCount();
        final int paramCount = function.getParamCount();
        if (paramAndVarCount != 0) {
            for (int i = 0; i < paramCount; ++i) {
                final String name = function.getParamOrVarName(i);
                final Object val = (i < args.length) ? args[i] : Undefined.instance;
                this.defineProperty(name, val, 4);
            }
        }
        if (!super.has("arguments", this) && !isArrow) {
            this.defineProperty("arguments", this.arguments = new Arguments(this), 4);
        }
        if (paramAndVarCount != 0) {
            for (int i = paramCount; i < paramAndVarCount; ++i) {
                final String name = function.getParamOrVarName(i);
                if (!super.has(name, this)) {
                    if (function.getParamOrVarConst(i)) {
                        this.defineProperty(name, Undefined.instance, 13);
                    }
                    else {
                        this.defineProperty(name, Undefined.instance, 4);
                    }
                }
            }
        }
    }
    
    @Override
    public String getClassName() {
        return "Call";
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        return s.equals("constructor") ? 1 : 0;
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        if (id == 1) {
            final int arity = 1;
            final String s = "constructor";
            this.initPrototypeMethod(NativeCall.CALL_TAG, id, s, arity);
            return;
        }
        throw new IllegalArgumentException(String.valueOf(id));
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag(NativeCall.CALL_TAG)) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int id = f.methodId();
        if (id != 1) {
            throw new IllegalArgumentException(String.valueOf(id));
        }
        if (thisObj != null) {
            throw Context.reportRuntimeError1("msg.only.from.new", "Call");
        }
        ScriptRuntime.checkDeprecated(cx, "Call");
        final NativeCall result = new NativeCall();
        result.setPrototype(ScriptableObject.getObjectPrototype(scope));
        return result;
    }
    
    public void defineAttributesForArguments() {
        if (this.arguments != null) {
            this.arguments.defineAttributesForStrictMode();
        }
    }
}
