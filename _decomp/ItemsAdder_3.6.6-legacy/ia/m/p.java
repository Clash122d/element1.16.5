// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.world.WorldSaveEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.Bukkit;
import java.util.Iterator;
import dev.lone.itemsadder.Main;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.bukkit.ChatColor;
import java.util.logging.Level;
import lonelibs.dev.lone.fastnbt.nms.nbt.NFile;
import java.io.File;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import java.util.Collections;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import java.util.Map;

public class P extends N implements U
{
    protected final Map<UUID, Q> cu;
    long cv;
    
    public P(final Plugin plugin, final G g) {
        super(plugin, g);
        this.cu = Collections.synchronizedMap(new HashMap<UUID, Q>());
        this.cv = 0L;
        sf.a((Listener)this, plugin);
    }
    
    @Override
    public void p(final Player player) {
        final File file = new File(G.aa + "players/stats/" + player.getUniqueId().toString() + ".nbt");
        try {
            this.cu.put(player.getUniqueId(), new Q(new NFile(file)));
        }
        catch (final Exception ex) {
            this.cr.getLogger().log(Level.SEVERE, ChatColor.RED + "Error loading player stats file '" + player.getName() + "' " + ChatColor.AQUA + player.getUniqueId() + ChatColor.RED + ": " + ChatColor.YELLOW + ex.getMessage());
            ex.printStackTrace();
            try {
                final File file2 = new File(G.aa + "players/stats/" + player.getUniqueId().toString() + ".nbt");
                FileUtils.moveFile(file, new File(G.aa + "players/stats/corrupted/" + player.getUniqueId().toString() + "___" + System.currentTimeMillis() + ".nbt"));
                this.cu.put(player.getUniqueId(), new Q(new NFile(file2)));
                this.cr.getLogger().log(Level.SEVERE, "Moved corrupted file to 'corrupted' folder and re-generated new one.");
            }
            catch (final Exception ex2) {
                this.cr.getLogger().log(Level.SEVERE, ChatColor.RED + "Error Re-generating player stats file '" + player.getName() + "' " + ChatColor.AQUA + player.getUniqueId().toString() + ChatColor.RED + ": " + ChatColor.YELLOW + ex2.getMessage());
                ex2.printStackTrace();
            }
        }
    }
    
    @Override
    public boolean q(final Player player) {
        return this.cu.containsKey(player.getUniqueId());
    }
    
    @Override
    public boolean b(final Player player, final String s) {
        return this.cu.get(player.getUniqueId()).cw.hasKey(s);
    }
    
    @Override
    public void a(final Player player, final String s, final int n) {
        if (!this.q(player)) {
            return;
        }
        final Q q = this.cu.get(player.getUniqueId());
        final NFile cw = q.cw;
        if (cw.getInt(s) == n) {
            return;
        }
        q.h(true);
        cw.setInt(s, n);
    }
    
    @Override
    public void c(final Player player, final String s) {
        if (!this.q(player)) {
            return;
        }
        final Q q = this.cu.get(player.getUniqueId());
        final NFile cw = q.cw;
        q.h(true);
        cw.setInt(s, cw.getInt(s) + 1);
    }
    
    @Override
    public void d(final Player player, final String s) {
        if (!this.q(player)) {
            return;
        }
        final Q q = this.cu.get(player.getUniqueId());
        final NFile cw = q.cw;
        q.h(true);
        cw.setInt(s, cw.getInt(s) - 1);
    }
    
    @Override
    public int b(final Player player, final String s, final int n) {
        if (!this.q(player)) {
            return n;
        }
        final NFile cw = this.cu.get(player.getUniqueId()).cw;
        if (cw.hasKey(s)) {
            return cw.getInt(s);
        }
        return n;
    }
    
    @Override
    public void a(final Player player, final String s, final float n) {
        if (!this.q(player)) {
            return;
        }
        final Q q = this.cu.get(player.getUniqueId());
        final NFile cw = q.cw;
        if (cw.getFloat(s) == n) {
            return;
        }
        q.h(true);
        cw.setFloat(s, n);
    }
    
    @Override
    public float b(final Player player, final String s, final float n) {
        if (!this.q(player)) {
            return n;
        }
        final NFile cw = this.cu.get(player.getUniqueId()).cw;
        if (cw.hasKey(s)) {
            return cw.getFloat(s);
        }
        return n;
    }
    
    @Override
    public int e(final Player player, final String s) {
        return this.cu.get(player.getUniqueId()).cw.getInt(s);
    }
    
    @Override
    void a(final UUID uuid) {
        final Q q = this.cu.get(uuid);
        if (q != null) {
            if (!q.P()) {
                return;
            }
            rA.c(() -> {
                try {
                    q2.h(false);
                    q2.cw.save();
                    this.cu.remove(uuid2);
                }
                catch (final IOException ex) {
                    ru.a("Error saving player stats: " + uuid2, (Throwable)ex);
                }
            });
        }
    }
    
    @Override
    public void O() {
        int n = 0;
        for (Map.Entry<K, Q> entry : this.cu.entrySet()) {
            try {
                final Q q = entry.getValue();
                if (!q.P()) {
                    continue;
                }
                q.cw.save();
            }
            catch (final IOException ex) {
                ru.a("Error saving player stats: " + entry.getKey(), (Throwable)ex);
            }
            ++n;
        }
        if (Main.Aw.cP("debug.player-stats.log-save")) {
            ru.dT(ChatColor.YELLOW + "Saved " + n + " player stats files");
        }
    }
    
    @Override
    public void g(final boolean b) {
        if (b) {
            Bukkit.getServer().getScheduler().runTaskAsynchronously(this.cr, this::O);
        }
        else {
            this.O();
        }
    }
    
    @EventHandler
    void b(final PlayerQuitEvent playerQuitEvent) {
        this.a(playerQuitEvent.getPlayer().getUniqueId());
    }
    
    @EventHandler
    void a(final WorldSaveEvent worldSaveEvent) {
        if (System.currentTimeMillis() - this.cv <= 10000L) {
            return;
        }
        this.cv = System.currentTimeMillis();
        this.g(true);
    }
    
    @EventHandler
    void a(final PluginDisableEvent pluginDisableEvent) {
        if (!pluginDisableEvent.getPlugin().getName().equals(this.cr.getName())) {
            return;
        }
        this.O();
    }
}
