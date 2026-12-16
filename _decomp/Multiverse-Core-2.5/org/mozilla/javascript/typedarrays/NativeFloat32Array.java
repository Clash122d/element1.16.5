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

public class NativeFloat32Array extends NativeTypedArrayView<Float>
{
    private static final long serialVersionUID = -8963461831950499340L;
    private static final String CLASS_NAME = "Float32Array";
    private static final int BYTES_PER_ELEMENT = 4;
    
    public NativeFloat32Array() {
    }
    
    public NativeFloat32Array(final NativeArrayBuffer ab, final int off, final int len) {
        super(ab, off, len, len * 4);
    }
    
    public NativeFloat32Array(final int len) {
        this(new NativeArrayBuffer(len * 4), 0, len);
    }
    
    @Override
    public String getClassName() {
        return "Float32Array";
    }
    
    public static void init(final Context cx, final Scriptable scope, final boolean sealed) {
        final NativeFloat32Array a = new NativeFloat32Array();
        a.exportAsJSClass(5, scope, sealed);
    }
    
    @Override
    protected NativeTypedArrayView construct(final NativeArrayBuffer ab, final int off, final int len) {
        return new NativeFloat32Array(ab, off, len);
    }
    
    @Override
    public int getBytesPerElement() {
        return 4;
    }
    
    @Override
    protected NativeTypedArrayView realThis(final Scriptable thisObj, final IdFunctionObject f) {
        if (!(thisObj instanceof NativeFloat32Array)) {
            throw IdScriptableObject.incompatibleCallError(f);
        }
        return (NativeFloat32Array)thisObj;
    }
    
    @Override
    protected Object js_get(final int index) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        return ByteIo.readFloat32(this.arrayBuffer.buffer, index * 4 + this.offset, false);
    }
    
    @Override
    protected Object js_set(final int index, final Object c) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        final double val = ScriptRuntime.toNumber(c);
        ByteIo.writeFloat32(this.arrayBuffer.buffer, index * 4 + this.offset, val, false);
        return null;
    }
    
    @Override
    public Float get(final int i) {
        if (this.checkIndex(i)) {
            throw new IndexOutOfBoundsException();
        }
        return (Float)this.js_get(i);
    }
    
    @Override
    public Float set(final int i, final Float aByte) {
        if (this.checkIndex(i)) {
            throw new IndexOutOfBoundsException();
        }
        return (Float)this.js_set(i, aByte);
    }
}
