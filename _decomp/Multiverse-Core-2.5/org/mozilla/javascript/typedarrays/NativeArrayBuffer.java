// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdScriptableObject;

public class NativeArrayBuffer extends IdScriptableObject
{
    private static final long serialVersionUID = 3110411773054879549L;
    public static final String CLASS_NAME = "ArrayBuffer";
    private static final byte[] EMPTY_BUF;
    public static final NativeArrayBuffer EMPTY_BUFFER;
    final byte[] buffer;
    private static final int Id_constructor = 1;
    private static final int Id_slice = 2;
    private static final int Id_isView = 3;
    private static final int MAX_PROTOTYPE_ID = 3;
    private static final int ConstructorId_isView = -3;
    private static final int Id_byteLength = 1;
    private static final int MAX_INSTANCE_ID = 1;
    
    static {
        EMPTY_BUF = new byte[0];
        EMPTY_BUFFER = new NativeArrayBuffer();
    }
    
    @Override
    public String getClassName() {
        return "ArrayBuffer";
    }
    
    public static void init(final Context cx, final Scriptable scope, final boolean sealed) {
        final NativeArrayBuffer na = new NativeArrayBuffer();
        na.exportAsJSClass(3, scope, sealed);
    }
    
    public NativeArrayBuffer() {
        this.buffer = NativeArrayBuffer.EMPTY_BUF;
    }
    
    public NativeArrayBuffer(final int len) {
        if (len < 0) {
            throw ScriptRuntime.constructError("RangeError", "Negative array length " + len);
        }
        if (len == 0) {
            this.buffer = NativeArrayBuffer.EMPTY_BUF;
        }
        else {
            this.buffer = new byte[len];
        }
    }
    
    public int getLength() {
        return this.buffer.length;
    }
    
    public byte[] getBuffer() {
        return this.buffer;
    }
    
    public NativeArrayBuffer slice(final int s, final int e) {
        final int end = Math.max(0, Math.min(this.buffer.length, (e < 0) ? (this.buffer.length + e) : e));
        final int start = Math.min(end, Math.max(0, (s < 0) ? (this.buffer.length + s) : s));
        final int len = end - start;
        final NativeArrayBuffer newBuf = new NativeArrayBuffer(len);
        System.arraycopy(this.buffer, start, newBuf.buffer, 0, len);
        return newBuf;
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag("ArrayBuffer")) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int id = f.methodId();
        switch (id) {
            case -3: {
                if (isArg(args, 0) && args[0] instanceof NativeArrayBufferView) {
                    return true;
                }
                return false;
            }
            case 1: {
                final int length = isArg(args, 0) ? ScriptRuntime.toInt32(args[0]) : 0;
                return new NativeArrayBuffer(length);
            }
            case 2: {
                final NativeArrayBuffer self = realThis(thisObj, f);
                final int start = isArg(args, 0) ? ScriptRuntime.toInt32(args[0]) : 0;
                final int end = isArg(args, 1) ? ScriptRuntime.toInt32(args[1]) : self.buffer.length;
                return self.slice(start, end);
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
    }
    
    private static NativeArrayBuffer realThis(final Scriptable thisObj, final IdFunctionObject f) {
        if (!(thisObj instanceof NativeArrayBuffer)) {
            throw IdScriptableObject.incompatibleCallError(f);
        }
        return (NativeArrayBuffer)thisObj;
    }
    
    private static boolean isArg(final Object[] args, final int i) {
        return args.length > i && !Undefined.instance.equals(args[i]);
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        int arity = 0;
        String s = null;
        switch (id) {
            case 1: {
                arity = 1;
                s = "constructor";
                break;
            }
            case 2: {
                arity = 1;
                s = "slice";
                break;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
        this.initPrototypeMethod("ArrayBuffer", id, s, arity);
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        int id = 0;
        String X = null;
        final int s_length = s.length();
        if (s_length == 5) {
            X = "slice";
            id = 2;
        }
        else if (s_length == 6) {
            X = "isView";
            id = 3;
        }
        else if (s_length == 11) {
            X = "constructor";
            id = 1;
        }
        if (X != null && X != s && !X.equals(s)) {
            id = 0;
        }
        return id;
    }
    
    @Override
    protected void fillConstructorProperties(final IdFunctionObject ctor) {
        this.addIdFunctionProperty(ctor, "ArrayBuffer", -3, "isView", 1);
    }
    
    @Override
    protected int getMaxInstanceId() {
        return 1;
    }
    
    @Override
    protected String getInstanceIdName(final int id) {
        if (id == 1) {
            return "byteLength";
        }
        return super.getInstanceIdName(id);
    }
    
    @Override
    protected Object getInstanceIdValue(final int id) {
        if (id == 1) {
            return ScriptRuntime.wrapInt(this.buffer.length);
        }
        return super.getInstanceIdValue(id);
    }
    
    @Override
    protected int findInstanceIdInfo(final String s) {
        if ("byteLength".equals(s)) {
            return IdScriptableObject.instanceIdInfo(5, 1);
        }
        return super.findInstanceIdInfo(s);
    }
}
