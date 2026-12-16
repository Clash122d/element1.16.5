// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.tasks;

import lombok.Generated;
import java.util.Iterator;
import me.onlyfire.firefreeze.utils.ColorUtil;
import java.util.concurrent.TimeUnit;
import java.time.temporal.Temporal;
import java.time.Duration;
import me.onlyfire.firefreeze.objects.FreezeProfile;
import org.bukkit.plugin.Plugin;
import java.time.Instant;
import org.bukkit.entity.Player;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.scheduler.BukkitRunnable;

public class AnydeskTask extends BukkitRunnable
{
    private boolean accepted;
    private Firefreeze plugin;
    private Player frozen;
    private String message;
    private Instant instThen;
    
    public AnydeskTask(final Player player) {
        this.accepted = false;
        this.plugin = Firefreeze.getInstance();
        this.frozen = player;
        this.message = "";
        this.instThen = Instant.now();
        this.runTaskTimerAsynchronously((Plugin)this.plugin, 0L, 3L);
    }
    
    public void run() {
        if (this.frozen != null) {
            final FreezeProfile profile = new FreezeProfile(this.frozen);
            final Instant now = Instant.now();
            final Duration duration = Duration.between(this.instThen, now);
            final long seconds = duration.getSeconds();
            final long limit = TimeUnit.MINUTES.toSeconds(this.plugin.getConfigFile().getInt("freeze_methods.anydesk_task.minutes_to_give"));
            if (this.accepted) {
                for (Player pl : this.plugin.getServer().getOnlinePlayers()) {
                    if (pl.hasPermission("firefreeze.staff")) {
                        pl.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("anydesk_task.accepted").replace("{PLAYER}", this.frozen.getName()).replace("{ID}", this.message)));
                    }
                }
                this.cancel();
            }
            if (seconds > limit) {
                if (!this.accepted) {
                    for (Player pl : this.plugin.getServer().getOnlinePlayers()) {
                        if (pl.hasPermission("firefreeze.staff")) {
                            pl.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("anydesk_task.refused").replace("{PLAYER}", this.frozen.getName())));
                        }
                    }
                }
                this.cancel();
            }
            if (profile.isFrozen()) {
                final char[] chars = this.message.toCharArray();
                final StringBuilder builder = new StringBuilder();
                for (final char c : chars) {
                    if (Character.isDigit(c)) {
                        builder.append(c);
                    }
                }
                final String id = builder.toString();
                final boolean hasId = id.toCharArray().length > 8;
                if (this.message.contains("@ad") || hasId) {
                    if (!this.accepted) {
                        for (Player pl2 : this.plugin.getServer().getOnlinePlayers()) {
                            if (pl2.hasPermission("firefreeze.staff")) {
                                pl2.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("anydesk_task.accepted").replace("{PLAYER}", this.frozen.getName()).replace("{ID}", this.message)));
                            }
                        }
                    }
                    this.accepted = true;
                    this.cancel();
                }
            }
            else {
                this.cancel();
            }
        }
        else {
            this.cancel();
        }
    }
    
    @Generated
    public void setMessage(final String message) {
        this.message = message;
    }
}
