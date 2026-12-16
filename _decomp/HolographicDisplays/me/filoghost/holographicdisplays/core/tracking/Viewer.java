// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import me.filoghost.holographicdisplays.nms.common.IndividualTextPacketGroup;
import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.core.tick.CachedPlayer;

class Viewer
{
    private final CachedPlayer player;
    
    Viewer(final CachedPlayer player) {
        this.player = player;
    }
    
    public final Player getBukkitPlayer() {
        return this.player.getBukkitPlayer();
    }
    
    @Nullable
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public void sendPackets(final PacketGroup packetGroup) {
        packetGroup.sendTo(this.player.getBukkitPlayer());
    }
    
    public void sendIndividualPackets(final IndividualTextPacketGroup packetGroup, final String text) {
        packetGroup.sendTo(this.player.getBukkitPlayer(), text);
    }
}
