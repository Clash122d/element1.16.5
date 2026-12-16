// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class CommandBuildContextSupplier
{
    private static final Class<?> COMMAND_BUILD_CONTEXT_CLASS;
    private static final Constructor<?> COMMAND_BUILD_CONTEXT_CTR;
    private static final Method CREATE_CONTEXT_METHOD;
    private static final Method GET_WORLD_DATA_METHOD;
    private static final Method GET_FEATURE_FLAGS_METHOD;
    private static final Class<?> REG_ACC_CLASS;
    private static final Class<?> MC_SERVER_CLASS;
    private static final Method GET_SERVER_METHOD;
    private static final Method REGISTRY_ACCESS;
    
    private CommandBuildContextSupplier() {
    }
    
    public static Object commandBuildContext() {
        if (CommandBuildContextSupplier.COMMAND_BUILD_CONTEXT_CTR != null) {
            try {
                final Object server = CommandBuildContextSupplier.GET_SERVER_METHOD.invoke(null, new Object[0]);
                return CommandBuildContextSupplier.COMMAND_BUILD_CONTEXT_CTR.newInstance(CommandBuildContextSupplier.REGISTRY_ACCESS.invoke(server, new Object[0]));
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
        if (CommandBuildContextSupplier.CREATE_CONTEXT_METHOD != null && CommandBuildContextSupplier.GET_WORLD_DATA_METHOD != null && CommandBuildContextSupplier.GET_FEATURE_FLAGS_METHOD != null) {
            try {
                final Object server = CommandBuildContextSupplier.GET_SERVER_METHOD.invoke(null, new Object[0]);
                final Object worldData = CommandBuildContextSupplier.GET_WORLD_DATA_METHOD.invoke(server, new Object[0]);
                final Object flags = CommandBuildContextSupplier.GET_FEATURE_FLAGS_METHOD.invoke(worldData, new Object[0]);
                return CommandBuildContextSupplier.CREATE_CONTEXT_METHOD.invoke(null, CommandBuildContextSupplier.REGISTRY_ACCESS.invoke(server, new Object[0]), flags);
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
        throw new IllegalStateException();
    }
    
    static {
        COMMAND_BUILD_CONTEXT_CLASS = CraftBukkitReflection.needMCClass("commands.CommandBuildContext");
        MC_SERVER_CLASS = CraftBukkitReflection.needNMSClassOrElse("MinecraftServer", "net.minecraft.server.MinecraftServer");
        Constructor<?> ctr;
        try {
            ctr = CommandBuildContextSupplier.COMMAND_BUILD_CONTEXT_CLASS.getDeclaredConstructors()[0];
        }
        catch (final Exception ex) {
            ctr = null;
        }
        COMMAND_BUILD_CONTEXT_CTR = ctr;
        if (CommandBuildContextSupplier.COMMAND_BUILD_CONTEXT_CTR == null) {
            final List<Method> matchingFactoryMethods = Arrays.stream(CommandBuildContextSupplier.COMMAND_BUILD_CONTEXT_CLASS.getDeclaredMethods()).filter(it -> it.getParameterCount() == 2 && CommandBuildContextSupplier.COMMAND_BUILD_CONTEXT_CLASS.isAssignableFrom(it.getReturnType()) && Modifier.isStatic(it.getModifiers())).collect((Collector<? super Method, ?, List<Method>>)Collectors.toList());
            if (matchingFactoryMethods.size() == 1) {
                CREATE_CONTEXT_METHOD = matchingFactoryMethods.get(0);
            }
            else {
                if (matchingFactoryMethods.size() <= 1) {
                    throw new IllegalStateException("Could not find CommandBuildContext factory method");
                }
                CREATE_CONTEXT_METHOD = matchingFactoryMethods.get(1);
            }
            final Class<?> worldDataCls = CraftBukkitReflection.firstNonNullOrThrow(() -> "Could not find WorldData class", CraftBukkitReflection.findMCClass("world.level.storage.SaveData"), CraftBukkitReflection.findMCClass("world.level.storage.WorldData"));
            GET_WORLD_DATA_METHOD = Arrays.stream(CommandBuildContextSupplier.MC_SERVER_CLASS.getDeclaredMethods()).filter(it -> it.getParameterCount() == 0 && !Modifier.isStatic(it.getModifiers()) && it.getReturnType().equals(worldDataCls)).findFirst().orElseThrow(() -> new IllegalStateException("Could not find MinecraftServer#getWorldData method"));
            final Class<?> featureFlagSetCls = CraftBukkitReflection.needMCClass("world.flag.FeatureFlagSet");
            GET_FEATURE_FLAGS_METHOD = Arrays.stream(worldDataCls.getDeclaredMethods()).filter(it -> it.getParameterCount() == 0 && it.getReturnType().equals(featureFlagSetCls) && !Modifier.isStatic(it.getModifiers())).findFirst().orElseThrow(() -> new IllegalStateException("Could not find enabledFeatures method"));
        }
        else {
            CREATE_CONTEXT_METHOD = null;
            GET_WORLD_DATA_METHOD = null;
            GET_FEATURE_FLAGS_METHOD = null;
        }
        REG_ACC_CLASS = ((CommandBuildContextSupplier.COMMAND_BUILD_CONTEXT_CTR != null) ? CommandBuildContextSupplier.COMMAND_BUILD_CONTEXT_CTR.getParameterTypes()[0] : CommandBuildContextSupplier.CREATE_CONTEXT_METHOD.getParameterTypes()[0]);
        REGISTRY_ACCESS = Arrays.stream(CommandBuildContextSupplier.MC_SERVER_CLASS.getDeclaredMethods()).filter(m -> CommandBuildContextSupplier.REG_ACC_CLASS.isAssignableFrom(m.getReturnType())).findFirst().orElseThrow(() -> new IllegalStateException("Cannot find MinecraftServer#registryAccess"));
        try {
            GET_SERVER_METHOD = CommandBuildContextSupplier.MC_SERVER_CLASS.getDeclaredMethod("getServer", (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
}
