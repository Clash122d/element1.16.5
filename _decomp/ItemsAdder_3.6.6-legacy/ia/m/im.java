// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.entity.Player;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.Material;
import java.util.Objects;
import org.bukkit.Bukkit;
import com.comphenix.protocol.wrappers.BlockPosition;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;

class iM extends PacketAdapter
{
    final /* synthetic */ iL Fk;
    
    iM(final iL fk, final Plugin plugin, final PacketType... array) {
        this.Fk = fk;
        super(plugin, array);
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        final Player player = packetEvent.getPlayer();
        final String[] array = (String[])packet.getStringArrays().read(0);
        final iN in = this.Fk.Fh.remove(player);
        final BlockPosition blockPosition = this.Fk.Fi.remove(player);
        if (in == null || blockPosition == null) {
            return;
        }
        packetEvent.setCancelled(true);
        if (!in.Fn.test(player, array) && in.Fo) {
            final BukkitScheduler scheduler = Bukkit.getScheduler();
            final Plugin plugin = this.plugin;
            final iN obj = in;
            Objects.requireNonNull(obj);
            scheduler.runTaskLater(plugin, obj::jF, 2L);
        }
        player.sendBlockChange(blockPosition.toLocation(player.getWorld()), Material.AIR.createBlockData());
    }
}
