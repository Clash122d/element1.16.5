// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtpcooldown.model;

import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import lombok.Generated;
import org.bukkit.potion.PotionEffectType;
import java.util.ArrayList;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.boss.BossBar;
import org.bukkit.scheduler.BukkitRunnable;
import ru.elementcraft.elementtpcooldown.JsonMessageBuilder;
import org.bukkit.boss.BarFlag;
import org.bukkit.entity.Entity;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import java.util.Optional;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.warps.Main;
import org.bukkit.Bukkit;
import java.util.Comparator;
import org.bukkit.potion.PotionEffect;
import java.util.List;
import org.bukkit.Sound;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import java.util.Set;
import ru.elementcraft.rtp.events.PlayerRTPEvent;
import net.ess3.api.events.UserTeleportHomeEvent;
import net.ess3.api.IUser;
import com.earth2me.essentials.User;
import net.essentialsx.api.v2.events.TeleportRequestResponseEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Arrays;
import java.util.Locale;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import java.util.function.Function;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import java.util.HashMap;
import java.util.UUID;
import java.util.Map;
import ru.elementcraft.elementtpcooldown.ElementTPCooldown;
import org.bukkit.event.Listener;

public class CooldownLogic implements Listener
{
    private final ElementTPCooldown plugin;
    private final Map<String, CommandGroup> commandGroups;
    private final Map<UUID, PlayerData> players;
    
    public CooldownLogic(final ElementTPCooldown plugin) {
        this.commandGroups = new HashMap<String, CommandGroup>();
        this.players = new HashMap<UUID, PlayerData>();
        this.plugin = plugin;
        this.loadConfig();
    }
    
    private void loadConfig() {
        final ConfigurationSection commandGroupsSection = this.plugin.getConfig().getConfigurationSection("command-groups");
        if (commandGroupsSection != null) {
            for (final String groupName : commandGroupsSection.getKeys(false)) {
                final ConfigurationSection groupSection = commandGroupsSection.getConfigurationSection(groupName);
                if (groupSection != null) {
                    final CommandGroup commandGroup = new CommandGroup(groupSection, this.plugin, this);
                    this.commandGroups.put(groupName, commandGroup);
                }
            }
        }
    }
    
    public PlayerData getOrCreatePlayerData(final UUID uuid) {
        return this.players.computeIfAbsent(uuid, PlayerData::new);
    }
    
