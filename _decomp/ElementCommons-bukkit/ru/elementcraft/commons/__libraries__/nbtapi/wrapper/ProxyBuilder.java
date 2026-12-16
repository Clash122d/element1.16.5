// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.wrapper;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.NBTHandler;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTType;
import java.lang.reflect.Proxy;
import ru.elementcraft.commons.__libraries__.nbtapi.NbtApiException;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import java.util.function.Function;
import java.lang.reflect.Method;
import java.util.Map;
import java.lang.reflect.InvocationHandler;

public class ProxyBuilder<T extends NBTProxy> implements InvocationHandler
{
    private static final Map<Method, Function<Arguments, Object>> METHOD_CACHE;
    private final Class<T> target;
    private final ReadWriteNBT nbt;
    private boolean readOnly;
    
    public ProxyBuilder(final ReadWriteNBT nbt, final Class<T> target) {
        if (!target.isInterface()) {
            throw new NbtApiException("A proxy can only be built from an interface! Check the wiki for examples.");
        }
        this.target = target;
        this.nbt = nbt;
    }
    
    public ProxyBuilder<T> readOnly() {
        this.readOnly = true;
        return this;
    }
    
    public T build() {
        final T inst = (T)Proxy.newProxyInstance(this.getClass().getClassLoader(), new Class[] { this.target }, this);
        inst.init();
        return inst;
    }
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        ProxyBuilder.METHOD_CACHE.computeIfAbsent(method, m -> createFunction((NBTProxy)proxy, m));
        return ProxyBuilder.METHOD_CACHE.get(method).apply(new Arguments(this.target, (NBTProxy)proxy, this.readOnly, this.nbt, args));
    }
    
    private static Function<Arguments, Object> createFunction(final NBTProxy proxy, final Method method) {
        if ("toString".equals(method.getName()) && method.getParameterCount() == 0 && method.getReturnType() == String.class) {
            return (Function<Arguments, Object>)(arguments -> arguments.nbt.toString());
        }
        if (method.isDefault()) {
            return (Function<Arguments, Object>)(arguments -> DefaultMethodInvoker.invokeDefault(arguments.target, arguments.proxy, method, arguments.args));
        }
        final NBTTarget.Type action = getAction(method);
        String fieldName = null;
        if (action == NBTTarget.Type.SET) {
            fieldName = getNBTName(proxy.getCasing(), method);
            return (Function<Arguments, Object>)(arguments -> {
                if (arguments.readOnly) {
                    throw new NbtApiException("Tried calling a set method on a read only object.");
                }
                else {
                    return setNBT(arguments.nbt, arguments.proxy, fieldName, arguments.args[0]);
                }
            });
        }
        if (action == NBTTarget.Type.GET) {
            final Class<?> retType = method.getReturnType();
            final String fieldName2 = getNBTName(proxy.getCasing(), method);
            if (retType.isInterface() && NBTProxy.class.isAssignableFrom(retType)) {
                return (Function<Arguments, Object>)(arguments -> {
                    if (arguments.nbt.hasTag(fieldName) && arguments.nbt.getType(fieldName) != NBTType.NBTTagCompound) {
                        new NbtApiException("Tried getting a '" + retType + "' proxy from the field '" + fieldName + "', but it's not a TagCompound!");
                        throw;
                    }
                    else {
                        return new ProxyBuilder<Object>(arguments.nbt.getOrCreateCompound(fieldName), retType).build();
                    }
                });
            }
            if (retType == ProxyList.class) {
                final Class<?> parameterType = (Class<?>)((ParameterizedType)method.getGenericReturnType()).getActualTypeArguments()[0];
                if (parameterType != null && parameterType.isInterface() && NBTProxy.class.isAssignableFrom(parameterType)) {
                    return (Function<Arguments, Object>)(arguments -> new ProxiedList(arguments.nbt.getCompoundList(fieldName), parameterType));
                }
            }
            final NBTHandler<Object> handler = proxy.getHandler(retType);
            if (handler != null) {
                return (Function<Arguments, Object>)(arguments -> handler.get(arguments.nbt, fieldName));
            }
            return (Function<Arguments, Object>)(arguments -> arguments.nbt.getOrNull(fieldName, retType));
        }
        else {
            if (action == NBTTarget.Type.HAS) {
                fieldName = getNBTName(proxy.getCasing(), method);
                return (Function<Arguments, Object>)(arguments -> arguments.nbt.hasTag(fieldName));
            }
            throw new IllegalArgumentException("The method '" + method.getName() + "' in '" + method.getDeclaringClass().getName() + "' can not be handled by the NBT-API. Please check the Wiki for examples!");
        }
    }
    
    private static NBTTarget.Type getAction(final Method method) {
        final NBTTarget target = method.getAnnotation(NBTTarget.class);
        if (target != null) {
            if (target.type() == NBTTarget.Type.HAS && method.getParameterCount() == 0 && method.getReturnType() == Boolean.TYPE) {
                return NBTTarget.Type.HAS;
            }
            if (target.type() == NBTTarget.Type.GET && method.getParameterCount() == 0) {
                return NBTTarget.Type.GET;
            }
            if (target.type() == NBTTarget.Type.SET && method.getParameterCount() == 1) {
                return NBTTarget.Type.SET;
            }
        }
        if (method.getName().startsWith("set") && method.getParameterCount() == 1) {
            return NBTTarget.Type.SET;
        }
        if (method.getName().startsWith("get") && method.getParameterCount() == 0) {
            return NBTTarget.Type.GET;
        }
        if (method.getName().startsWith("has") && method.getParameterCount() == 0 && method.getReturnType() == Boolean.TYPE) {
            return NBTTarget.Type.HAS;
        }
        return null;
    }
    
    private static String getNBTName(final Casing casing, final Method method) {
        final NBTTarget target = method.getAnnotation(NBTTarget.class);
        if (target != null) {
            return target.value();
        }
        return casing.convertString(method.getName().substring(3));
    }
    
    private static Object setNBT(final ReadWriteNBT nbt, final NBTProxy proxy, final String key, final Object value) {
        if (value == null) {
            nbt.removeKey(key);
        }
        else if (value instanceof Boolean) {
            nbt.setBoolean(key, (Boolean)value);
        }
        else if (value instanceof Byte) {
            nbt.setByte(key, (Byte)value);
        }
        else if (value instanceof Short) {
            nbt.setShort(key, (Short)value);
        }
        else if (value instanceof Integer) {
            nbt.setInteger(key, (Integer)value);
        }
        else if (value instanceof Long) {
            nbt.setLong(key, (Long)value);
        }
        else if (value instanceof Float) {
            nbt.setFloat(key, (Float)value);
        }
        else if (value instanceof Double) {
            nbt.setDouble(key, (Double)value);
        }
        else if (value instanceof byte[]) {
            nbt.setByteArray(key, (byte[])value);
        }
        else if (value instanceof int[]) {
            nbt.setIntArray(key, (int[])value);
        }
        else if (value instanceof long[]) {
            nbt.setLongArray(key, (long[])value);
        }
        else if (value instanceof String) {
            nbt.setString(key, (String)value);
        }
        else if (value instanceof UUID) {
            nbt.setUUID(key, (UUID)value);
        }
        else if (value.getClass().isEnum()) {
            nbt.setEnum(key, value);
        }
        else {
            final NBTHandler<Object> handler = proxy.getHandler(value.getClass());
            if (handler == null) {
                for (final NBTHandler<Object> nbth : proxy.getHandlers()) {
                    if (nbth.fuzzyMatch(value)) {
                        nbth.set(nbt, key, value);
                        return null;
                    }
                }
                throw new IllegalArgumentException("Tried setting an object of type '" + value.getClass().getName() + "'. This is not a supported NBT value. Please check the Wiki for examples!");
            }
            handler.set(nbt, key, value);
        }
        return null;
    }
    
    static {
        METHOD_CACHE = new ConcurrentHashMap<Method, Function<Arguments, Object>>();
    }
    
    private static class Arguments
    {
        Class<?> target;
        NBTProxy proxy;
        ReadWriteNBT nbt;
        Object[] args;
        boolean readOnly;
        
        public Arguments(final Class<?> target, final NBTProxy proxy, final boolean readOnly, final ReadWriteNBT nbt, final Object[] args) {
            this.target = target;
            this.proxy = proxy;
            this.nbt = nbt;
            this.args = args;
            this.readOnly = readOnly;
        }
    }
}
