// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.typedarrays;

import java.util.ListIterator;
import java.lang.reflect.Array;
import java.util.Collection;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.NativeArrayIterator;
import org.mozilla.javascript.Undefined;
import java.util.Iterator;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ExternalArrayData;
import java.util.RandomAccess;
import java.util.List;

public abstract class NativeTypedArrayView<T> extends NativeArrayBufferView implements List<T>, RandomAccess, ExternalArrayData
{
    protected final int length;
    private static final int Id_constructor = 1;
    private static final int Id_get = 2;
    private static final int Id_set = 3;
    private static final int Id_subarray = 4;
    private static final int Id_iterator = 5;
    protected static final int MAX_PROTOTYPE_ID = 5;
    private static final int Id_length = 10;
    private static final int Id_BYTES_PER_ELEMENT = 11;
    private static final int MAX_INSTANCE_ID = 11;
    
    protected NativeTypedArrayView() {
        this.length = 0;
    }
    
    protected NativeTypedArrayView(final NativeArrayBuffer ab, final int off, final int len, final int byteLen) {
        super(ab, off, byteLen);
        this.length = len;
    }
    
    @Override
    public Object get(final int index, final Scriptable start) {
        return this.js_get(index);
    }
    
    @Override
    public boolean has(final int index, final Scriptable start) {
        return index > 0 && index < this.length;
    }
    
    @Override
    public void put(final int index, final Scriptable start, final Object val) {
        this.js_set(index, val);
    }
    
    @Override
    public void delete(final int index) {
    }
    
    @Override
    public Object[] getIds() {
        final Object[] ret = new Object[this.length];
        for (int i = 0; i < this.length; ++i) {
            ret[i] = i;
        }
        return ret;
    }
    
    protected boolean checkIndex(final int index) {
        return index < 0 || index >= this.length;
    }
    
    public abstract int getBytesPerElement();
    
    protected abstract NativeTypedArrayView construct(final NativeArrayBuffer p0, final int p1, final int p2);
    
    protected abstract Object js_get(final int p0);
    
    protected abstract Object js_set(final int p0, final Object p1);
    
    protected abstract NativeTypedArrayView realThis(final Scriptable p0, final IdFunctionObject p1);
    
    private NativeArrayBuffer makeArrayBuffer(final Context cx, final Scriptable scope, final int length) {
        return (NativeArrayBuffer)cx.newObject(scope, "ArrayBuffer", new Object[] { length });
    }
    
    private NativeTypedArrayView js_constructor(final Context cx, final Scriptable scope, final Object[] args) {
        if (!NativeArrayBufferView.isArg(args, 0)) {
            return this.construct(NativeArrayBuffer.EMPTY_BUFFER, 0, 0);
        }
        if (args[0] instanceof Number || args[0] instanceof String) {
            final int length = ScriptRuntime.toInt32(args[0]);
            final NativeArrayBuffer buffer = this.makeArrayBuffer(cx, scope, length * this.getBytesPerElement());
            return this.construct(buffer, 0, length);
        }
        if (args[0] instanceof NativeTypedArrayView) {
            final NativeTypedArrayView src = (NativeTypedArrayView)args[0];
            final NativeArrayBuffer na = this.makeArrayBuffer(cx, scope, src.length * this.getBytesPerElement());
            final NativeTypedArrayView v = this.construct(na, 0, src.length);
            for (int i = 0; i < src.length; ++i) {
                v.js_set(i, src.js_get(i));
            }
            return v;
        }
        if (args[0] instanceof NativeArrayBuffer) {
            final NativeArrayBuffer na2 = (NativeArrayBuffer)args[0];
            final int byteOff = NativeArrayBufferView.isArg(args, 1) ? ScriptRuntime.toInt32(args[1]) : 0;
            int byteLen;
            if (NativeArrayBufferView.isArg(args, 2)) {
                byteLen = ScriptRuntime.toInt32(args[2]) * this.getBytesPerElement();
            }
            else {
                byteLen = na2.getLength() - byteOff;
            }
            if (byteOff < 0 || byteOff > na2.buffer.length) {
                throw ScriptRuntime.constructError("RangeError", "offset out of range");
            }
            if (byteLen < 0 || byteOff + byteLen > na2.buffer.length) {
                throw ScriptRuntime.constructError("RangeError", "length out of range");
            }
            if (byteOff % this.getBytesPerElement() != 0) {
                throw ScriptRuntime.constructError("RangeError", "offset must be a multiple of the byte size");
            }
            if (byteLen % this.getBytesPerElement() != 0) {
                throw ScriptRuntime.constructError("RangeError", "offset and buffer must be a multiple of the byte size");
            }
            return this.construct(na2, byteOff, byteLen / this.getBytesPerElement());
        }
        else {
            if (args[0] instanceof NativeArray) {
                final List l = (List)args[0];
                final NativeArrayBuffer na = this.makeArrayBuffer(cx, scope, l.size() * this.getBytesPerElement());
                final NativeTypedArrayView v = this.construct(na, 0, l.size());
                int p = 0;
                for (final Object o : l) {
                    v.js_set(p, o);
                    ++p;
                }
                return v;
            }
            throw ScriptRuntime.constructError("Error", "invalid argument");
        }
    }
    
