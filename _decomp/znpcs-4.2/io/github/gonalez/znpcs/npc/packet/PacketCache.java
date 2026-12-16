// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import java.lang.annotation.Annotation;
import java.util.function.Function;
import java.util.Set;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.lang.reflect.Method;
import com.google.common.collect.ImmutableMap;

public class PacketCache
{
    protected static final ImmutableMap<Method, PacketValue> VALUE_LOOKUP_BY_NAME;
    private final Map<String, Object> packetResultCache;
    private final Packet proxyInstance;
    
    public PacketCache(final Packet packet) {
        this.packetResultCache = new ConcurrentHashMap<String, Object>();
        this.proxyInstance = this.newProxyInstance(packet);
    }
    
    public PacketCache() {
        this(PacketFactory.PACKET_FOR_CURRENT_VERSION);
    }
    
    public Packet getProxyInstance() {
        return this.proxyInstance;
    }
    
    protected Packet newProxyInstance(final Packet packet) {
        return (Packet)Proxy.newProxyInstance(packet.getClass().getClassLoader(), new Class[] { Packet.class }, new PacketHandler(this, packet));
    }
    
    private Object getOrCache(final Packet instance, final Method method, final Object[] args) {
        if (!PacketCache.VALUE_LOOKUP_BY_NAME.containsKey((Object)method)) {
            throw new IllegalStateException("value not found for method: " + method.getName());
        }
        final PacketValue packetValue = (PacketValue)PacketCache.VALUE_LOOKUP_BY_NAME.get((Object)method);
        final String keyString = packetValue.valueType().resolve(packetValue.keyName(), args);
        return this.packetResultCache.computeIfAbsent(keyString, o -> {
            try {
                return method.invoke(instance, args);
            }
            catch (final InvocationTargetException | IllegalAccessException operationException) {
                throw new AssertionError("can't invoke method: " + method.getName(), (Throwable)operationException);
            }
        });
    }
    
    public void flushCache(final String... strings) {
        final Set<Map.Entry<String, Object>> set = this.packetResultCache.entrySet();
        for (final String string : strings) {
            set.removeIf(entry -> entry.getKey().startsWith(string));
        }
    }
    
    public void flushCache() {
        this.flushCache((String[])PacketCache.VALUE_LOOKUP_BY_NAME.values().stream().map(PacketValue::keyName).toArray(String[]::new));
    }
    
    static {
        final ImmutableMap.Builder<Method, PacketValue> methodPacketValueBuilder = (ImmutableMap.Builder<Method, PacketValue>)ImmutableMap.builder();
        for (final Method method : Packet.class.getMethods()) {
            if (method.isAnnotationPresent(PacketValue.class)) {
                methodPacketValueBuilder.put((Object)method, (Object)method.getAnnotation(PacketValue.class));
            }
        }
        VALUE_LOOKUP_BY_NAME = methodPacketValueBuilder.build();
    }
    
    private static class PacketHandler implements InvocationHandler
    {
        private final PacketCache packetCache;
        private final Packet packets;
        
        public PacketHandler(final PacketCache packetCache, final Packet packets) {
            this.packetCache = packetCache;
            this.packets = packets;
        }
        
        @Override
        public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
            if (PacketCache.VALUE_LOOKUP_BY_NAME.containsKey((Object)method)) {
                return this.packetCache.getOrCache(this.packets, method, args);
            }
            return method.invoke(this.packets, args);
        }
    }
}
