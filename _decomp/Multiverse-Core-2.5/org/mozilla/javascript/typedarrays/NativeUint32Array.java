// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Context;

public class NativeUint32Array extends NativeTypedArrayView<Long>
{
    private static final long serialVersionUID = -7987831421954144244L;
    private static final String CLASS_NAME = "Uint32Array";
    private static final int BYTES_PER_ELEMENT = 4;
    
    public NativeUint32Array() {
    }
    
    public NativeUint32Array(final NativeArrayBuffer ab, final int off, final int len) {
        super(ab, off, len, len * 4);
    }
    
    public NativeUint32Array(final int len) {
        this(new NativeArrayBuffer(len * 4), 0, len);
    }
    
    @Override
    public String getClassName() {
        return "Uint32Array";
    }
    
    public static void init(final Context cx, final Scriptable scope, final boolean sealed) {
        final NativeUint32Array a = new NativeUint32Array();
        a.exportAsJSClass(5, scope, sealed);
    }
    
    @Override
    protected NativeTypedArrayView construct(final NativeArrayBuffer ab, final int off, final int len) {
        return new NativeUint32Array(ab, off, len);
    }
    
    @Override
    public int getBytesPerElement() {
        return 4;
    }
    
    @Override
    protected NativeTypedArrayView realThis(final Scriptable thisObj, final IdFunctionObject f) {
        if (!(thisObj instanceof NativeUint32Array)) {
            throw IdScriptableObject.incompatibleCallError(f);
        }
        return (NativeUint32Array)thisObj;
    }
    
    @Override
    protected Object js_get(final int index) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        return ByteIo.readUint32(this.arrayBuffer.buffer, index * 4 + this.offset, false);
    }
    
    @Override
    protected Object js_set(final int index, final Object c) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        final long val = Conversions.toUint32(c);
        ByteIo.writeUint32(this.arrayBuffer.buffer, index * 4 + this.offset, val, false);
        return null;
    }
    
    @Override
    public Long get(final int i) {
        if (this.checkIndex(i)) {
            throw new IndexOutOfBoundsException();
        }
        return (Long)this.js_get(i);
    }
    
    @Override
    public Long set(final int i, final Long aByte) {
        if (this.checkIndex(i)) {
            throw new IndexOutOfBoundsException();
        }
        return (Long)this.js_set(i, aByte);
    }
}
