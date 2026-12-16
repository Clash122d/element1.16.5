// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.service;

import org.bukkit.World;
import org.bukkit.Location;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.paper.concurrent.BukkitThread;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/comets/service/CometLocationFindService;", "", "logger", "Lorg/slf4j/Logger;", "server", "Lorg/bukkit/Server;", "bukkitThread", "Lru/elementcraft/commons/paper/concurrent/BukkitThread;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "cometLocationValidateService", "Lru/elementcraft/comets/service/CometLocationValidateService;", "<init>", "(Lorg/slf4j/Logger;Lorg/bukkit/Server;Lru/elementcraft/commons/paper/concurrent/BukkitThread;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/comets/service/CometLocationValidateService;)V", "findLocation", "Lorg/bukkit/Location;", "generateRandomLocation", "element-comets" })
public final class CometLocationFindService
{
    @NotNull
    private final Logger logger;
    @NotNull
    private final Server server;
    @NotNull
    private final BukkitThread bukkitThread;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final CometLocationValidateService cometLocationValidateService;
    
    @Inject
    public CometLocationFindService(@NotNull final Logger logger, @NotNull final Server server, @NotNull final BukkitThread bukkitThread, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final CometLocationValidateService cometLocationValidateService) {
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)bukkitThread, "bukkitThread");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)cometLocationValidateService, "cometLocationValidateService");
        this.logger = logger;
        this.server = server;
        this.bukkitThread = bukkitThread;
        this.configurationProvider = configurationProvider;
        this.cometLocationValidateService = cometLocationValidateService;
    }
    
    @NotNull
    public final Location findLocation() {
        Location location;
        while (true) {
            location = this.generateRandomLocation();
            try {
                this.cometLocationValidateService.validateLocation(location);
            }
            catch (final InvalidLocationException e) {
                this.logger.info("Tried to select location {} but it is not valid because of {}", (Object)location, (Object)e.getMessage());
                continue;
            }
            break;
        }
        return location;
    }
    
    private final Location generateRandomLocation() {
        final int randomX = ((Configuration)this.configurationProvider.get()).getSpawn().getLocationX().random();
        final int randomZ = ((Configuration)this.configurationProvider.get()).getSpawn().getLocationZ().random();
        return (Location)this.bukkitThread.execute(CometLocationFindService::generateRandomLocation$lambda$0);
    }
    
    private static final Location generateRandomLocation$lambda$0(final CometLocationFindService this$0, final int $randomX, final int $randomZ) {
        final World world2;
        final World world = world2 = this$0.server.getWorld(((Configuration)this$0.configurationProvider.get()).getSpawn().getWorld());
        final double n = $randomX;
        final World world3 = world;
        final Double n2 = (world3 != null) ? Double.valueOf(world3.getHighestBlockYAt($randomX, $randomZ)) : null;
        Intrinsics.checkNotNull((Object)n2);
        return new Location(world2, n, (double)n2, (double)$randomZ);
    }
}
