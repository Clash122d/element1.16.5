// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Context;

public class NativeUint8Array extends NativeTypedArrayView<Integer>
{
    private static final long serialVersionUID = -3349419704390398895L;
    private static final String CLASS_NAME = "Uint8Array";
    
    public NativeUint8Array() {
    }
    
    public NativeUint8Array(final NativeArrayBuffer ab, final int off, final int len) {
        super(ab, off, len, len);
    }
    
    public NativeUint8Array(final int len) {
        this(new NativeArrayBuffer(len), 0, len);
    }
    
    @Override
    public String getClassName() {
        return "Uint8Array";
    }
    
    public static void init(final Context cx, final Scriptable scope, final boolean sealed) {
        final NativeUint8Array a = new NativeUint8Array();
        a.exportAsJSClass(5, scope, sealed);
    }
    
    @Override
    protected NativeTypedArrayView construct(final NativeArrayBuffer ab, final int off, final int len) {
        return new NativeUint8Array(ab, off, len);
    }
    
    @Override
    public int getBytesPerElement() {
        return 1;
    }
    
    @Override
    protected NativeTypedArrayView realThis(final Scriptable thisObj, final IdFunctionObject f) {
        if (!(thisObj instanceof NativeUint8Array)) {
            throw IdScriptableObject.incompatibleCallError(f);
        }
        return (NativeUint8Array)thisObj;
    }
    
    @Override
    protected Object js_get(final int index) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        return ByteIo.readUint8(this.arrayBuffer.buffer, index + this.offset);
    }
    
    @Override
    protected Object js_set(final int index, final Object c) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        final int val = Conversions.toUint8(c);
        ByteIo.writeUint8(this.arrayBuffer.buffer, index + this.offset, val);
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