    private void setRange(final NativeTypedArrayView v, final int off) {
        if (off >= this.length) {
            throw ScriptRuntime.constructError("RangeError", "offset out of range");
        }
        if (v.length > this.length - off) {
            throw ScriptRuntime.constructError("RangeError", "source array too long");
        }
        if (v.arrayBuffer == this.arrayBuffer) {
            final Object[] tmp = new Object[v.length];
            for (int i = 0; i < v.length; ++i) {
                tmp[i] = v.js_get(i);
            }
            for (int i = 0; i < v.length; ++i) {
                this.js_set(i + off, tmp[i]);
            }
        }
        else {
            for (int j = 0; j < v.length; ++j) {
                this.js_set(j + off, v.js_get(j));
            }
        }
    }
    
    private void setRange(final NativeArray a, final int off) {
        if (off > this.length) {
            throw ScriptRuntime.constructError("RangeError", "offset out of range");
        }
        if (off + a.size() > this.length) {
            throw ScriptRuntime.constructError("RangeError", "offset + length out of range");
        }
        int pos = off;
        for (final Object val : a) {
            this.js_set(pos, val);
            ++pos;
        }
    }
    
    private Object js_subarray(final Context cx, final Scriptable scope, final int s, final int e) {
        int start = (s < 0) ? (this.length + s) : s;
        int end = (e < 0) ? (this.length + e) : e;
        start = Math.max(0, start);
        end = Math.min(this.length, end);
        final int len = Math.max(0, end - start);
        final int byteOff = Math.min(start * this.getBytesPerElement(), this.arrayBuffer.getLength());
        return cx.newObject(scope, this.getClassName(), new Object[] { this.arrayBuffer, byteOff, len });
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag(this.getClassName())) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int id = f.methodId();
        switch (id) {
            case 1: {
                return this.js_constructor(cx, scope, args);
            }
            case 2: {
                if (args.length > 0) {
                    return this.realThis(thisObj, f).js_get(ScriptRuntime.toInt32(args[0]));
                }
                throw ScriptRuntime.constructError("Error", "invalid arguments");
            }
            case 3: {
                if (args.length > 0) {
                    final NativeTypedArrayView self = this.realThis(thisObj, f);
                    if (args[0] instanceof NativeTypedArrayView) {
                        final int offset = NativeArrayBufferView.isArg(args, 1) ? ScriptRuntime.toInt32(args[1]) : 0;
                        self.setRange((NativeTypedArrayView)args[0], offset);
                        return Undefined.instance;
                    }
                    if (args[0] instanceof NativeArray) {
                        final int offset = NativeArrayBufferView.isArg(args, 1) ? ScriptRuntime.toInt32(args[1]) : 0;
                        self.setRange((NativeArray)args[0], offset);
                        return Undefined.instance;
                    }
                    if (args[0] instanceof Scriptable) {
                        return Undefined.instance;
                    }
                    if (NativeArrayBufferView.isArg(args, 2)) {
                        return self.js_set(ScriptRuntime.toInt32(args[0]), args[1]);
                    }
                }
                throw ScriptRuntime.constructError("Error", "invalid arguments");
            }
            case 4: {
                if (args.length > 0) {
                    final NativeTypedArrayView self = this.realThis(thisObj, f);
                    final int start = ScriptRuntime.toInt32(args[0]);
                    final int end = NativeArrayBufferView.isArg(args, 1) ? ScriptRuntime.toInt32(args[1]) : self.length;
                    return self.js_subarray(cx, scope, start, end);
                }
                throw ScriptRuntime.constructError("Error", "invalid arguments");
            }
            case 5: {
                return new NativeArrayIterator(scope, thisObj);
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        String fnName = null;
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
                s = "get";
                break;
            }
            case 3: {
                arity = 2;
                s = "set";
                break;
            }
            case 4: {
                arity = 2;
                s = "subarray";
                break;
            }
            case 5: {
                arity = 0;
                s = "@@iterator";
                fnName = "[Symbol.iterator]";
                break;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
        this.initPrototypeMethod(this.getClassName(), id, s, fnName, arity);
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        int id = 0;
        String X = null;
        final int s_length = s.length();
        if (s_length == 3) {
            final int c = s.charAt(0);
            if (c == 103) {
                if (s.charAt(2) == 't' && s.charAt(1) == 'e') {
                    id = 2;
                    return id;
                }
            }
            else if (c == 115 && s.charAt(2) == 't' && s.charAt(1) == 'e') {
                id = 3;
                return id;
            }
        }
        else if (s_length == 8) {
            X = "subarray";
            id = 4;
        }
        else if (s_length == 10) {
            X = "@@iterator";
            id = 5;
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
        ctor.put("BYTES_PER_ELEMENT", ctor, ScriptRuntime.wrapInt(this.getBytesPerElement()));
    }
    
    @Override
    protected int getMaxInstanceId() {
        return 11;
    }
    
    @Override
    protected String getInstanceIdName(final int id) {
        switch (id) {
            case 10: {
                return "length";
            }
            case 11: {
                return "BYTES_PER_ELEMENT";
            }
            default: {
                return super.getInstanceIdName(id);
            }
        }
    }
    
    @Override
    protected Object getInstanceIdValue(final int id) {
        switch (id) {
            case 10: {
                return ScriptRuntime.wrapInt(this.length);
            }
            case 11: {
                return ScriptRuntime.wrapInt(this.getBytesPerElement());
            }
            default: {
                return super.getInstanceIdValue(id);
            }
        }
    }
    
    @Override
    protected int findInstanceIdInfo(final String s) {
        int id = 0;
        String X = null;
        final int s_length = s.length();
        if (s_length == 6) {
            X = "length";
            id = 10;
        }
        else if (s_length == 17) {
            X = "BYTES_PER_ELEMENT";
            id = 11;
        }
        if (X != null && X != s && !X.equals(s)) {
            id = 0;
        }
        if (id == 0) {
            return super.findInstanceIdInfo(s);
        }
        return IdScriptableObject.instanceIdInfo(5, id);
    }
    
    @Override
    public Object getArrayElement(final int index) {
        return this.js_get(index);
    }
    
    @Override
    public void setArrayElement(final int index, final Object value) {
        this.js_set(index, value);
    }
    
    @Override
    public int getArrayLength() {
        return this.length;
    }
    
    @Override
    public int size() {
        return this.length;
    }
    
    @Override
    public boolean isEmpty() {
        return this.length == 0;
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.indexOf(o) >= 0;
    }
    
    @Override
    public boolean containsAll(final Collection<?> objects) {
        for (final Object o : objects) {
            if (!this.contains(o)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int indexOf(final Object o) {
        for (int i = 0; i < this.length; ++i) {
            if (o.equals(this.js_get(i))) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        for (int i = this.length - 1; i >= 0; --i) {
            if (o.equals(this.js_get(i))) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public Object[] toArray() {
        final Object[] a = new Object[this.length];
        for (int i = 0; i < this.length; ++i) {
            a[i] = this.js_get(i);
        }
        return a;
    }
    
    @Override
    public <U> U[] toArray(final U[] ts) {
        Object[] a;
        if (ts.length >= this.length) {
            a = ts;
        }
        else {
            a = (Object[])Array.newInstance(ts.getClass().getComponentType(), this.length);
        }
        for (int i = 0; i < this.length; ++i) {
            try {
                a[i] = this.js_get(i);
            }
            catch (final ClassCastException cce) {
                throw new ArrayStoreException();
            }
        }
        return (U[])a;
    }
    
    @Override
    public boolean equals(final Object o) {
        try {
            final NativeTypedArrayView<T> v = (NativeTypedArrayView<T>)o;
            if (this.length != v.length) {
                return false;
            }
            for (int i = 0; i < this.length; ++i) {
                if (!this.js_get(i).equals(v.js_get(i))) {
                    return false;
                }
            }
            return true;
        }
        catch (final ClassCastException cce) {
            return false;
        }
    }
    
    @Override
    public int hashCode() {
        int hc = 0;
        for (int i = 0; i < this.length; ++i) {
            hc += this.js_get(i).hashCode();
        }
        return 0;
    }
    
    @Override
    public Iterator<T> iterator() {
        return new NativeTypedArrayIterator<T>(this, 0);
    }
    
    @Override
    public ListIterator<T> listIterator() {
        return new NativeTypedArrayIterator<T>(this, 0);
    }
    
    @Override
    public ListIterator<T> listIterator(final int start) {
        if (this.checkIndex(start)) {
            throw new IndexOutOfBoundsException();
        }
        return new NativeTypedArrayIterator<T>(this, start);
    }
    
    @Override
    public List<T> subList(final int i, final int i2) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean add(final T aByte) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void add(final int i, final T aByte) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean addAll(final Collection<? extends T> bytes) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean addAll(final int i, final Collection<? extends T> bytes) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public T remove(final int i) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean removeAll(final Collection<?> objects) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean retainAll(final Collection<?> objects) {
        throw new UnsupportedOperationException();
    }
}
