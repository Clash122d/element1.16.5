// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Undefined;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.Bootstrap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;

public class NativeSet extends ScriptObject
{
    private final LinkedMap map;
    private static final Object FOREACH_INVOKER_KEY;
    private static PropertyMap $nasgenmap$;
    
    private NativeSet(final ScriptObject proto, final PropertyMap map) {
        super(proto, map);
        this.map = new LinkedMap();
    }
    
    public static Object construct(final boolean isNew, final Object self, final Object arg) {
        if (!isNew) {
            throw ECMAErrors.typeError("constructor.requires.new", "Set");
        }
        final Global global = Global.instance();
        final NativeSet set = new NativeSet(global.getSetPrototype(), NativeSet.$nasgenmap$);
        populateSet(set.getJavaMap(), arg, global);
        return set;
    }
    
    public static Object add(final Object self, final Object value) {
        getNativeSet(self).map.set(NativeMap.convertKey(value), null);
        return self;
    }
    
    public static boolean has(final Object self, final Object value) {
        return getNativeSet(self).map.has(NativeMap.convertKey(value));
    }
    
    public static void clear(final Object self) {
        getNativeSet(self).map.clear();
    }
    
    public static boolean delete(final Object self, final Object value) {
        return getNativeSet(self).map.delete(NativeMap.convertKey(value));
    }
    
    public static int size(final Object self) {
        return getNativeSet(self).map.size();
    }
    
    public static Object entries(final Object self) {
        return new SetIterator(getNativeSet(self), AbstractIterator.IterationKind.KEY_VALUE, Global.instance());
    }
    
    public static Object keys(final Object self) {
        return new SetIterator(getNativeSet(self), AbstractIterator.IterationKind.KEY, Global.instance());
    }
    
    public static Object values(final Object self) {
        return new SetIterator(getNativeSet(self), AbstractIterator.IterationKind.VALUE, Global.instance());
    }
    
    public static Object getIterator(final Object self) {
        return new SetIterator(getNativeSet(self), AbstractIterator.IterationKind.VALUE, Global.instance());
    }
    
    public static void forEach(final Object self, final Object callbackFn, final Object thisArg) {
        final NativeSet set = getNativeSet(self);
        if (!Bootstrap.isCallable(callbackFn)) {
            throw ECMAErrors.typeError("not.a.function", ScriptRuntime.safeToString(callbackFn));
        }
        final MethodHandle invoker = Global.instance().getDynamicInvoker(NativeSet.FOREACH_INVOKER_KEY, () -> Bootstrap.createDynamicCallInvoker(Object.class, Object.class, Object.class, Object.class, Object.class, Object.class));
        final LinkedMap.LinkedMapIterator iterator = set.getJavaMap().getIterator();
        while (true) {
            final LinkedMap.Node node = iterator.next();
            if (node == null) {
                break;
            }
            try {
                invoker.invokeExact(callbackFn, thisArg, node.getKey(), node.getKey(), self);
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
        return "Set";
    }
    
    static void populateSet(final LinkedMap map, final Object arg, final Global global) {
        if (arg != null && arg != Undefined.getUndefined()) {
            AbstractIterator.iterate(arg, global, value -> map.set(NativeMap.convertKey(value), null));
        }
    }
    
    LinkedMap getJavaMap() {
        return this.map;
    }
    
    private static NativeSet getNativeSet(final Object self) {
        if (self instanceof NativeSet) {
            return (NativeSet)self;
        }
        throw ECMAErrors.typeError("not.a.set", ScriptRuntime.safeToString(self));
    }
    
    static {
        FOREACH_INVOKER_KEY = new Object();
        $clinit$();
    }
    
    public static void $clinit$() {
        NativeSet.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
