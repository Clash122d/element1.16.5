// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Iterator;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.QuitEventListener;

public class GhostPlayerFix implements QuitEventListener
{
    private TAB tab;
    
    public GhostPlayerFix(final TAB tab) {
        this.tab = tab;
    }
    
    @Override
    public void onQuit(final TabPlayer disconnectedPlayer) {
        this.tab.getCPUManager().runTaskLater(200, "removing players", this.getFeatureType(), UsageType.PLAYER_QUIT_EVENT, new Runnable() {
            @Override
            public void run() {
                for (final TabPlayer all : GhostPlayerFix.this.tab.getPlayers()) {
                    if (all == disconnectedPlayer) {
                        continue;
                    }
                    all.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER, new PacketPlayOutPlayerInfo.PlayerInfoData[] { new PacketPlayOutPlayerInfo.PlayerInfoData(disconnectedPlayer.getUniqueId()) }), GhostPlayerFix.this.getFeatureType());
                }
            }
        });
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.GHOST_PLAYER_FIX;
    }
}
