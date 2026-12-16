// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public final class NativeGenerator extends IdScriptableObject
{
    private static final long serialVersionUID = 1645892441041347273L;
    private static final Object GENERATOR_TAG;
    public static final int GENERATOR_SEND = 0;
    public static final int GENERATOR_THROW = 1;
    public static final int GENERATOR_CLOSE = 2;
    private static final int Id_close = 1;
    private static final int Id_next = 2;
    private static final int Id_send = 3;
    private static final int Id_throw = 4;
    private static final int Id___iterator__ = 5;
    private static final int MAX_PROTOTYPE_ID = 5;
    private NativeFunction function;
    private Object savedState;
    private String lineSource;
    private int lineNumber;
    private boolean firstTime;
    private boolean locked;
    
    static {
        GENERATOR_TAG = "Generator";
    }
    
    static NativeGenerator init(final ScriptableObject scope, final boolean sealed) {
        final NativeGenerator prototype = new NativeGenerator();
        if (scope != null) {
            prototype.setParentScope(scope);
            prototype.setPrototype(ScriptableObject.getObjectPrototype(scope));
        }
        prototype.activatePrototypeMap(5);
        if (sealed) {
            prototype.sealObject();
        }
        if (scope != null) {
            scope.associateValue(NativeGenerator.GENERATOR_TAG, prototype);
        }
        return prototype;
    }
    
    private NativeGenerator() {
        this.firstTime = true;
    }
    
    public NativeGenerator(final Scriptable scope, final NativeFunction function, final Object savedState) {
        this.firstTime = true;
        this.function = function;
        this.savedState = savedState;
        final Scriptable top = ScriptableObject.getTopLevelScope(scope);
        this.setParentScope(top);
        final NativeGenerator prototype = (NativeGenerator)ScriptableObject.getTopScopeValue(top, NativeGenerator.GENERATOR_TAG);
        this.setPrototype(prototype);
    }
    
    @Override
    public String getClassName() {
        return "Generator";
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        int arity = 0;
        String s = null;
        switch (id) {
            case 1: {
                arity = 1;
                s = "close";
                break;
            }
            case 2: {
                arity = 1;
                s = "next";
                break;
            }
            case 3: {
                arity = 0;
                s = "send";
                break;
            }
            case 4: {
                arity = 0;
                s = "throw";
                break;
            }
            case 5: {
                arity = 1;
                s = "__iterator__";
                break;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
        this.initPrototypeMethod(NativeGenerator.GENERATOR_TAG, id, s, arity);
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag(NativeGenerator.GENERATOR_TAG)) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int id = f.methodId();
        if (!(thisObj instanceof NativeGenerator)) {
            throw IdScriptableObject.incompatibleCallError(f);
        }
        final NativeGenerator generator = (NativeGenerator)thisObj;
        switch (id) {
            case 1: {
                return generator.resume(cx, scope, 2, new GeneratorClosedException());
            }
            case 2: {
                generator.firstTime = false;
                return generator.resume(cx, scope, 0, Undefined.instance);
            }
            case 3: {
                final Object arg = (args.length > 0) ? args[0] : Undefined.instance;
                if (generator.firstTime && !arg.equals(Undefined.instance)) {
                    throw ScriptRuntime.typeError0("msg.send.newborn");
                }
                return generator.resume(cx, scope, 0, arg);
            }
            case 4: {
                return generator.resume(cx, scope, 1, (args.length > 0) ? args[0] : Undefined.instance);
            }
            case 5: {
                return thisObj;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
    }
    
    private Object resume(final Context cx, final Scriptable scope, final int operation, final Object value) {
        if (this.savedState == null) {
            if (operation == 2) {
                return Undefined.instance;
            }
            Object thrown;
            if (operation == 1) {
                thrown = value;
            }
            else {
                thrown = NativeIterator.getStopIterationObject(scope);
            }
            throw new JavaScriptException(thrown, this.lineSource, this.lineNumber);
        }
        else {
            try {
                synchronized (this) {
                    if (this.locked) {
                        throw ScriptRuntime.typeError0("msg.already.exec.gen");
                    }
                    this.locked = true;
                }
                return this.function.resumeGenerator(cx, scope, operation, this.savedState, value);
            }
            catch (final GeneratorClosedException e) {
                return Undefined.instance;
            }
            catch (final RhinoException e2) {
                this.lineNumber = e2.lineNumber();
                this.lineSource = e2.lineSource();
                this.savedState = null;
                throw e2;
            }
            finally {
                synchronized (this) {
                    this.locked = false;
                }
                if (operation == 2) {
                    this.savedState = null;
                }
            }
        }
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        int id = 0;
        String X = null;
        final int s_length = s.length();
        if (s_length == 4) {
            final int c = s.charAt(0);
            if (c == 110) {
                X = "next";
                id = 2;
            }
            else if (c == 115) {
                X = "send";
                id = 3;
            }
        }
        else if (s_length == 5) {
            final int c = s.charAt(0);
            if (c == 99) {
                X = "close";
                id = 1;
            }
            else if (c == 116) {
                X = "throw";
                id = 4;
            }
        }
        else if (s_length == 12) {
            X = "__iterator__";
            id = 5;
        }
        if (X != null && X != s && !X.equals(s)) {
            id = 0;
        }
        return id;
    }
    
    public static class GeneratorClosedException extends RuntimeException
    {
        private static final long serialVersionUID = 2561315658662379681L;
    }
}
