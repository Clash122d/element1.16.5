// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ConsString;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Undefined;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.Bootstrap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;

public class NativeMap extends ScriptObject
{
    private final LinkedMap map;
    private static final Object FOREACH_INVOKER_KEY;
    private static PropertyMap $nasgenmap$;
    
    private NativeMap(final ScriptObject proto, final PropertyMap map) {
        super(proto, map);
        this.map = new LinkedMap();
    }
    
    public static Object construct(final boolean isNew, final Object self, final Object arg) {
        if (!isNew) {
            throw ECMAErrors.typeError("constructor.requires.new", "Map");
        }
        final Global global = Global.instance();
        final NativeMap map = new NativeMap(global.getMapPrototype(), NativeMap.$nasgenmap$);
        populateMap(map.getJavaMap(), arg, global);
        return map;
    }
    
    public static void clear(final Object self) {
        getNativeMap(self).map.clear();
    }
    
    public static boolean delete(final Object self, final Object key) {
        return getNativeMap(self).map.delete(convertKey(key));
    }
    
    public static boolean has(final Object self, final Object key) {
        return getNativeMap(self).map.has(convertKey(key));
    }
    
    public static Object set(final Object self, final Object key, final Object value) {
        getNativeMap(self).map.set(convertKey(key), value);
        return self;
    }
    
    public static Object get(final Object self, final Object key) {
        return getNativeMap(self).map.get(convertKey(key));
    }
    
    public static int size(final Object self) {
        return getNativeMap(self).map.size();
    }
    
    public static Object entries(final Object self) {
        return new MapIterator(getNativeMap(self), AbstractIterator.IterationKind.KEY_VALUE, Global.instance());
    }
    
    public static Object keys(final Object self) {
        return new MapIterator(getNativeMap(self), AbstractIterator.IterationKind.KEY, Global.instance());
    }
    
    public static Object values(final Object self) {
        return new MapIterator(getNativeMap(self), AbstractIterator.IterationKind.VALUE, Global.instance());
    }
    
    public static Object getIterator(final Object self) {
        return new MapIterator(getNativeMap(self), AbstractIterator.IterationKind.KEY_VALUE, Global.instance());
    }
    
    public static void forEach(final Object self, final Object callbackFn, final Object thisArg) {
        final NativeMap map = getNativeMap(self);
        if (!Bootstrap.isCallable(callbackFn)) {
            throw ECMAErrors.typeError("not.a.function", ScriptRuntime.safeToString(callbackFn));
        }
        final MethodHandle invoker = Global.instance().getDynamicInvoker(NativeMap.FOREACH_INVOKER_KEY, () -> Bootstrap.createDynamicCallInvoker(Object.class, Object.class, Object.class, Object.class, Object.class, Object.class));
        final LinkedMap.LinkedMapIterator iterator = map.getJavaMap().getIterator();
        while (true) {
            final LinkedMap.Node node = iterator.next();
            if (node == null) {
                break;
            }
            try {
                invoker.invokeExact(callbackFn, thisArg, node.getValue(), node.getKey(), self);
            }
            catch (final RuntimeException | Error e) {
                throw e;
            }
            catch (final Throwable t) {
                throw new RuntimeException(t);
            }
        }
    }
    
    @Override
    public String getClassName() {
        return "Map";
    }
    
    static void populateMap(final LinkedMap map, final Object arg, final Global global) {
        if (arg != null && arg != Undefined.getUndefined()) {
            AbstractIterator.iterate(arg, global, value -> {
                if (JSType.isPrimitive(value)) {
                    throw ECMAErrors.typeError(global, "not.an.object", ScriptRuntime.safeToString(value));
                }
                else if (value instanceof ScriptObject) {
                    final ScriptObject sobj = (ScriptObject)value;
                    map.set(convertKey(sobj.get(0)), sobj.get(1));
                }
            });
        }
    }
    
    static Object convertKey(final Object key) {
        if (key instanceof ConsString) {
            return key.toString();
        }
        if (key instanceof Double) {
            final Double d = (Double)key;
            if (JSType.isRepresentableAsInt((double)d)) {
                return d.intValue();
            }
        }
        return key;
    }
    
    LinkedMap getJavaMap() {
        return this.map;
    }
    
    private static NativeMap getNativeMap(final Object self) {
        if (self instanceof NativeMap) {
            return (NativeMap)self;
        }
        throw ECMAErrors.typeError("not.a.map", ScriptRuntime.safeToString(self));
    }
    
    static {
        FOREACH_INVOKER_KEY = new Object();
        $clinit$();
    }
    
    public static void $clinit$() {
        NativeMap.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
