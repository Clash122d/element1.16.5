// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.managers;

import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.elementgift.menu.NamedMenuPage;
import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import ru.elementcraft.elementgift.listeners.GiftListener;
import org.bukkit.Bukkit;
import java.util.HashMap;
import java.util.HashSet;
import ru.elementcraft.elementgift.menu.GiftInventorySession;
import java.util.Map;
import org.bukkit.entity.Player;
import java.util.Set;
import ru.elementcraft.elementgift.ElementGift;

public class GiftManager
{
    private final ElementGift elementGift;
    private final Set<Player> loaded;
    private final Map<Player, GiftInventorySession> awaiting;
    
    public GiftManager(final ElementGift elementGift) {
        this.loaded = new HashSet<Player>();
        this.awaiting = new HashMap<Player, GiftInventorySession>();
        this.elementGift = elementGift;
        Bukkit.getPluginManager().registerEvents((Listener)new GiftListener(this), (Plugin)elementGift);
    }
    
    public void onResourcePackStatusChange(final Player player, final PlayerResourcePackStatusEvent.Status status) {
        if (status != PlayerResourcePackStatusEvent.Status.SUCCESSFULLY_LOADED) {
            return;
        }
        this.loaded.add(player);
        final GiftInventorySession session = this.awaiting.remove(player);
        if (session == null) {
            return;
        }
        this.giveGift(player, session);
    }
    
    public void onQuit(final Player player) {
        this.loaded.remove(player);
    }
    
    public void giveGift(final Player player, final GiftInventorySession session) {
        if (!this.loaded.contains(player)) {
            this.awaiting.put(player, session);
            return;
        }
        final NamedMenuPage page = new NamedMenuPage(session.getMenu());
        Bukkit.getScheduler().runTaskLater((Plugin)this.elementGift, () -> Menu.open((PluginPage)page, player, (InventorySession)session), 10L);
    }
}
