// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar;

import org.bukkit.event.Listener;
import dev.norska.uar.update.JoinUpdateNotifier;
import org.bukkit.command.TabCompleter;
import dev.norska.uar.commands.UARTabComplete;
import org.bukkit.command.CommandExecutor;
import dev.norska.uar.commands.UARCommands;
import java.util.Objects;
import org.bukkit.command.PluginCommand;
import dev.norska.uar.bukkit.Metrics;
import java.util.Iterator;
import java.time.temporal.Temporal;
import java.time.temporal.ChronoUnit;
import java.time.LocalDateTime;
import dev.norska.uar.utils.WebhookSender;
import dev.norska.niridiumcolorapi.IridiumColorAPI;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import dev.norska.uar.perms.UARPermHandler;
import dev.norska.uar.tasks.UARAfterRestart;
import dev.norska.uar.tasks.UARCountdown;
import dev.norska.uar.tasks.UARRestartCommands;
import dev.norska.uar.ndev.NorskaUtils;
import dev.norska.uar.ndev.NorskaHandler;
import org.bukkit.plugin.java.JavaPlugin;

public class UltimateAutoRestart extends JavaPlugin
{
    public static Boolean premium;
    private static UltimateAutoRestart instance;
    private final NorskaHandler nHandler;
    private final NorskaUtils nUtils;
    private final UARRestartCommands restartUtils;
    private final UARCountdown taskScheduler;
    private final UARAfterRestart afterRestartTask;
    private final UARPermHandler permHandler;
    private final String proxyMessageChannel = "bukkit:uar";
    private int restartInSeconds;
    public String prefix;
    
    static {
        UltimateAutoRestart.premium = false;
    }
    
    public UltimateAutoRestart() {
        this.nHandler = new NorskaHandler();
        this.nUtils = new NorskaUtils();
        this.restartUtils = new UARRestartCommands(this);
        this.taskScheduler = new UARCountdown(this);
        this.afterRestartTask = new UARAfterRestart(this);
        this.permHandler = new UARPermHandler();
        UltimateAutoRestart.instance = this;
    }
    
    public static UltimateAutoRestart getInstance() {
        return UltimateAutoRestart.instance;
    }
    
    public void onEnable() {
        Bukkit.getMessenger().registerOutgoingPluginChannel((Plugin)this, this.getProxyMessageChannel());
        this.generateFiles();
        this.cache();
        this.getNHandler().getMessageFeedbackHandler().loadConsoleMessages();
        if (UltimateAutoRestart.premium) {
            this.prefix = (this.getNUtils().isAbove1_16() ? IridiumColorAPI.process("&8[<GRADIENT:9483FF>UltimateAutoRestart+</GRADIENT:FB9AF2>&8]") : IridiumColorAPI.process("&8[&dUltimateAutoRestart+&8]"));
            this.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("STARTUP_PREMIUM", this.prefix, this.getDescription().getVersion());
        }
        else {
            this.prefix = (this.getNUtils().isAbove1_16() ? IridiumColorAPI.process("&8[<GRADIENT:9483FF>UltimateAutoRestart</GRADIENT:FB9AF2>&8]") : IridiumColorAPI.process("&8[&dUltimateAutoRestart&8]"));
            this.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("STARTUP_FREE", this.prefix, this.getDescription().getVersion());
        }
        this.fetchAliases();
        this.checkForHooks();
        this.registerCommands();
        this.registerEvents();
        this.checkRestarts();
        this.checkUpdates();
        this.startMetricsService();
        this.afterRestartTask.startCounter();
        this.getNHandler().getMessageFeedbackHandler().loadTextComponents(this);
        this.getPermHandler().loadPerms();
        if (this.getNHandler().getCacheHandler().getWebhookEnabled() && this.getNHandler().getCacheHandler().getWebhook_SERVER_BACK_UP_enabled()) {
            WebhookSender.sendWebhook(UltimateAutoRestart.instance, "SERVER_BACK_UP");
        }
    }
    
    public void generateFiles() {
        this.getNHandler().getConfigurationHandler().generateFiles(UltimateAutoRestart.instance);
    }
    
    private void checkUpdates() {
        this.getNHandler().getUpdateHandler().checkForUpdates(UltimateAutoRestart.instance);
    }
    
    private void checkForHooks() {
        this.getNHandler().getHooksHandler().checkForHooks(UltimateAutoRestart.instance);
    }
    
    private void fetchAliases() {
        this.getNUtils().fetchAliases(UltimateAutoRestart.instance);
    }
    
    public void cache() {
        this.getNHandler().getCacheHandler().cache(UltimateAutoRestart.instance);
    }
    
