// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Iterator;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.PlayerInfoPacketListener;

public class SpectatorFix implements PlayerInfoPacketListener
{
    private TAB tab;
    private boolean allowBypass;
    
    public SpectatorFix(final TAB tab) {
        this.tab = tab;
        this.allowBypass = tab.getConfiguration().config.getBoolean("allow-spectator-bypass-permission", false);
    }
    
    @Override
    public void onPacketSend(final TabPlayer receiver, final PacketPlayOutPlayerInfo info) {
        if (this.allowBypass && receiver.hasPermission("tab.spectatorbypass")) {
            return;
        }
        if (info.action != PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_GAME_MODE && info.action != PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER) {
            return;
        }
        for (final PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData : info.entries) {
            if (playerInfoData.gameMode == PacketPlayOutPlayerInfo.EnumGamemode.SPECTATOR) {
                final TabPlayer changed = this.tab.getPlayerByTablistUUID(playerInfoData.uniqueId);
                if (changed == receiver) {
                    continue;
                }
                playerInfoData.gameMode = PacketPlayOutPlayerInfo.EnumGamemode.CREATIVE;
            }
        }
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.SPECTATOR_FIX;
    }
}
