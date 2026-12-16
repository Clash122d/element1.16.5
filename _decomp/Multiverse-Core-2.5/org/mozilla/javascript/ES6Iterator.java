// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public abstract class ES6Iterator extends IdScriptableObject
{
    protected boolean exhausted;
    private static final int Id_next = 1;
    private static final int Id_iterator = 2;
    private static final int Id_toStringTag = 3;
    private static final int MAX_PROTOTYPE_ID = 3;
    public static final String NEXT_METHOD = "next";
    public static final String DONE_PROPERTY = "done";
    public static final String VALUE_PROPERTY = "value";
    
    static void init(final ScriptableObject scope, final boolean sealed, final IdScriptableObject prototype, final String tag) {
        if (scope != null) {
            prototype.setParentScope(scope);
            prototype.setPrototype(ScriptableObject.getObjectPrototype(scope));
        }
        prototype.activatePrototypeMap(3);
        if (sealed) {
            prototype.sealObject();
        }
        if (scope != null) {
            scope.associateValue(tag, prototype);
        }
    }
    
    ES6Iterator() {
        this.exhausted = false;
    }
    
    ES6Iterator(final Scriptable scope) {
        this.exhausted = false;
        final Scriptable top = ScriptableObject.getTopLevelScope(scope);
        this.setParentScope(top);
        final IdScriptableObject prototype = (IdScriptableObject)ScriptableObject.getTopScopeValue(top, this.getTag());
        this.setPrototype(prototype);
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        switch (id) {
            case 1: {
                this.initPrototypeMethod(this.getTag(), id, "next", 0);
                return;
            }
            case 2: {
                this.initPrototypeMethod(this.getTag(), id, "@@iterator", "[Symbol.iterator]", 0);
                return;
            }
            case 3: {
                this.initPrototypeValue(3, "@@toStringTag", this.getClassName(), 3);
                return;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag(this.getTag())) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int id = f.methodId();
        if (!(thisObj instanceof ES6Iterator)) {
            throw IdScriptableObject.incompatibleCallError(f);
        }
        final ES6Iterator iterator = (ES6Iterator)thisObj;
        switch (id) {
            case 1: {
                return iterator.next(cx, scope);
            }
            case 2: {
                return iterator;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        if (s.charAt(0) == 'n') {
            return 1;
        }
        if ("@@iterator".equals(s)) {
            return 2;
        }
        if ("@@toStringTag".equals(s)) {
            return 3;
        }
        return 0;
    }
    
    protected abstract boolean isDone(final Context p0, final Scriptable p1);
    
    protected abstract Object nextValue(final Context p0, final Scriptable p1);
    
    protected Object next(final Context cx, final Scriptable scope) {
        Object value = Undefined.instance;
        final boolean done = this.isDone(cx, scope) || this.exhausted;
        if (!done) {
            value = this.nextValue(cx, scope);
        }
        else {
            this.exhausted = true;
        }
        return this.makeIteratorResult(cx, scope, done, value);
    }
    
    protected abstract String getTag();
    
    private Scriptable makeIteratorResult(final Context cx, final Scriptable scope, final boolean done, final Object value) {
        final Scriptable iteratorResult = cx.newObject(scope);
        ScriptableObject.putProperty(iteratorResult, "value", value);
        ScriptableObject.putProperty(iteratorResult, "done", done);
        return iteratorResult;
    }
}
