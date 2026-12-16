// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class BoundFunction extends BaseFunction
{
    static final long serialVersionUID = 2118137342826470729L;
    private final Callable targetFunction;
    private final Scriptable boundThis;
    private final Object[] boundArgs;
    private final int length;
    
    public BoundFunction(final Context cx, final Scriptable scope, final Callable targetFunction, final Scriptable boundThis, final Object[] boundArgs) {
        this.targetFunction = targetFunction;
        this.boundThis = boundThis;
        this.boundArgs = boundArgs;
        if (targetFunction instanceof BaseFunction) {
            this.length = Math.max(0, ((BaseFunction)targetFunction).getLength() - boundArgs.length);
        }
        else {
            this.length = 0;
        }
        ScriptRuntime.setFunctionProtoAndParent(this, scope);
        final Function thrower = ScriptRuntime.typeErrorThrower(cx);
        final NativeObject throwing = new NativeObject();
        throwing.put("get", throwing, thrower);
        throwing.put("set", throwing, thrower);
        throwing.put("enumerable", throwing, false);
        throwing.put("configurable", throwing, false);
        throwing.preventExtensions();
        this.defineOwnProperty(cx, "caller", throwing, false);
        this.defineOwnProperty(cx, "arguments", throwing, false);
    }
    
    @Override
    public Object call(final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] extraArgs) {
        final Scriptable callThis = (this.boundThis != null) ? this.boundThis : ScriptRuntime.getTopCallScope(cx);
        return this.targetFunction.call(cx, scope, callThis, this.concat(this.boundArgs, extraArgs));
    }
    
    @Override
    public Scriptable construct(final Context cx, final Scriptable scope, final Object[] extraArgs) {
        if (this.targetFunction instanceof Function) {
            return ((Function)this.targetFunction).construct(cx, scope, this.concat(this.boundArgs, extraArgs));
        }
        throw ScriptRuntime.typeError0("msg.not.ctor");
    }
    
    @Override
    public boolean hasInstance(final Scriptable instance) {
        if (this.targetFunction instanceof Function) {
            return ((Function)this.targetFunction).hasInstance(instance);
        }
        throw ScriptRuntime.typeError0("msg.not.ctor");
    }
    
    @Override
    public int getLength() {
        return this.length;
    }
    
    private Object[] concat(final Object[] first, final Object[] second) {
        final Object[] args = new Object[first.length + second.length];
        System.arraycopy(first, 0, args, 0, first.length);
        System.arraycopy(second, 0, args, first.length, second.length);
        return args;
    }
}
