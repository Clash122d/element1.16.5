// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal;

import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import java.lang.reflect.Method;
import org.apiguardian.api.API;
import java.util.function.Function;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class BukkitBackwardsBrigadierSenderMapper<C, S> implements Function<C, S>
{
    private static final Class<?> VANILLA_COMMAND_WRAPPER_CLASS;
    private static final Method GET_LISTENER_METHOD;
    private final SenderMapper<?, C> senderMapper;
    
    public BukkitBackwardsBrigadierSenderMapper(final SenderMapper<?, C> senderMapper) {
        this.senderMapper = senderMapper;
    }
    
    @Override
    public S apply(final C cloud) {
        try {
            return (S)BukkitBackwardsBrigadierSenderMapper.GET_LISTENER_METHOD.invoke(null, this.senderMapper.reverse(cloud));
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        VANILLA_COMMAND_WRAPPER_CLASS = CraftBukkitReflection.needOBCClass("command.VanillaCommandWrapper");
        GET_LISTENER_METHOD = CraftBukkitReflection.needMethod(BukkitBackwardsBrigadierSenderMapper.VANILLA_COMMAND_WRAPPER_CLASS, "getListener", CommandSender.class);
    }
}
