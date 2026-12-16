// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks.custom;

import org.bukkit.ChatColor;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.CanBendResult;
import com.projectkorra.projectkorra.event.AbilityCanBendCheckEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.UUID;
import java.util.List;
import org.bukkit.event.Listener;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class ProjectKorraHook extends PluginHook<DuelsPlugin> implements Listener
{
    public static final String NAME = "ProjectKorra";
    private static final List<UUID> ON_COUNTDOWN;
    
    public ProjectKorraHook(final DuelsPlugin plugin) {
        super(plugin, "ProjectKorra");
        if (!Bukkit.getPluginManager().isPluginEnabled("ProjectKorra")) {
            throw new RuntimeException("This version of " + this.getName() + " is not supported. Please try upgrading to the latest version.");
        }
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onAbilityCanBendCheckEvent(final AbilityCanBendCheckEvent e) {
        final Ability ability = e.getAbility();
        if (ability == null) {
            return;
        }
        final Player player = e.getPlayer();
        if (player == null) {
            return;
        }
        if (ProjectKorraHook.ON_COUNTDOWN.contains(player.getUniqueId())) {
            e.setResult((CanBendResult)DuelsCanBendType.DUELS);
        }
    }
    
    @Generated
    public static List<UUID> getON_COUNTDOWN() {
        return ProjectKorraHook.ON_COUNTDOWN;
    }
    
    static {
        ON_COUNTDOWN = new CopyOnWriteArrayList<UUID>();
    }
    
    public enum DuelsCanBendType implements CanBendResult
    {
        DUELS(false, String.valueOf(ChatColor.RED) + "\u0421\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c \u043e\u0442\u043a\u043b\u044e\u0447\u0435\u043d\u0430 \u0432 \u0434\u0443\u044d\u043b\u044f\u0445");
        
        private final boolean allowed;
        private String reason;
        
        @Generated
        private DuelsCanBendType(final boolean allowed, final String reason) {
            this.allowed = allowed;
            this.reason = reason;
        }
        
        @Generated
        public boolean isAllowed() {
            return this.allowed;
        }
        
        @Generated
        public String getReason() {
            return this.reason;
        }
        
        @Generated
        public void setReason(final String reason) {
            this.reason = reason;
        }
    }
}
