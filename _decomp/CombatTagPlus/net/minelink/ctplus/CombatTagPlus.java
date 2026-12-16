// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus;

import lombok.Generated;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import net.minelink.ctplus.hook.Hook;
import net.minelink.ctplus.hook.WorldGuardHook;
import java.util.Iterator;
import net.minelink.ctplus.hook.EssentialsXHook;
import net.minelink.ctplus.task.SafeLogoutTask;
import net.minelink.ctplus.task.TagUpdateTask;
import net.minelink.ctplus.task.ForceFieldTask;
import net.minelink.ctplus.listener.EnderPearlListener;
import net.minelink.ctplus.listener.TagListener;
import net.minelink.ctplus.listener.PlayerListener;
import net.minelink.ctplus.listener.NpcListener;
import net.minelink.ctplus.listener.InstakillListener;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import net.minelink.ctplus.listener.ForceFieldListener;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import net.minelink.ctplus.util.BarUtils;
import net.minelink.ctplus.compat.api.NpcNameGenerator;
import net.minelink.ctplus.compat.api.NpcNameGeneratorFactory;
import net.minelink.ctplus.v1_16_R3.NpcPlayerHelperImpl;
import net.minelink.ctplus.compat.api.NpcPlayerHelper;
import net.minelink.ctplus.hook.HookManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class CombatTagPlus extends JavaPlugin
{
    private static CombatTagPlus instance;
    private final PlayerCache playerCache;
    private Settings settings;
    private HookManager hookManager;
    private TagManager tagManager;
    private NpcPlayerHelper npcPlayerHelper;
    private NpcManager npcManager;
    
    public CombatTagPlus() {
        this.playerCache = new PlayerCache();
    }
    
    public void onEnable() {
        (CombatTagPlus.instance = this).saveDefaultConfig();
        this.settings = new Settings(this);
        if (this.settings.isOutdated()) {
            this.settings.update();
            this.getLogger().info("Configuration file has been updated.");
        }
        this.npcPlayerHelper = new NpcPlayerHelperImpl();
        this.hookManager = new HookManager(this);
        this.tagManager = new TagManager(this);
        if (this.npcPlayerHelper != null) {
            this.npcManager = new NpcManager(this);
        }
        NpcNameGeneratorFactory.setNameGenerator(new NpcNameGeneratorImpl(this));
        this.integrateWorldGuard();
        BarUtils.init();
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.getPlayerCache().addPlayer(player);
        }
        Bukkit.getPluginManager().registerEvents((Listener)new ForceFieldListener(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new InstakillListener(this), (Plugin)this);
        if (this.getNpcManager() != null) {
            Bukkit.getPluginManager().registerEvents((Listener)new NpcListener(this), (Plugin)this);
        }
        Bukkit.getPluginManager().registerEvents((Listener)new PlayerListener(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new TagListener(this), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new EnderPearlListener((Plugin)this, this.tagManager), (Plugin)this);
        ForceFieldTask.run(this);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
            this.getTagManager().purgeExpired();
            TagUpdateTask.purgeFinished();
            SafeLogoutTask.purgeFinished();
            return;
        }, 3600L, 3600L);
        new EssentialsXHook(this.tagManager).setup((Plugin)this);
    }
    
    public void onDisable() {
        TagUpdateTask.cancelTasks(this);
    }
    
    private void integrateWorldGuard() {
        if (!this.getSettings().useWorldGuard()) {
            return;
        }
        final Plugin plugin = Bukkit.getPluginManager().getPlugin("WorldGuard");
        if (plugin == null) {
            return;
        }
        this.getHookManager().addHook(new WorldGuardHook());
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (cmd.getName().equals("ctplusreload")) {
            this.reloadConfig();
            this.getSettings().load();
            if (sender instanceof Player) {
                sender.sendMessage(String.valueOf(ChatColor.GREEN) + this.getName() + " config reloaded.");
            }
            this.getLogger().info("Config reloaded by " + sender.getName());
        }
        else if (cmd.getName().equals("combattagplus")) {
            if (!(sender instanceof Player)) {
                return false;
            }
            final UUID uniqueId = ((Player)sender).getUniqueId();
            final Tag tag = this.getTagManager().getTag(uniqueId);
            if (tag == null || tag.isExpired() || !this.getTagManager().isTagged(uniqueId)) {
                sender.sendMessage(this.getSettings().getCommandUntagMessage());
                return true;
            }
            final String duration = this.settings.formatDuration(tag.getTagDuration());
            sender.sendMessage(this.getSettings().getCommandTagMessage().replace("{time}", duration));
        }
        else if (cmd.getName().equals("ctpluslogout")) {
            if (!(sender instanceof Player)) {
                return false;
            }
            final Player player = (Player)sender;
            if (SafeLogoutTask.hasTask(player)) {
                return false;
            }
            SafeLogoutTask.run(this, player);
        }
        else if (cmd.getName().equals("ctplusuntag")) {
            if (args.length < 1) {
                sender.sendMessage(String.valueOf(ChatColor.RED) + "Please specify a player to untag");
                return true;
            }
            final Player player = this.getServer().getPlayer(args[0]);
            if (player == null || this.getNpcPlayerHelper().isNpc(player)) {
                sender.sendMessage(String.valueOf(ChatColor.RED) + args[0] + " is not currently online!");
                return true;
            }
            final UUID uniqueId2 = player.getUniqueId();
            if (this.getTagManager().untag(uniqueId2)) {
                sender.sendMessage(String.valueOf(ChatColor.GREEN) + "Successfully untagged " + player.getName());
            }
            else {
                sender.sendMessage(String.valueOf(ChatColor.GREEN) + player.getName() + " is already untagged.");
            }
        }
        return true;
    }
    
    @Generated
    public PlayerCache getPlayerCache() {
        return this.playerCache;
    }
    
    @Generated
    public Settings getSettings() {
        return this.settings;
    }
    
    @Generated
    public HookManager getHookManager() {
        return this.hookManager;
    }
    
    @Generated
    public TagManager getTagManager() {
        return this.tagManager;
    }
    
    @Generated
    public NpcPlayerHelper getNpcPlayerHelper() {
        return this.npcPlayerHelper;
    }
    
    @Generated
    public NpcManager getNpcManager() {
        return this.npcManager;
    }
    
    @Generated
    public static CombatTagPlus getInstance() {
        return CombatTagPlus.instance;
    }
}
