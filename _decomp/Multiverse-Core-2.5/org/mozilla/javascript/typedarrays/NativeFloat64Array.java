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

public class NativeFloat64Array extends NativeTypedArrayView<Double>
{
    private static final long serialVersionUID = -1255405650050639335L;
    private static final String CLASS_NAME = "Float64Array";
    private static final int BYTES_PER_ELEMENT = 8;
    
    public NativeFloat64Array() {
    }
    
    public NativeFloat64Array(final NativeArrayBuffer ab, final int off, final int len) {
        super(ab, off, len, len * 8);
    }
    
    public NativeFloat64Array(final int len) {
        this(new NativeArrayBuffer(len * 8), 0, len);
    }
    
    @Override
    public String getClassName() {
        return "Float64Array";
    }
    
    public static void init(final Context cx, final Scriptable scope, final boolean sealed) {
        final NativeFloat64Array a = new NativeFloat64Array();
        a.exportAsJSClass(5, scope, sealed);
    }
    
    @Override
    protected NativeTypedArrayView construct(final NativeArrayBuffer ab, final int off, final int len) {
        return new NativeFloat64Array(ab, off, len);
    }
    
    @Override
    public int getBytesPerElement() {
        return 8;
    }
    
    @Override
    protected NativeTypedArrayView realThis(final Scriptable thisObj, final IdFunctionObject f) {
        if (!(thisObj instanceof NativeFloat64Array)) {
            throw IdScriptableObject.incompatibleCallError(f);
        }
        return (NativeFloat64Array)thisObj;
    }
    
    @Override
    protected Object js_get(final int index) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        final long base = ByteIo.readUint64Primitive(this.arrayBuffer.buffer, index * 8 + this.offset, false);
        return Double.longBitsToDouble(base);
    }
    
    @Override
    protected Object js_set(final int index, final Object c) {
        if (this.checkIndex(index)) {
            return Undefined.instance;
        }
        final double val = ScriptRuntime.toNumber(c);
        final long base = Double.doubleToLongBits(val);
        ByteIo.writeUint64(this.arrayBuffer.buffer, index * 8 + this.offset, base, false);
        return null;
    }
    
    @Override
    public Double get(final int i) {
        if (this.checkIndex(i)) {
            throw new IndexOutOfBoundsException();
        }
        return (Double)this.js_get(i);
    }
    
    @Override
    public Double set(final int i, final Double aByte) {
        if (this.checkIndex(i)) {
            throw new IndexOutOfBoundsException();
        }
        return (Double)this.js_set(i, aByte);
    }
}
