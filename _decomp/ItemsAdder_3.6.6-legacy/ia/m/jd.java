// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import com.comphenix.protocol.wrappers.EnumWrappers$ItemSlot;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.event.player.PlayerJoinEvent;
import java.util.function.Consumer;
import org.bukkit.entity.LivingEntity;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import com.comphenix.protocol.events.PacketAdapter;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.event.Listener;

public class jd implements Listener
{
    private static jd Gu;
    private boolean registered;
    static List<Player> Gv;
    static List<Integer> Gw;
    private PacketAdapter ou;
    
    public static jd jO() {
        if (jd.Gu == null) {
            jd.Gu = new jd();
        }
        return jd.Gu;
    }
    
    private void register() {
        this.registered = true;
        sf.b((Listener)this, (Plugin)Main.iU());
        ms.a((PacketListener)(this.ou = new je(this, new PacketAdapter$AdapterParameteters().plugin((Plugin)Main.iU()).types(new PacketType[] { PacketType$Play$Server.ENTITY_EQUIPMENT, PacketType$Play$Server.ENTITY_METADATA }))));
    }
    
    private void unregister() {
        this.registered = false;
        ms.b((PacketListener)this.ou);
    }
    
    public static void Z() {
        if (jd.Gu == null) {
            return;
        }
        jd.Gu.unregister();
        jd.Gu.gj();
    }
    
    public void aM(final Player player) {
        if (!this.registered) {
            this.register();
        }
        kL.ks().c((LivingEntity)player, true);
        mW.ba(player);
        jd.Gv.add(player);
        jd.Gw.add(player.getEntityId());
    }
    
    public void aN(final Player player) {
        jd.Gv.remove(player);
        jd.Gw.remove((Object)player.getEntityId());
        kL.ks().c((LivingEntity)player, false);
        mW.bb(player);
    }
    
    public void gj() {
        jd.Gv.forEach(this::aN);
        jd.Gv.clear();
    }
    
    @EventHandler
    private void a(final PlayerJoinEvent playerJoinEvent) {
        for (final Player player : jd.Gv) {
            kL.ks().c((LivingEntity)player, true);
            mW.ba(player);
        }
    }
    
    @EventHandler
    private void a(final PlayerQuitEvent playerQuitEvent) {
        final Player player = playerQuitEvent.getPlayer();
        jd.Gv.remove(player);
        jd.Gw.remove((Object)player.getEntityId());
    }
    
    @EventHandler
    private void a(final PlayerItemHeldEvent playerItemHeldEvent) {
        this.aO(playerItemHeldEvent.getPlayer());
    }
    
    @EventHandler
    private void a(final PlayerSwapHandItemsEvent playerSwapHandItemsEvent) {
        this.aO(playerSwapHandItemsEvent.getPlayer());
    }
    
    private void aO(final Player player) {
        if (jd.Gv.contains(player)) {
            rA.b(() -> {
                mW.i(player2, false);
                aP(player2);
            }, 2L);
        }
    }
    
    private static void aP(final Player player) {
        a(player, EnumWrappers$ItemSlot.MAINHAND);
        a(player, EnumWrappers$ItemSlot.OFFHAND);
    }
    
    private static void a(final Player player, final EnumWrappers$ItemSlot enumWrappers$ItemSlot) {
        final ni a = mW.a(player, enumWrappers$ItemSlot, null);
        if (a == null) {
            return;
        }
        ms.a(a.kO().getHandle(), true);
        a.bk(player);
    }
    
    static {
        jd.Gv = new ArrayList<Player>();
        jd.Gw = new ArrayList<Integer>();
    }
}