    public void onDisable() {
        Bukkit.getServer().getScheduler().cancelTasks((Plugin)this);
    }
    
    public void onUnload() {
        Bukkit.getServer().getScheduler().cancelTasks((Plugin)this);
    }
    
    public void checkRestarts() {
        int specificRebootTime = Integer.MAX_VALUE;
        if (!this.getNHandler().getConfigurationHandler().getConfigFile().getStringList("settings.restarts").isEmpty()) {
            for (final String restartEntry : this.getNHandler().getConfigurationHandler().getConfigFile().getStringList("settings.restarts")) {
                final String[] fullFormatSplit = restartEntry.split(";");
                final String day = fullFormatSplit[0];
                if (day.equalsIgnoreCase("daily")) {
                    int entryHour = Integer.parseInt(fullFormatSplit[1]);
                    if (entryHour == 24) {
                        entryHour = 0;
                    }
                    final int entryMinutes = Integer.parseInt(fullFormatSplit[2]);
                    final LocalDateTime restart = LocalDateTime.now().withHour(entryHour).withMinute(entryMinutes).withSecond(0);
                    final LocalDateTime now = LocalDateTime.now();
                    now.withHour(now.getHour());
                    now.withMinute(now.getMinute());
                    now.withSecond(now.getSecond());
                    int secondsBetween = (int)ChronoUnit.SECONDS.between(now, restart);
                    if (secondsBetween <= 0) {
                        secondsBetween += 86400;
                    }
                    if (secondsBetween >= specificRebootTime || secondsBetween <= 0) {
                        continue;
                    }
                    specificRebootTime = secondsBetween;
                }
                else {
                    int entryHour = Integer.parseInt(fullFormatSplit[1]);
                    if (entryHour == 24) {
                        entryHour = 0;
                    }
                    final int entryMinutes = Integer.parseInt(fullFormatSplit[2]);
                    int additionalDays;
                    for (additionalDays = 0; !LocalDateTime.now().getDayOfWeek().plus(additionalDays).toString().equalsIgnoreCase(day) && additionalDays <= 7; ++additionalDays) {}
                    if (additionalDays > 7) {
                        this.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("ERROR_RESTART_ENTRY", this.prefix, restartEntry);
                    }
                    else {
                        final LocalDateTime restart2 = LocalDateTime.now().plusDays(additionalDays).withHour(entryHour).withMinute(entryMinutes).withSecond(0);
                        final LocalDateTime now2 = LocalDateTime.now();
                        now2.withHour(now2.getHour());
                        now2.withMinute(now2.getMinute());
                        now2.withSecond(now2.getSecond());
                        int secondsBetween2 = (int)ChronoUnit.SECONDS.between(now2, restart2);
                        if (secondsBetween2 < 0) {
                            if (additionalDays == 0) {
                                additionalDays = 7;
                            }
                            secondsBetween2 = additionalDays * 86400 - secondsBetween2 * -1;
                        }
                        if (secondsBetween2 >= specificRebootTime || secondsBetween2 <= 0) {
                            continue;
                        }
                        specificRebootTime = secondsBetween2;
                    }
                }
            }
            this.setRestartInSeconds(specificRebootTime);
            this.taskScheduler.scheduleRestart();
        }
        else if (this.taskScheduler.isRunning()) {
            this.taskScheduler.stopRestart();
        }
    }
    
    private void startMetricsService() {
        final Metrics metrics = new Metrics(this, 4993);
    }
    
    private void registerCommands() {
        Objects.requireNonNull(this.getCommand("ultimateautorestart")).setExecutor((CommandExecutor)new UARCommands(this));
        Objects.requireNonNull(this.getCommand("ultimateautorestart")).setTabCompleter((TabCompleter)new UARTabComplete(this));
    }
    
    private void registerEvents() {
        Bukkit.getPluginManager().registerEvents((Listener)new JoinUpdateNotifier(this), (Plugin)this);
    }
    
    public NorskaHandler getNHandler() {
        return this.nHandler;
    }
    
    public NorskaUtils getNUtils() {
        return this.nUtils;
    }
    
    public UARRestartCommands getRestartUtils() {
        return this.restartUtils;
    }
    
    public UARCountdown getTaskScheduler() {
        return this.taskScheduler;
    }
    
    public UARAfterRestart getAfterRestartTask() {
        return this.afterRestartTask;
    }
    
    public UARPermHandler getPermHandler() {
        return this.permHandler;
    }
    
    public String getProxyMessageChannel() {
        return "bukkit:uar";
    }
    
    public int getRestartInSeconds() {
        return this.restartInSeconds;
    }
    
    public void setRestartInSeconds(final int restartInSeconds) {
        this.restartInSeconds = restartInSeconds;
    }
}
