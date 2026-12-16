// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public final class NativeStringIterator extends ES6Iterator
{
    private static final long serialVersionUID = 1L;
    private static final String ITERATOR_TAG = "StringIterator";
    private String string;
    private int index;
    
    static void init(final ScriptableObject scope, final boolean sealed) {
        ES6Iterator.init(scope, sealed, new NativeStringIterator(), "StringIterator");
    }
    
    private NativeStringIterator() {
    }
    
    NativeStringIterator(final Scriptable scope, final Scriptable stringLike) {
        super(scope);
        this.index = 0;
        this.string = ScriptRuntime.toString(stringLike);
    }
    
    @Override
    public String getClassName() {
        return "String Iterator";
    }
    
    @Override
    protected boolean isDone(final Context cx, final Scriptable scope) {
        return this.index >= this.string.length();
    }
    
    @Override
    protected Object nextValue(final Context cx, final Scriptable scope) {
        final int newIndex = this.string.offsetByCodePoints(this.index, 1);
        final Object value = this.string.substring(this.index, newIndex);
        this.index = newIndex;
        return value;
    }
    
    @Override
    protected String getTag() {
        return "StringIterator";
    }
}
