// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Undefined;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;

public class ArrayIterator extends AbstractIterator
{
    private static PropertyMap $nasgenmap$;
    private ScriptObject iteratedObject;
    private long nextIndex;
    private final IterationKind iterationKind;
    private final Global global;
    
    private ArrayIterator(final Object iteratedObject, final IterationKind iterationKind, final Global global) {
        super(global.getArrayIteratorPrototype(), ArrayIterator.$nasgenmap$);
        this.nextIndex = 0L;
        this.iteratedObject = ((iteratedObject instanceof ScriptObject) ? ((ScriptObject)iteratedObject) : null);
        this.iterationKind = iterationKind;
        this.global = global;
    }
    
    static ArrayIterator newArrayValueIterator(final Object iteratedObject) {
        return new ArrayIterator(Global.toObject(iteratedObject), IterationKind.VALUE, Global.instance());
    }
    
    static ArrayIterator newArrayKeyIterator(final Object iteratedObject) {
        return new ArrayIterator(Global.toObject(iteratedObject), IterationKind.KEY, Global.instance());
    }
    
    static ArrayIterator newArrayKeyValueIterator(final Object iteratedObject) {
        return new ArrayIterator(Global.toObject(iteratedObject), IterationKind.KEY_VALUE, Global.instance());
    }
    
    public static Object next(final Object self, final Object arg) {
        if (!(self instanceof ArrayIterator)) {
            throw ECMAErrors.typeError("not.a.array.iterator", ScriptRuntime.safeToString(self));
        }
        return ((ArrayIterator)self).next(arg);
    }
    
    @Override
    public String getClassName() {
        return "Array Iterator";
    }
    
    @Override
    protected IteratorResult next(final Object arg) {
        final long index = this.nextIndex;
        if (this.iteratedObject == null || index >= JSType.toUint32(this.iteratedObject.getLength())) {
            this.iteratedObject = null;
            return this.makeResult(Undefined.getUndefined(), Boolean.TRUE, this.global);
        }
        ++this.nextIndex;
        if (this.iterationKind == IterationKind.KEY_VALUE) {
            final NativeArray value = new NativeArray(new Object[] { JSType.toNarrowestNumber(index), this.iteratedObject.get((double)index) });
            return this.makeResult(value, Boolean.FALSE, this.global);
        }
        final Object value2 = (this.iterationKind == IterationKind.KEY) ? JSType.toNarrowestNumber(index) : this.iteratedObject.get((double)index);
        return this.makeResult(value2, Boolean.FALSE, this.global);
    }
    
    static {
        $clinit$();
    }
    
    public static void $clinit$() {
        ArrayIterator.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
