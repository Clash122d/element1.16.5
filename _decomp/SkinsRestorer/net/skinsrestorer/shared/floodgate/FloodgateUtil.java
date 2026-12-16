// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.floodgate;

import java.util.function.Consumer;
import org.geysermc.floodgate.api.event.skin.SkinApplyEvent;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shadow.injector.Injector;
import org.geysermc.floodgate.api.FloodgateApi;
import java.util.UUID;

public class FloodgateUtil
{
    public static boolean isFloodgateBedrockPlayer(final UUID uuid) {
        try {
            return FloodgateApi.getInstance().isFloodgateId(uuid);
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    public static void registerListener(final Injector injector) {
        final SRLogger logger = injector.getSingleton(SRLogger.class);
        try {
            FloodgateApi.getInstance().getEventBus().subscribe((Class)SkinApplyEvent.class, (Consumer)injector.getSingleton(FloodgateListener.class));
            logger.info("Floodgate skin listener registered");
        }
        catch (final Throwable t) {
            logger.severe("Failed to register Floodgate skin listener (Is floodgate and SkinsRestorer up to date?)", t);
        }
    }
}
