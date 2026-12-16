// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Undefined;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;

public class MapIterator extends AbstractIterator
{
    private static PropertyMap $nasgenmap$;
    private LinkedMap.LinkedMapIterator iterator;
    private final IterationKind iterationKind;
    private final Global global;
    
    MapIterator(final NativeMap map, final IterationKind iterationKind, final Global global) {
        super(global.getMapIteratorPrototype(), MapIterator.$nasgenmap$);
        this.iterator = map.getJavaMap().getIterator();
        this.iterationKind = iterationKind;
        this.global = global;
    }
    
    public static Object next(final Object self, final Object arg) {
        if (!(self instanceof MapIterator)) {
            throw ECMAErrors.typeError("not.a.map.iterator", ScriptRuntime.safeToString(self));
        }
        return ((MapIterator)self).next(arg);
    }
    
    @Override
    public String getClassName() {
        return "Map Iterator";
    }
    
    @Override
    protected IteratorResult next(final Object arg) {
        if (this.iterator == null) {
            return this.makeResult(Undefined.getUndefined(), Boolean.TRUE, this.global);
        }
        final LinkedMap.Node node = this.iterator.next();
        if (node == null) {
            this.iterator = null;
            return this.makeResult(Undefined.getUndefined(), Boolean.TRUE, this.global);
        }
        if (this.iterationKind == IterationKind.KEY_VALUE) {
            final NativeArray array = new NativeArray(new Object[] { node.getKey(), node.getValue() });
            return this.makeResult(array, Boolean.FALSE, this.global);
        }
        return this.makeResult((this.iterationKind == IterationKind.KEY) ? node.getKey() : node.getValue(), Boolean.FALSE, this.global);
    }
    
    static {
        $clinit$();
    }
    
    public static void $clinit$() {
        MapIterator.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
