// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Consumer;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.InvokeByName;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.Bootstrap;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;

public abstract class AbstractIterator extends ScriptObject
{
    private static PropertyMap $nasgenmap$;
    private static final Object ITERATOR_INVOKER_KEY;
    private static final Object NEXT_INVOKER_KEY;
    private static final Object DONE_INVOKER_KEY;
    private static final Object VALUE_INVOKER_KEY;
    
    protected AbstractIterator(final ScriptObject prototype, final PropertyMap map) {
        super(prototype, map);
    }
    
    public static Object getIterator(final Object self) {
        return self;
    }
    
    @Override
    public String getClassName() {
        return "Iterator";
    }
    
    protected abstract IteratorResult next(final Object arg);
    
    protected IteratorResult makeResult(final Object value, final Boolean done, final Global global) {
        return new IteratorResult(value, done, global);
    }
    
    static MethodHandle getIteratorInvoker(final Global global) {
        return global.getDynamicInvoker(AbstractIterator.ITERATOR_INVOKER_KEY, () -> Bootstrap.createDynamicCallInvoker(Object.class, Object.class, Object.class));
    }
    
    public static InvokeByName getNextInvoker(final Global global) {
        return global.getInvokeByName(AbstractIterator.NEXT_INVOKER_KEY, () -> {
            new InvokeByName("next", Object.class, Object.class, (Class<?>[])new Class[] { Object.class });
            return;
        });
    }
    
    public static MethodHandle getDoneInvoker(final Global global) {
        return global.getDynamicInvoker(AbstractIterator.DONE_INVOKER_KEY, () -> Bootstrap.createDynamicInvoker("done", 0, Object.class, Object.class));
    }
    
    public static MethodHandle getValueInvoker(final Global global) {
        return global.getDynamicInvoker(AbstractIterator.VALUE_INVOKER_KEY, () -> Bootstrap.createDynamicInvoker("value", 0, Object.class, Object.class));
    }
    
    public static Object getIterator(final Object iterable, final Global global) {
        final Object object = Global.toObject(iterable);
        if (object instanceof ScriptObject) {
            final Object getter = ((ScriptObject)object).get(NativeSymbol.iterator);
            if (Bootstrap.isCallable(getter)) {
                try {
                    final MethodHandle invoker = getIteratorInvoker(global);
                    final Object value = invoker.invokeExact(getter, iterable);
                    if (JSType.isPrimitive(value)) {
                        throw ECMAErrors.typeError("not.an.object", ScriptRuntime.safeToString(value));
                    }
                    return value;
                }
                catch (final Throwable t) {
                    throw new RuntimeException(t);
                }
            }
            throw ECMAErrors.typeError("not.a.function", ScriptRuntime.safeToString(getter));
        }
        throw ECMAErrors.typeError("cannot.get.iterator", ScriptRuntime.safeToString(iterable));
    }
    
    public static void iterate(final Object iterable, final Global global, final Consumer<Object> consumer) {
        final Object iterator = getIterator(Global.toObject(iterable), global);
        final InvokeByName nextInvoker = getNextInvoker(global);
        final MethodHandle doneInvoker = getDoneInvoker(global);
        final MethodHandle valueInvoker = getValueInvoker(global);
        try {
            while (true) {
                final Object next = nextInvoker.getGetter().invokeExact(iterator);
                if (!Bootstrap.isCallable(next)) {
                    break;
                }
                final Object result = nextInvoker.getInvoker().invokeExact(next, iterator, (Object)null);
                if (!(result instanceof ScriptObject)) {
                    break;
                }
                final Object done = doneInvoker.invokeExact(result);
                if (JSType.toBoolean(done)) {
                    break;
                }
                consumer.accept(valueInvoker.invokeExact(result));
            }
        }
        catch (final RuntimeException r) {
            throw r;
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    static {
        ITERATOR_INVOKER_KEY = new Object();
        NEXT_INVOKER_KEY = new Object();
        DONE_INVOKER_KEY = new Object();
        VALUE_INVOKER_KEY = new Object();
        $clinit$();
    }
    
    public static void $clinit$() {
        AbstractIterator.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
    
    enum IterationKind
    {
        KEY, 
        VALUE, 
        KEY_VALUE;
    }
}
