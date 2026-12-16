// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import java.lang.invoke.MethodType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ListAdapter;
import jdk.dynalink.linker.support.Guards;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.AccessControlContextFactory;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.ScriptUtils;
import java.lang.reflect.Modifier;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.ScriptObjectMirror;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.JSObject;
import javax.script.Bindings;
import java.util.Map;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.CompilerConstants;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import java.util.Collection;
import java.util.Queue;
import java.util.Deque;
import java.util.List;
import jdk.dynalink.SecureLookupSupplier;
import com.extendedclip.deluxemenus.libs.nashorn.internal.objects.NativeArray;
import java.security.AccessController;
import java.util.Objects;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import java.lang.invoke.MethodHandles;
import java.util.function.Supplier;
import jdk.dynalink.CallSiteDescriptor;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkerServices;
import jdk.dynalink.linker.LinkRequest;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Undefined;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;
import java.lang.invoke.MethodHandle;
import java.security.AccessControlContext;
import jdk.dynalink.linker.ConversionComparator;
import jdk.dynalink.linker.GuardingTypeConverterFactory;
import jdk.dynalink.linker.TypeBasedGuardingDynamicLinker;

final class NashornLinker implements TypeBasedGuardingDynamicLinker, GuardingTypeConverterFactory, ConversionComparator
{
    private static final AccessControlContext GET_LOOKUP_PERMISSION_CONTEXT;
    private static final ClassValue<MethodHandle> ARRAY_CONVERTERS;
    private static final MethodHandle IS_SCRIPT_OBJECT;
    private static final MethodHandle IS_FUNCTION;
    private static final MethodHandle IS_NATIVE_ARRAY;
    private static final MethodHandle IS_NASHORN_OR_UNDEFINED_TYPE;
    private static final MethodHandle CREATE_MIRROR;
    private static final MethodHandle TO_COLLECTION;
    private static final MethodHandle TO_DEQUE;
    private static final MethodHandle TO_LIST;
    private static final MethodHandle TO_QUEUE;
    
    @Override
    public boolean canLinkType(final Class<?> type) {
        return canLinkTypeStatic(type);
    }
    
    static boolean canLinkTypeStatic(final Class<?> type) {
        return ScriptObject.class.isAssignableFrom(type) || Undefined.class == type;
    }
    
    @Override
    public GuardedInvocation getGuardedInvocation(final LinkRequest request, final LinkerServices linkerServices) {
        final CallSiteDescriptor desc = request.getCallSiteDescriptor();
        return Bootstrap.asTypeSafeReturn(getGuardedInvocation(request, desc), linkerServices, desc);
    }
    
    private static GuardedInvocation getGuardedInvocation(final LinkRequest request, final CallSiteDescriptor desc) {
        final Object self = request.getReceiver();
        GuardedInvocation inv;
        if (self instanceof ScriptObject) {
            inv = ((ScriptObject)self).lookup(desc, request);
        }
        else {
            if (!(self instanceof Undefined)) {
                throw new AssertionError((Object)self.getClass().getName());
            }
            inv = Undefined.lookup(desc);
        }
        return inv;
    }
    
    @Override
    public GuardedInvocation convertToType(final Class<?> sourceType, final Class<?> targetType, final Supplier<MethodHandles.Lookup> lookupSupplier) throws Exception {
        GuardedInvocation gi = convertToTypeNoCast(sourceType, targetType, lookupSupplier);
        if (gi == null) {
            gi = getSamTypeConverter(sourceType, targetType, lookupSupplier);
        }
        return (gi == null) ? null : gi.asType(Lookup.MH.type(targetType, sourceType));
    }
    
    private static GuardedInvocation convertToTypeNoCast(final Class<?> sourceType, final Class<?> targetType, final Supplier<MethodHandles.Lookup> lookupSupplier) {
        final MethodHandle mh = JavaArgumentConverters.getConverter(targetType);
        if (mh != null) {
            return new GuardedInvocation(mh, canLinkTypeStatic(sourceType) ? null : NashornLinker.IS_NASHORN_OR_UNDEFINED_TYPE);
        }
        final GuardedInvocation arrayConverter = getArrayConverter(sourceType, targetType, lookupSupplier);
        if (arrayConverter != null) {
            return arrayConverter;
        }
        return getMirrorConverter(sourceType, targetType);
    }
    
