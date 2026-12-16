// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.hooks.permission;

import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import net.luckperms.api.model.user.User;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.event.context.ContextUpdateEvent;
import net.luckperms.api.event.group.GroupDataRecalculateEvent;
import java.util.function.Consumer;
import net.luckperms.api.event.user.UserDataRecalculateEvent;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.Bukkit;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.hooks.PluginHook;

public class LuckPermsHook extends PluginHook
{
    public LuckPermsHook(final AnimatedScoreboard plugin) {
        super(plugin);
    }
    
    @Override
    public String getName() {
        return "LuckPerms";
    }
    
    @Override
    public boolean canEnable() {
        return Bukkit.getPluginManager().isPluginEnabled(this.getName());
    }
    
    @Override
    public void enable() {
        final LuckPerms luckPerms = LuckPermsProvider.get();
        luckPerms.getEventBus().subscribe((Object)this.plugin, (Class)UserDataRecalculateEvent.class, (Consumer)this::onUserDataRecalculate);
        luckPerms.getEventBus().subscribe((Object)this.plugin, (Class)GroupDataRecalculateEvent.class, (Consumer)this::onGroupDataRecalculate);
        luckPerms.getEventBus().subscribe((Object)this.plugin, (Class)ContextUpdateEvent.class, (Consumer)this::onContextUpdate);
    }
    
    private void onUserDataRecalculate(final UserDataRecalculateEvent event) {
        final User user = event.getUser();
        this.attemptRecalculation(Bukkit.getPlayer(user.getUniqueId()));
    }
    
    private void onGroupDataRecalculate(final GroupDataRecalculateEvent event) {
        final String permission = "group." + event.getGroup().getName();
        Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> {
            Bukkit.getOnlinePlayers().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Player player = iterator.next();
                if (!player.hasPermission(permission)) {
                    continue;
                }
                else {
                    this.attemptRecalculation(player);
                }
            }
        });
    }
    
    private void onContextUpdate(final ContextUpdateEvent event) {
        if (!(event.getSubject() instanceof Player)) {
            return;
        }
        this.attemptRecalculation((Player)event.getSubject());
    }
    
    private void attemptRecalculation(final Player player) {
        if (player == null || !player.isOnline()) {
            return;
        }
        final ScoreboardPlayer scoreboardPlayer = this.plugin.getScoreboardHandler().getPlayer(player);
        if (scoreboardPlayer != null) {
            scoreboardPlayer.recalculateScoreboard(player.getWorld());
        }
    }
}
