// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public final class NativeArrayIterator extends ES6Iterator
{
    private static final long serialVersionUID = 1L;
    private static final String ITERATOR_TAG = "ArrayIterator";
    private Scriptable arrayLike;
    private int index;
    
    static void init(final ScriptableObject scope, final boolean sealed) {
        ES6Iterator.init(scope, sealed, new NativeArrayIterator(), "ArrayIterator");
    }
    
    private NativeArrayIterator() {
    }
    
    public NativeArrayIterator(final Scriptable scope, final Scriptable arrayLike) {
        super(scope);
        this.index = 0;
        this.arrayLike = arrayLike;
    }
    
    @Override
    public String getClassName() {
        return "Array Iterator";
    }
    
    @Override
    protected boolean isDone(final Context cx, final Scriptable scope) {
        return this.index >= NativeArray.getLengthProperty(cx, this.arrayLike);
    }
    
    @Override
    protected Object nextValue(final Context cx, final Scriptable scope) {
        Object value = this.arrayLike.get(this.index++, this.arrayLike);
        if (value == ScriptableObject.NOT_FOUND) {
            value = Undefined.instance;
        }
        return value;
    }
    
    @Override
    protected String getTag() {
        return "ArrayIterator";
    }
}