    private static GuardedInvocation getSamTypeConverter(final Class<?> sourceType, final Class<?> targetType, final Supplier<MethodHandles.Lookup> lookupSupplier) throws Exception {
        final boolean isSourceTypeGeneric = sourceType.isAssignableFrom(ScriptObject.class);
        if ((!isSourceTypeGeneric && !ScriptFunction.class.isAssignableFrom(sourceType)) || !isAutoConvertibleFromFunction(targetType)) {
            return null;
        }
        final Class<?> paramType = (Class<?>)(isSourceTypeGeneric ? Object.class : ScriptFunction.class);
        final MethodHandle ctor = JavaAdapterFactory.getConstructor(paramType, targetType, getCurrentLookup(lookupSupplier));
        assert ctor != null;
        return new GuardedInvocation(ctor, isSourceTypeGeneric ? NashornLinker.IS_FUNCTION : null);
    }
    
    private static MethodHandles.Lookup getCurrentLookup(final Supplier<MethodHandles.Lookup> lookupSupplier) {
        Objects.requireNonNull(lookupSupplier);
        return AccessController.doPrivileged(lookupSupplier::get, NashornLinker.GET_LOOKUP_PERMISSION_CONTEXT);
    }
    
    private static GuardedInvocation getArrayConverter(final Class<?> sourceType, final Class<?> targetType, final Supplier<MethodHandles.Lookup> lookupSupplier) {
        final boolean isSourceTypeNativeArray = sourceType == NativeArray.class;
        final boolean isSourceTypeGeneric = !isSourceTypeNativeArray && sourceType.isAssignableFrom(NativeArray.class);
        if (isSourceTypeNativeArray || isSourceTypeGeneric) {
            final MethodHandle guard = isSourceTypeGeneric ? NashornLinker.IS_NATIVE_ARRAY : null;
            if (targetType.isArray()) {
                final MethodHandle mh = NashornLinker.ARRAY_CONVERTERS.get(targetType);
                MethodHandle mhWithLookup;
                if (mh.type().parameterCount() == 2) {
                    assert mh.type().parameterType(1) == SecureLookupSupplier.class;
                    mhWithLookup = Lookup.MH.insertArguments(mh, 1, new SecureLookupSupplier(getCurrentLookup(lookupSupplier)));
                }
                else {
                    mhWithLookup = mh;
                }
                return new GuardedInvocation(mhWithLookup, guard);
            }
            if (targetType == List.class) {
                return new GuardedInvocation(NashornLinker.TO_LIST, guard);
            }
            if (targetType == Deque.class) {
                return new GuardedInvocation(NashornLinker.TO_DEQUE, guard);
            }
            if (targetType == Queue.class) {
                return new GuardedInvocation(NashornLinker.TO_QUEUE, guard);
            }
            if (targetType == Collection.class) {
                return new GuardedInvocation(NashornLinker.TO_COLLECTION, guard);
            }
        }
        return null;
    }
    
    private static MethodHandle createArrayConverter(final Class<?> type) {
        assert type.isArray();
        final Class<?> componentType = type.getComponentType();
        CompilerConstants.Call converterCall;
        if (isComponentTypeAutoConvertibleFromFunction(componentType)) {
            converterCall = JSType.TO_JAVA_ARRAY_WITH_LOOKUP;
        }
        else {
            converterCall = JSType.TO_JAVA_ARRAY;
        }
        final MethodHandle typeBoundConverter = Lookup.MH.insertArguments(converterCall.methodHandle(), 1, componentType);
        return Lookup.MH.asType(typeBoundConverter, typeBoundConverter.type().changeReturnType(type));
    }
    
    private static boolean isComponentTypeAutoConvertibleFromFunction(final Class<?> targetType) {
        if (targetType.isArray()) {
            return isComponentTypeAutoConvertibleFromFunction(targetType.getComponentType());
        }
        return isAutoConvertibleFromFunction(targetType);
    }
    
    private static GuardedInvocation getMirrorConverter(final Class<?> sourceType, final Class<?> targetType) {
        if (targetType == Map.class || targetType == Bindings.class || targetType == JSObject.class || targetType == ScriptObjectMirror.class) {
            if (ScriptObject.class.isAssignableFrom(sourceType)) {
                return new GuardedInvocation(NashornLinker.CREATE_MIRROR);
            }
            if (sourceType.isAssignableFrom(ScriptObject.class) || sourceType.isInterface()) {
                return new GuardedInvocation(NashornLinker.CREATE_MIRROR, NashornLinker.IS_SCRIPT_OBJECT);
            }
        }
        return null;
    }
    
