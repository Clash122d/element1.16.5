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

public class SetIterator extends AbstractIterator
{
    private static PropertyMap $nasgenmap$;
    private LinkedMap.LinkedMapIterator iterator;
    private final IterationKind iterationKind;
    private final Global global;
    
    SetIterator(final NativeSet set, final IterationKind iterationKind, final Global global) {
        super(global.getSetIteratorPrototype(), SetIterator.$nasgenmap$);
        this.iterator = set.getJavaMap().getIterator();
        this.iterationKind = iterationKind;
        this.global = global;
    }
    
    public static Object next(final Object self, final Object arg) {
        if (!(self instanceof SetIterator)) {
            throw ECMAErrors.typeError("not.a.set.iterator", ScriptRuntime.safeToString(self));
        }
        return ((SetIterator)self).next(arg);
    }
    
    @Override
    public String getClassName() {
        return "Set Iterator";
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
            final NativeArray array = new NativeArray(new Object[] { node.getKey(), node.getKey() });
            return this.makeResult(array, Boolean.FALSE, this.global);
        }
        return this.makeResult(node.getKey(), Boolean.FALSE, this.global);
    }
    
    static {
        $clinit$();
    }
    
    public static void $clinit$() {
        SetIterator.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
