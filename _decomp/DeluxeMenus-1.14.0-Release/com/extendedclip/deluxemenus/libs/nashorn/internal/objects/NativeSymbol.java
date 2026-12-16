// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.util.Collections;
import java.lang.invoke.MethodHandles;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import java.lang.invoke.MethodType;
import java.util.function.Function;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Undefined;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.PrimitiveLookup;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkRequest;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import com.extendedclip.deluxemenus.libs.nashorn.internal.WeakValueCache;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Symbol;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;

public final class NativeSymbol extends ScriptObject
{
    private final Symbol symbol;
    static final MethodHandle WRAPFILTER;
    private static final MethodHandle PROTOFILTER;
    private static PropertyMap $nasgenmap$;
    private static final WeakValueCache<String, Symbol> globalSymbolRegistry;
    public static final Symbol iterator;
    
    NativeSymbol(final Symbol symbol) {
        this(symbol, Global.instance());
    }
    
    NativeSymbol(final Symbol symbol, final Global global) {
        this(symbol, global.getSymbolPrototype(), NativeSymbol.$nasgenmap$);
    }
    
    private NativeSymbol(final Symbol symbol, final ScriptObject prototype, final PropertyMap map) {
        super(prototype, map);
        this.symbol = symbol;
    }
    
    private static Symbol getSymbolValue(final Object self) {
        if (self instanceof Symbol) {
            return (Symbol)self;
        }
        if (self instanceof NativeSymbol) {
            return ((NativeSymbol)self).symbol;
        }
        throw ECMAErrors.typeError("not.a.symbol", ScriptRuntime.safeToString(self));
    }
    
    public static GuardedInvocation lookupPrimitive(final LinkRequest request, final Object receiver) {
        return PrimitiveLookup.lookupPrimitive(request, Symbol.class, new NativeSymbol((Symbol)receiver), NativeSymbol.WRAPFILTER, NativeSymbol.PROTOFILTER);
    }
    
    @Override
    public Object getDefaultValue(final Class<?> typeHint) {
        return this.symbol;
    }
    
    public static String toString(final Object self) {
        return getSymbolValue(self).toString();
    }
    
    public static Object valueOf(final Object self) {
        return getSymbolValue(self);
    }
    
    public static Object constructor(final boolean newObj, final Object self, final Object... args) {
        if (newObj) {
            throw ECMAErrors.typeError("symbol.as.constructor", new String[0]);
        }
        final String description = (args.length > 0 && args[0] != Undefined.getUndefined()) ? JSType.toString(args[0]) : "";
        return new Symbol(description);
    }
    
    public static synchronized Object _for(final Object self, final Object arg) {
        final String name = JSType.toString(arg);
        return NativeSymbol.globalSymbolRegistry.getOrCreate(name, Symbol::new);
    }
    
    public static synchronized Object keyFor(final Object self, final Object arg) {
        if (!(arg instanceof Symbol)) {
            throw ECMAErrors.typeError("not.a.symbol", ScriptRuntime.safeToString(arg));
        }
        final String name = ((Symbol)arg).getName();
        return (NativeSymbol.globalSymbolRegistry.get(name) == arg) ? name : Undefined.getUndefined();
    }
    
    private static NativeSymbol wrapFilter(final Object receiver) {
        return new NativeSymbol((Symbol)receiver);
    }
    
    private static Object protoFilter(final Object object) {
        return Global.instance().getSymbolPrototype();
    }
    
    private static MethodHandle findOwnMH(final String name, final MethodType type) {
        return Lookup.MH.findStatic(MethodHandles.lookup(), NativeSymbol.class, name, type);
    }
    
    static {
        WRAPFILTER = findOwnMH("wrapFilter", Lookup.MH.type(NativeSymbol.class, Object.class));
        PROTOFILTER = findOwnMH("protoFilter", Lookup.MH.type(Object.class, Object.class));
        globalSymbolRegistry = new WeakValueCache<String, Symbol>();
        iterator = new Symbol("Symbol.iterator");
        $clinit$();
    }
    
    public static void $clinit$() {
        NativeSymbol.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