    private static boolean isAutoConvertibleFromFunction(final Class<?> clazz) {
        return isAbstractClass(clazz) && !ScriptObject.class.isAssignableFrom(clazz) && JavaAdapterFactory.isAutoConvertibleFromFunction(clazz);
    }
    
    static boolean isAbstractClass(final Class<?> clazz) {
        return Modifier.isAbstract(clazz.getModifiers()) && !clazz.isArray();
    }
    
    @Override
    public Comparison compareConversion(final Class<?> sourceType, final Class<?> targetType1, final Class<?> targetType2) {
        if (sourceType == NativeArray.class) {
            if (isArrayPreferredTarget(targetType1)) {
                if (!isArrayPreferredTarget(targetType2)) {
                    return Comparison.TYPE_1_BETTER;
                }
            }
            else if (isArrayPreferredTarget(targetType2)) {
                return Comparison.TYPE_2_BETTER;
            }
            if (targetType1.isArray()) {
                if (!targetType2.isArray()) {
                    return Comparison.TYPE_1_BETTER;
                }
            }
            else if (targetType2.isArray()) {
                return Comparison.TYPE_2_BETTER;
            }
        }
        if (ScriptObject.class.isAssignableFrom(sourceType)) {
            if (targetType1.isInterface()) {
                if (!targetType2.isInterface()) {
                    return Comparison.TYPE_1_BETTER;
                }
            }
            else if (targetType2.isInterface()) {
                return Comparison.TYPE_2_BETTER;
            }
        }
        return Comparison.INDETERMINATE;
    }
    
    private static boolean isArrayPreferredTarget(final Class<?> clazz) {
        return clazz == List.class || clazz == Collection.class || clazz == Queue.class || clazz == Deque.class;
    }
    
    private static MethodHandle asReturning(final MethodHandle mh, final Class<?> nrtype) {
        return mh.asType(mh.type().changeReturnType(nrtype));
    }
    
    private static boolean isNashornTypeOrUndefined(final Object obj) {
        return obj instanceof ScriptObject || obj instanceof Undefined;
    }
    
    private static Object createMirror(final Object obj) {
        return (obj instanceof ScriptObject) ? ScriptUtils.wrap(obj) : obj;
    }
    
    private static boolean isFunction(final Object obj) {
        return obj instanceof ScriptFunction || (obj instanceof ScriptObjectMirror && ((ScriptObjectMirror)obj).isFunction());
    }
    
    private static MethodHandle findOwnMH(final String name, final Class<?> rtype, final Class<?>... types) {
        return Lookup.MH.findStatic(MethodHandles.lookup(), NashornLinker.class, name, Lookup.MH.type(rtype, types));
    }
    
    static {
        GET_LOOKUP_PERMISSION_CONTEXT = AccessControlContextFactory.createAccessControlContext("dynalink.getLookup");
        ARRAY_CONVERTERS = new ClassValue<MethodHandle>() {
            @Override
            protected MethodHandle computeValue(final Class<?> type) {
                return NashornLinker.createArrayConverter(type);
            }
        };
        IS_SCRIPT_OBJECT = Guards.isInstance(ScriptObject.class, Lookup.MH.type(Boolean.TYPE, Object.class));
        IS_FUNCTION = findOwnMH("isFunction", Boolean.TYPE, Object.class);
        IS_NATIVE_ARRAY = Guards.isOfClass(NativeArray.class, Lookup.MH.type(Boolean.TYPE, Object.class));
        IS_NASHORN_OR_UNDEFINED_TYPE = findOwnMH("isNashornTypeOrUndefined", Boolean.TYPE, Object.class);
        CREATE_MIRROR = findOwnMH("createMirror", Object.class, Object.class);
        final MethodHandle listAdapterCreate = new jdk.dynalink.linker.support.Lookup(MethodHandles.lookup()).findStatic(ListAdapter.class, "create", MethodType.methodType(ListAdapter.class, Object.class));
        TO_COLLECTION = asReturning(listAdapterCreate, Collection.class);
        TO_DEQUE = asReturning(listAdapterCreate, Deque.class);
        TO_LIST = asReturning(listAdapterCreate, List.class);
        TO_QUEUE = asReturning(listAdapterCreate, Queue.class);
    }
}
