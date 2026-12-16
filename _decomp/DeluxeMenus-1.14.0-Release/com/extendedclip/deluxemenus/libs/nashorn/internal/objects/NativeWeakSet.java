// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Undefined;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import java.util.WeakHashMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import java.util.Map;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;

public class NativeWeakSet extends ScriptObject
{
    private final Map<Object, Boolean> map;
    private static PropertyMap $nasgenmap$;
    
    private NativeWeakSet(final ScriptObject proto, final PropertyMap map) {
        super(proto, map);
        this.map = new WeakHashMap<Object, Boolean>();
    }
    
    public static Object construct(final boolean isNew, final Object self, final Object arg) {
        if (!isNew) {
            throw ECMAErrors.typeError("constructor.requires.new", "WeakSet");
        }
        final Global global = Global.instance();
        final NativeWeakSet weakSet = new NativeWeakSet(global.getWeakSetPrototype(), NativeWeakSet.$nasgenmap$);
        populateWeakSet(weakSet.map, arg, global);
        return weakSet;
    }
    
    public static Object add(final Object self, final Object value) {
        final NativeWeakSet set = getSet(self);
        set.map.put(NativeWeakMap.checkKey(value), Boolean.TRUE);
        return self;
    }
    
    public static boolean has(final Object self, final Object value) {
        final NativeWeakSet set = getSet(self);
        return !JSType.isPrimitive(value) && set.map.containsKey(value);
    }
    
    public static boolean delete(final Object self, final Object value) {
        final Map<Object, Boolean> map = getSet(self).map;
        if (JSType.isPrimitive(value)) {
            return false;
        }
        final boolean returnValue = map.containsKey(value);
        map.remove(value);
        return returnValue;
    }
    
    @Override
    public String getClassName() {
        return "WeakSet";
    }
    
    static void populateWeakSet(final Map<Object, Boolean> set, final Object arg, final Global global) {
        if (arg != null && arg != Undefined.getUndefined()) {
            AbstractIterator.iterate(arg, global, value -> set.put(NativeWeakMap.checkKey(value), Boolean.TRUE));
        }
    }
    
    private static NativeWeakSet getSet(final Object self) {
        if (self instanceof NativeWeakSet) {
            return (NativeWeakSet)self;
        }
        throw ECMAErrors.typeError("not.a.weak.set", ScriptRuntime.safeToString(self));
    }
    
    static {
        $clinit$();
    }
    
    public static void $clinit$() {
        NativeWeakSet.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