    public boolean cancelAllCommands(final Player player) {
        final PlayerData playerData = this.getOrCreatePlayerData(player.getUniqueId());
        if (!playerData.isOnCooldown()) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("messages.not-teleport", "&c\u2022 &f\u0423 \u0432\u0430\u0441 \u043d\u0435\u0442\u0443 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430\u0446\u0438\u0439")));
            return false;
        }
        playerData.cancelTask();
        playerData.setCooldown(0);
        playerData.removeBossBar();
        return true;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerCommandPreprocess(final PlayerCommandPreprocessEvent event) {
        final Player player = event.getPlayer();
        final String fullCommand = event.getMessage().substring(1).toLowerCase(Locale.ROOT);
        final String[] commandArgs = fullCommand.split(" ");
        final String[] args = Arrays.copyOfRange(commandArgs, 1, commandArgs.length);
        final PlayerData playerData = this.getOrCreatePlayerData(player.getUniqueId());
        for (final CommandGroup group : this.commandGroups.values()) {
            for (final String cmd : group.getCommandsCooldown()) {
                if (fullCommand.startsWith(cmd) && group.handleCommand(player, playerData, fullCommand, args)) {
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onTeleportRequestResponseEvent(final TeleportRequestResponseEvent e) {
        if (e.isDeny()) {
            return;
        }
        final IUser requestee = e.getRequestee();
        if (requestee instanceof final User user) {
            final Player player = e.getRequester().getBase();
            final PlayerData playerData = this.getOrCreatePlayerData(player.getUniqueId());
            final ClassicTeleportHandler commandTeleportHandler = new ClassicTeleportHandler(e.getTpaRequest().getLocation());
            for (final CommandGroup group : this.commandGroups.values()) {
                if (group.getCommandsCooldown().contains("call_auto") && group.handleTeleportHandler(player, playerData, commandTeleportHandler)) {
                    e.setCancelled(true);
                    user.removeTpaRequest(e.getTpaRequest().getName());
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onUserTeleportHomeEvent(final UserTeleportHomeEvent e) {
        final Player player = e.getUser().getBase();
        final PlayerData playerData = this.getOrCreatePlayerData(player.getUniqueId());
        final ClassicTeleportHandler commandTeleportHandler = new ClassicTeleportHandler(e.getHomeLocation());
        for (final CommandGroup group : this.commandGroups.values()) {
            if (group.getCommandsCooldown().contains("home_auto") && group.handleTeleportHandler(player, playerData, commandTeleportHandler)) {
                e.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerRTPEvent(final PlayerRTPEvent e) {
        if (e.getBypassTeleportHandler()) {
            return;
        }
        final Player player = e.getPlayer();
        final PlayerData playerData = this.getOrCreatePlayerData(player.getUniqueId());
        final String pseudoCommand = "rtp_" + e.getRtpType().name().toLowerCase(Locale.ROOT) + "_auto";
        final TaskTeleportHandler taskTeleportHandler = new TaskTeleportHandler(e.getFutureTask());
        for (final CommandGroup group : this.commandGroups.values()) {
            if (group.getCommandsCooldown().contains(pseudoCommand) && group.handleTeleportHandler(player, playerData, taskTeleportHandler)) {
                e.setCancelled(true);
            }
        }
    }
    
    public boolean hasBypass(final Player player) {
        return player.hasPermission("tpcooldown.admin");
    }
    
    private static class CommandGroup
    {
        public static final Set<String> WARP_COMMANDS;
        private final ElementTPCooldown plugin;
        private final CooldownLogic cooldownLogic;
        private final boolean bossBarEnable;
        private final BarColor bossBarColor;
        private final BarStyle bossBarStyle;
        private final boolean titleEnable;
        private final String titleText;
        private final String subtitleText;
        private final boolean soundEnable;
        private final Sound sound;
        private final boolean effectsEnable;
        private final List<PotionEffect> effects;
        private final Map<Integer, Cooldown> cooldowns;
        private final int commandsArgs;
        private final List<String> commandsCooldown;
        private final String permission;
        
        public CommandGroup(final ConfigurationSection section, final ElementTPCooldown plugin, final CooldownLogic cooldownLogic) {
            this.plugin = plugin;
            this.cooldownLogic = cooldownLogic;
            final ConfigurationSection bossBarSection = section.getConfigurationSection("bossbar");
            this.bossBarEnable = bossBarSection.getBoolean("enable", false);
            this.bossBarColor = BarColor.valueOf(bossBarSection.getString("color", "WHITE").toUpperCase());
            this.bossBarStyle = BarStyle.valueOf(bossBarSection.getString("style", "SOLID").toUpperCase());
            final ConfigurationSection titleSection = section.getConfigurationSection("title");
            this.titleEnable = titleSection.getBoolean("enable", false);
            this.titleText = ChatColor.translateAlternateColorCodes('&', titleSection.getString("title-text", ""));
            this.subtitleText = ChatColor.translateAlternateColorCodes('&', titleSection.getString("subtitle-text", ""));
            this.soundEnable = section.getBoolean("sound-enable", false);
            this.sound = Sound.valueOf(section.getString("sound", "ENTITY_CREEPER_DEATH").toUpperCase());
            this.effectsEnable = section.getBoolean("effects-enable", false);
            this.effects = this.parseEffects(section.getStringList("effects"));
            this.cooldowns = new HashMap<Integer, Cooldown>();
            final ConfigurationSection cooldownSection = section.getConfigurationSection("cooldown");
            for (final String key : cooldownSection.getKeys(false)) {
                final ConfigurationSection permSection = cooldownSection.getConfigurationSection(key);
                final String permission = permSection.getString("permission");
                final int cooldown = permSection.getInt("cooldown");
                this.cooldowns.put(Integer.parseInt(key), new Cooldown(permission, cooldown));
            }
            this.commandsArgs = section.getInt("commands-args");
            this.commandsCooldown = section.getStringList("commands-cooldown");
            this.permission = section.getString("permission");
        }
        
        public boolean handleCommand(final Player player, final PlayerData playerData, final String command, final String[] args) {
            if (args.length < this.commandsArgs) {
                return false;
            }
            final CommandTeleportHandler commandTeleportHandler = new CommandTeleportHandler(command);
            final Optional<Map.Entry<Integer, Cooldown>> highestPriorityCooldown = this.cooldowns.entrySet().stream().filter(entry -> player.hasPermission(entry.getValue().permission())).max(Comparator.comparingInt(Map.Entry::getKey));
            final boolean hasBypass = this.cooldownLogic.hasBypass(player);
            if (!hasBypass) {
                final boolean hasPermission = this.permission == null || this.permission.isEmpty() || player.hasPermission(this.permission);
                if (!hasPermission) {
                    return false;
                }
                if (highestPriorityCooldown.isEmpty()) {
                    return false;
                }
            }
            final String reallyCommand = command.toLowerCase().split(" ")[0];
            if (CommandGroup.WARP_COMMANDS.contains(reallyCommand) && args.length > 0) {
                Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
                    final boolean hasWarp = Main.Companion.getApi().getWarpsRepository().findWarpByName(args[0].toLowerCase()) != null;
                    Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> {
                        if (hasWarp) {
                            if (hasBypass) {
                                this.executeCommand(player, commandTeleportHandler);
                            }
                            else {
                                this.startCooldown(player, playerData, commandTeleportHandler, highestPriorityCooldown.get().getValue().cooldown());
                            }
                        }
                        else {
                            commandTeleportHandler.onTeleport(player);
                        }
                    });
                    return;
                });
                return true;
            }
            if (hasBypass) {
                this.executeCommand(player, commandTeleportHandler);
                return true;
            }
            this.startCooldown(player, playerData, commandTeleportHandler, ((Cooldown)highestPriorityCooldown.get().getValue()).cooldown());
            return true;
        }
        
        public boolean handleTeleportHandler(final Player player, final PlayerData playerData, final TeleportHandler teleportHandler) {
            if (this.cooldownLogic.hasBypass(player)) {
                this.executeCommand(player, teleportHandler);
                return true;
            }
            final Optional<Map.Entry<Integer, Cooldown>> highestPriorityCooldown = this.cooldowns.entrySet().stream().filter(entry -> player.hasPermission(entry.getValue().permission())).max(Comparator.comparingInt(Map.Entry::getKey));
            if (highestPriorityCooldown.isPresent()) {
                this.startCooldown(player, playerData, teleportHandler, ((Cooldown)highestPriorityCooldown.get().getValue()).cooldown());
                return true;
            }
            return false;
        }
        
        private String parsePlaceholders(final String text, final int time) {
            return text.replace((CharSequence)"{cooldown}", "" + time).replace((CharSequence)"{time}", "" + time);
        }
        
        public void startCooldown(final Player player, final PlayerData playerData, final TeleportHandler teleportHandler, final int cooldownTime) {
            NBT.modifyPersistentData((Entity)player, readWriteNBT -> readWriteNBT.setLong("teleportCooldown", Long.valueOf(System.currentTimeMillis() + (cooldownTime + 1) * 1000L)));
            playerData.cancelTask();
            playerData.removeBossBar();
            playerData.setCooldown(cooldownTime);
            if (this.bossBarEnable) {
                final String bossbarMsgTemplate = this.plugin.getConfig().getString("messages.bossbar-msg");
                final String translatedBossbarMsgTemplate = ChatColor.translateAlternateColorCodes('&', bossbarMsgTemplate);
                final BossBar bossBar = Bukkit.createBossBar(this.parsePlaceholders(translatedBossbarMsgTemplate, playerData.getCooldown()), this.bossBarColor, this.bossBarStyle, new BarFlag[0]);
                bossBar.addPlayer(player);
                playerData.setBossBar(bossBar);
                player.sendMessage(this.parsePlaceholders(ChatColor.translateAlternateColorCodes('&', ElementTPCooldown.getInstance().getConfig().getString("messages.info-text", "")), playerData.getCooldown()));
                JsonMessageBuilder.sendCancelButton(player, this.plugin.getConfig().getString("cancel-button.text"));
                final BukkitTask bukkitTask = new BukkitRunnable() {
                    public void run() {
                        final int timeLeft = playerData.getCooldown();
                        if (timeLeft <= 1) {
                            playerData.removeBossBar();
                            playerData.setCooldown(0);
                            CommandGroup.this.executeCommand(player, teleportHandler);
                            this.cancel();
                            return;
                        }
                        playerData.setCooldown(timeLeft - 1);
                        bossBar.setTitle(CommandGroup.this.parsePlaceholders(translatedBossbarMsgTemplate, playerData.getCooldown()));
                        bossBar.setProgress((playerData.getCooldown() - 1.0) / cooldownTime);
                    }
                }.runTaskTimer((Plugin)this.plugin, 0L, 20L);
                playerData.setBukkitTask(bukkitTask);
                return;
            }
            final BukkitTask bukkitRunnable = new BukkitRunnable() {
                public void run() {
                    final int timeLeft = playerData.getCooldown();
                    if (timeLeft <= 1) {
                        CommandGroup.this.executeCommand(player, teleportHandler);
                        this.cancel();
                        return;
                    }
                    playerData.setCooldown(timeLeft - 1);
                }
            }.runTaskTimer((Plugin)this.plugin, 0L, 20L);
            playerData.setBukkitTask(bukkitRunnable);
        }
        
        private void executeCommand(final Player player, final TeleportHandler teleportHandler) {
            teleportHandler.onTeleport(player);
            if (this.titleEnable) {
                player.sendTitle(this.titleText, this.subtitleText, 10, 70, 20);
            }
            if (this.soundEnable) {
                player.playSound(player.getLocation(), this.sound, 1.0f, 1.0f);
            }
            if (this.effectsEnable) {
                for (final PotionEffect effect : this.effects) {
                    player.addPotionEffect(effect);
                }
            }
        }
        
        private List<PotionEffect> parseEffects(final List<String> effectsStrings) {
            final List<PotionEffect> effects = new ArrayList<PotionEffect>();
            for (final String effectString : effectsStrings) {
                final String[] parts = effectString.split(":");
                if (parts.length == 3) {
                    final PotionEffectType type = PotionEffectType.getByName(parts[0].toUpperCase());
                    final int duration = Integer.parseInt(parts[1]);
                    final int amplifier = Integer.parseInt(parts[2]);
                    effects.add(new PotionEffect(type, duration, amplifier));
                }
            }
            return effects;
        }
        
        @Generated
        public ElementTPCooldown getPlugin() {
            return this.plugin;
        }
        
        @Generated
        public CooldownLogic getCooldownLogic() {
            return this.cooldownLogic;
        }
        
        @Generated
        public boolean isBossBarEnable() {
            return this.bossBarEnable;
        }
        
        @Generated
        public BarColor getBossBarColor() {
            return this.bossBarColor;
        }
        
        @Generated
        public BarStyle getBossBarStyle() {
            return this.bossBarStyle;
        }
        
        @Generated
        public boolean isTitleEnable() {
            return this.titleEnable;
        }
        
        @Generated
        public String getTitleText() {
            return this.titleText;
        }
        
        @Generated
        public String getSubtitleText() {
            return this.subtitleText;
        }
        
        @Generated
        public boolean isSoundEnable() {
            return this.soundEnable;
        }
        
        @Generated
        public Sound getSound() {
            return this.sound;
        }
        
        @Generated
        public boolean isEffectsEnable() {
            return this.effectsEnable;
        }
        
        @Generated
        public List<PotionEffect> getEffects() {
            return this.effects;
        }
        
        @Generated
        public Map<Integer, Cooldown> getCooldowns() {
            return this.cooldowns;
        }
        
        @Generated
        public int getCommandsArgs() {
            return this.commandsArgs;
        }
        
        @Generated
        public List<String> getCommandsCooldown() {
            return this.commandsCooldown;
        }
        
        @Generated
        public String getPermission() {
            return this.permission;
        }
        
        static {
            WARP_COMMANDS = Set.of("warp", "tpwarp", "warptp", "warps", "tpwarps", "warpstp");
        }
    }
    
    record Cooldown(String permission, int cooldown) {}
    
    public static class CommandTeleportHandler implements TeleportHandler
    {
        private final String command;
        
        @Override
        public void onTeleport(final Player player) {
            Bukkit.dispatchCommand((CommandSender)player, this.command);
        }
        
        @Generated
        public CommandTeleportHandler(final String command) {
            this.command = command;
        }
    }
    
    public static class ClassicTeleportHandler implements TeleportHandler
    {
        private final Location location;
        
        @Override
        public void onTeleport(final Player player) {
            player.teleport(this.location);
        }
        
        @Generated
        public ClassicTeleportHandler(final Location location) {
            this.location = location;
        }
    }
    
    public static class TaskTeleportHandler implements TeleportHandler
    {
        private final Runnable task;
        
        @Override
        public void onTeleport(final Player player) {
            this.task.run();
        }
        
        @Generated
        public TaskTeleportHandler(final Runnable task) {
            this.task = task;
        }
    }
    
    public interface TeleportHandler
    {
        void onTeleport(final Player player);
    }
}
