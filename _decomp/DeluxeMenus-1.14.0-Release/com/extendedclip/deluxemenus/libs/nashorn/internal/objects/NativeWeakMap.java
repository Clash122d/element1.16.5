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

public class NativeWeakMap extends ScriptObject
{
    private final Map<Object, Object> jmap;
    private static PropertyMap $nasgenmap$;
    
    private NativeWeakMap(final ScriptObject proto, final PropertyMap map) {
        super(proto, map);
        this.jmap = new WeakHashMap<Object, Object>();
    }
    
    public static Object construct(final boolean isNew, final Object self, final Object arg) {
        if (!isNew) {
            throw ECMAErrors.typeError("constructor.requires.new", "WeakMap");
        }
        final Global global = Global.instance();
        final NativeWeakMap weakMap = new NativeWeakMap(global.getWeakMapPrototype(), NativeWeakMap.$nasgenmap$);
        populateMap(weakMap.jmap, arg, global);
        return weakMap;
    }
    
    public static Object set(final Object self, final Object key, final Object value) {
        final NativeWeakMap map = getMap(self);
        map.jmap.put(checkKey(key), value);
        return self;
    }
    
    public static Object get(final Object self, final Object key) {
        final NativeWeakMap map = getMap(self);
        if (JSType.isPrimitive(key)) {
            return Undefined.getUndefined();
        }
        return map.jmap.get(key);
    }
    
    public static boolean delete(final Object self, final Object key) {
        final Map<Object, Object> map = getMap(self).jmap;
        if (JSType.isPrimitive(key)) {
            return false;
        }
        final boolean returnValue = map.containsKey(key);
        map.remove(key);
        return returnValue;
    }
    
    public static boolean has(final Object self, final Object key) {
        final NativeWeakMap map = getMap(self);
        return !JSType.isPrimitive(key) && map.jmap.containsKey(key);
    }
    
    @Override
    public String getClassName() {
        return "WeakMap";
    }
    
    static Object checkKey(final Object key) {
        if (JSType.isPrimitive(key)) {
            throw ECMAErrors.typeError("invalid.weak.key", ScriptRuntime.safeToString(key));
        }
        return key;
    }
    
    static void populateMap(final Map<Object, Object> map, final Object arg, final Global global) {
        if (arg != null && arg != Undefined.getUndefined()) {
            AbstractIterator.iterate(arg, global, value -> {
                if (JSType.isPrimitive(value)) {
                    throw ECMAErrors.typeError(global, "not.an.object", ScriptRuntime.safeToString(value));
                }
                else if (value instanceof ScriptObject) {
                    final ScriptObject sobj = (ScriptObject)value;
                    map.put(checkKey(sobj.get(0)), sobj.get(1));
                }
            });
        }
    }
    
    private static NativeWeakMap getMap(final Object self) {
        if (self instanceof NativeWeakMap) {
            return (NativeWeakMap)self;
        }
        throw ECMAErrors.typeError("not.a.weak.map", ScriptRuntime.safeToString(self));
    }
    
    static {
        $clinit$();
    }
    
    public static void $clinit$() {
        NativeWeakMap.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
