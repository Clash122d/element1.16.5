// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib;

import org.by1337.blib.command.CommandUtil;
import org.by1337.blib.factory.PacketFactory;
import java.util.logging.Logger;
import org.by1337.blib.world.entity.PacketEntity;
import org.by1337.blib.world.BLocation;
import org.by1337.blib.factory.PacketEntityFactory;
import org.jetbrains.annotations.NotNull;

public final class BLib
{
    private static Api api;
    
    public static void setApi(@NotNull final Api api) {
        if (BLib.api != null) {
            throw new UnsupportedOperationException("Cannot redefine singleton Api");
        }
        BLib.api = api;
        BLib.api.getLogger().info("set api");
    }
    
    @NotNull
    public static PacketEntityFactory getPacketEntityFactory() {
        return BLib.api.getPacketEntityFactory();
    }
    
    @NotNull
    public static <T extends PacketEntity> T createPacketEntity(final BLocation location, final Class<T> entityClass) {
        return getPacketEntityFactory().create(location, entityClass);
    }
    
    @NotNull
    public static Logger getLogger() {
        return BLib.api.getLogger();
    }
    
    @NotNull
    public static PacketFactory getPacketFactory() {
        return BLib.api.getPacketFactory();
    }
    
    @NotNull
    public static CommandUtil getCommandUtil() {
        return BLib.api.getCommandUtil();
    }
    
    public static void catchOp(@NotNull final String identifier) {
        BLib.api.getAsyncCatcher().catchOp(identifier);
    }
    
    @NotNull
    public static Api getApi() {
        return BLib.api;
    }
}
