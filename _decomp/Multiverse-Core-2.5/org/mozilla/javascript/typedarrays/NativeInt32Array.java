// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Context;

public class NativeInt32Array extends NativeTypedArrayView<Integer>
{
    private static final long serialVersionUID = -8963461831950499340L;
    private static final String CLASS_NAME = "Int32Array";
    private static final int BYTES_PER_ELEMENT = 4;
    
    public NativeInt32Array() {
    }
    
    public NativeInt32Array(final NativeArrayBuffer ab, final int off, final int len) {
        super(ab, off, len, len * 4);
    }
    
    public NativeInt32Array(final int len) {
        this(new NativeArrayBuffer(len * 4), 0, len);
    }
    
    @Override
    public String getClassName() {
        return "Int32Array";
    }
    
    public static void init(final Context cx, final Scriptable scope, final boolean sealed) {
        final NativeInt32Array a = new NativeInt32Array();
        a.exportAsJSClass(5, scope, sealed);
    }
    
    @Override
    protected NativeTypedArrayView construct(final NativeArrayBuffer ab, final int off, final int len) {
        return new NativeInt32Array(ab, off, len);
    }
    
    @Override
    public int getBytesPerElement() {
        return 4;
    }
    
    @Override
    protected NativeTypedArrayView realThis(final Scriptable thisObj, final IdFunctionObject f) {
        if (!(thisObj instanceof NativeInt32Array)) {
            throw IdScriptableObject.incompatibleCallError(f);
        }
        return (NativeInt32Array)thisObj;
    }
    
    @Override
    protected Object js_get(final int index) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        return ByteIo.readInt32(this.arrayBuffer.buffer, index * 4 + this.offset, false);
    }
    
    @Override
    protected Object js_set(final int index, final Object c) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        final int val = ScriptRuntime.toInt32(c);
        ByteIo.writeInt32(this.arrayBuffer.buffer, index * 4 + this.offset, val, false);
        return null;
    }
    
    @Override
    public Integer get(final int i) {
        if (this.checkIndex(i)) {
            throw new IndexOutOfBoundsException();
        }
        return (Integer)this.js_get(i);
    }
    
    @Override
    public Integer set(final int i, final Integer aByte) {
        if (this.checkIndex(i)) {
            throw new IndexOutOfBoundsException();
        }
        return (Integer)this.js_set(i, aByte);
    }
}
