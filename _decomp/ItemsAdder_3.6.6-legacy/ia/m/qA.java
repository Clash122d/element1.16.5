// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerResourcePackStatusEvent$Status;
import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.PacketType$Configuration$Server;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.PacketType;
import lonelibs.dev.lone.fastnbt.nms.Version;
import dev.lone.itemsadder.Main;
import com.comphenix.protocol.events.PacketListener;

public class qa implements U
{
    private final boolean Qk;
    private boolean Ql;
    public final boolean Qm;
    private PacketListener Qn;
    private final qf Qo;
    
    public qa(final qf qo) {
        this.Qn = null;
        this.Qo = qo;
        this.Qk = Main.Aw.cP("resource-pack.notify-other-plugins-interfering");
        this.Qm = Main.Aw.cP("resource-pack.apply-on-join");
        PacketType[] array = null;
        if (Version.isOlderThan(Version.v1_20_R2)) {
            array = new PacketType[] { PacketType$Play$Server.RESOURCE_PACK_SEND };
        }
        try {
            if (Version.isAtLeast(Version.v1_20_R2)) {
                array = new PacketType[] { PacketType$Play$Server.ADD_RESOURCE_PACK, PacketType$Configuration$Server.ADD_RESOURCE_PACK };
            }
        }
        catch (final Throwable t) {}
        if (array != null) {
            this.Qn = (PacketListener)new qb(this, (Plugin)Main.iU(), ListenerPriority.HIGHEST, array, qo);
        }
    }
    
    public void register(final Plugin plugin) {
        sf.a((Listener)this, plugin);
        ms.a(this.Qn);
    }
    
    @Override
    public void unregister() {
        sf.a((Listener)this);
        ms.b(this.Qn);
    }
    
    @EventHandler
    public void c(final PlayerJoinEvent playerJoinEvent) {
        if (this.Qo.QO instanceof qM) {
            return;
        }
        this.Qo.QO.f(playerJoinEvent);
    }
    
    @EventHandler
    public void a(final PlayerResourcePackStatusEvent playerResourcePackStatusEvent) {
        switch (qc.Qr[playerResourcePackStatusEvent.getStatus().ordinal()]) {
            case 1: {
                this.Qo.a(playerResourcePackStatusEvent.getPlayer(), qh.PLAYER_DOWNLOADING);
                this.Qo.QM.bw(playerResourcePackStatusEvent.getPlayer());
                break;
            }
            case 2: {
                if (Main.Aw.cP("resource-pack.kick-player-on-decline") && !playerResourcePackStatusEvent.getPlayer().hasPermission("ia.resourcepack.bypasskick")) {
                    playerResourcePackStatusEvent.getPlayer().kickPlayer(Main.Ax.dR("resourcepack-kick-declined"));
                }
                this.Qo.a(playerResourcePackStatusEvent.getPlayer(), qh.DECLINED);
                break;
            }
            case 3: {
                if (Main.Aw.cP("resource-pack.kick-player-on-fail") && !playerResourcePackStatusEvent.getPlayer().hasPermission("ia.resourcepack.bypasskick")) {
                    playerResourcePackStatusEvent.getPlayer().kickPlayer(Main.Ax.dR("resourcepack-error"));
                }
                this.Qo.a(playerResourcePackStatusEvent.getPlayer(), qh.FAILED_DOWNLOAD);
                break;
            }
            case 4: {
                this.Qo.a(playerResourcePackStatusEvent.getPlayer(), qh.INSTALLED);
                break;
            }
        }
        if (playerResourcePackStatusEvent.getStatus() != PlayerResourcePackStatusEvent$Status.ACCEPTED) {
            this.Qo.QM.bx(playerResourcePackStatusEvent.getPlayer());
        }
    }
    
    @EventHandler
    public void f(final PlayerQuitEvent playerQuitEvent) {
        this.Qo.bt(playerQuitEvent.getPlayer());
    }
}
