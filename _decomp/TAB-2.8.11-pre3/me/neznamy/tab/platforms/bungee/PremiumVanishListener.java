// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bungee;

import de.myzelyam.api.vanish.BungeePlayerShowEvent;
import net.md_5.bungee.event.EventHandler;
import java.util.Iterator;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.GlobalPlayerlist;
import de.myzelyam.api.vanish.BungeePlayerHideEvent;
import net.md_5.bungee.api.plugin.Listener;

public class PremiumVanishListener implements Listener
{
    @EventHandler
    public void a(final BungeePlayerHideEvent e) {
        final GlobalPlayerlist list = (GlobalPlayerlist)TAB.getInstance().getFeatureManager().getFeature("globalplayerlist");
        if (list == null) {
            return;
        }
        final TabPlayer vanished = TAB.getInstance().getPlayer(e.getPlayer().getUniqueId());
        for (final TabPlayer tabPlayer : TAB.getInstance().getPlayers()) {
            final TabPlayer all = tabPlayer;
            list.getClass();
            final boolean perm = tabPlayer.hasPermission("pv.see");
            if (all == vanished || perm) {
                if (!perm || !list.vanishedAsSpectators) {
                    continue;
                }
                all.sendCustomPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_GAME_MODE, new PacketPlayOutPlayerInfo.PlayerInfoData[] { new PacketPlayOutPlayerInfo.PlayerInfoData(vanished.getUniqueId(), PacketPlayOutPlayerInfo.EnumGamemode.SPECTATOR) }), TabFeature.GLOBAL_PLAYERLIST);
            }
            else {
                all.sendCustomPacket(list.getRemovePacket(vanished), TabFeature.GLOBAL_PLAYERLIST);
            }
        }
    }
    
    @EventHandler
    public void a(final BungeePlayerShowEvent e) {
        final GlobalPlayerlist list = (GlobalPlayerlist)TAB.getInstance().getFeatureManager().getFeature("globalplayerlist");
        if (list == null) {
            return;
        }
        final TabPlayer unvanished = TAB.getInstance().getPlayer(e.getPlayer().getUniqueId());
        for (final TabPlayer viewer : TAB.getInstance().getPlayers()) {
            if (list.shouldSee(viewer, unvanished)) {
                viewer.sendCustomPacket(list.getAddPacket(unvanished), TabFeature.GLOBAL_PLAYERLIST);
            }
        }
    }
}
