// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.util.List;
import ru.elementcraft.commons.paper.area.Area;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.ProtocolLibrary;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import com.comphenix.protocol.events.PacketAdapter;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010	\u001a\u00020
                                                   J\u0010\u0010\u000b\u001a\u00020
                                                   2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u000e""" }, d2 = { "Lru/elementcraft/wgaddons/listener/PlayerPositionListener;", "Lcom/comphenix/protocol/events/PacketAdapter;", "plugin", "Lorg/bukkit/plugin/Plugin;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "setup", "", "onPacketReceiving", "event", "Lcom/comphenix/protocol/events/PacketEvent;", "element-wg-addons" })
public final class PlayerPositionListener extends PacketAdapter
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public PlayerPositionListener(@NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        super(plugin, ListenerPriority.LOWEST, new PacketType[] { PacketType.Play.Client.POSITION, PacketType.Play.Client.POSITION_LOOK });
        this.configurationProvider = configurationProvider;
    }
    
    public final void setup() {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)this);
    }
    
    public void onPacketReceiving(@NotNull final PacketEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (event.getPacketType() == PacketType.Play.Client.POSITION || event.getPacketType() == PacketType.Play.Client.POSITION_LOOK) {
            if (event.isCancelled()) {
                return;
            }
            if (!((Configuration)this.configurationProvider.get()).getFixTp().getEnabled()) {
                return;
            }
            final List locations = event.getPacket().getDoubles().getValues();
            final Double x = locations.get(0);
            final Double y = locations.get(1);
            final Double z = locations.get(2);
            final Player player = event.getPlayer();
            final int maxSize = ((Configuration)this.configurationProvider.get()).getFixTp().getMaxDistance();
            final Location location = player.getLocation();
            Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
            final Area area2;
            final Area area = area2 = new Area(location, maxSize, maxSize, maxSize);
            final World world = player.getWorld();
            Intrinsics.checkNotNullExpressionValue((Object)world, "getWorld(...)");
            if (!area2.contains(world, (int)(double)x, (int)(double)y, (int)(double)z)) {
                if (((Configuration)this.configurationProvider.get()).getFixTp().getShowMessage()) {
                    this.plugin.getLogger().warning("Player " + player.getName() + " tried to move further than his actual position on the server!");
                }
                event.setCancelled(true);
            }
        }
    }
}
