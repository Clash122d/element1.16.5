// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.bossbar;

import java.util.UUID;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.api.TabPlayer;
import java.util.Iterator;
import me.neznamy.tab.shared.placeholders.Placeholder;
import me.neznamy.tab.shared.placeholders.ServerPlaceholder;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.CommandListener;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class BossBar implements Loadable, JoinEventListener, WorldChangeListener, CommandListener
{
    private TAB tab;
    public List<String> defaultBars;
    public Map<String, List<String>> perWorld;
    public Map<String, BossBarLine> lines;
    private String toggleCommand;
    public List<String> announcements;
    public boolean remember_toggle_choice;
    public List<String> bossbar_off_players;
    public boolean permToToggle;
    private List<String> disabledWorlds;
    public long announceEndTime;
    private boolean hiddenByDefault;
    
    public BossBar(final TAB tab) {
        this.lines = new HashMap<String, BossBarLine>();
        this.announcements = new ArrayList<String>();
        this.bossbar_off_players = new ArrayList<String>();
        this.tab = tab;
        this.disabledWorlds = tab.getConfiguration().config.getStringList("disable-features-in-" + tab.getPlatform().getSeparatorType() + "s.bossbar", Arrays.asList("disabled" + tab.getPlatform().getSeparatorType()));
        this.toggleCommand = tab.getConfiguration().bossbar.getString("bossbar-toggle-command", "/bossbar");
        this.defaultBars = tab.getConfiguration().bossbar.getStringList("default-bars", new ArrayList<String>());
        this.permToToggle = tab.getConfiguration().bossbar.getBoolean("permission-required-to-toggle", false);
        this.hiddenByDefault = tab.getConfiguration().bossbar.getBoolean("hidden-by-default", false);
        this.perWorld = tab.getConfiguration().bossbar.getConfigurationSection("per-world");
        for (final Object bar : tab.getConfiguration().bossbar.getConfigurationSection("bars").keySet()) {
            this.lines.put(bar + "", BossBarLine.fromConfig(bar + ""));
        }
        for (final String bar2 : new ArrayList(this.defaultBars)) {
            if (this.lines.get(bar2) == null) {
                tab.getErrorManager().startupWarn("BossBar \"&e" + bar2 + "&c\" is defined as default bar, but does not exist! &bIgnoring.");
                this.defaultBars.remove(bar2);
            }
        }
        for (final Map.Entry<String, List<String>> entry : this.perWorld.entrySet()) {
            final List<String> bars = entry.getValue();
            for (final String bar3 : new ArrayList(bars)) {
                if (this.lines.get(bar3) == null) {
                    tab.getErrorManager().startupWarn("BossBar \"&e" + bar3 + "&c\" is defined as per-world bar in world &e" + entry.getKey() + "&c, but does not exist! &bIgnoring.");
                    bars.remove(bar3);
                }
            }
        }
        this.remember_toggle_choice = tab.getConfiguration().bossbar.getBoolean("remember-toggle-choice", false);
        if (this.remember_toggle_choice) {
            this.bossbar_off_players = tab.getConfiguration().getPlayerData("bossbar-off");
        }
        TAB.getInstance().getPlaceholderManager().allUsedPlaceholderIdentifiers.add("%countdown%");
        TAB.getInstance().getPlaceholderManager().registerPlaceholder(new ServerPlaceholder("%countdown%", 100) {
            @Override
            public String get() {
                return "" + (BossBar.this.announceEndTime - System.currentTimeMillis()) / 1000L;
            }
        });
    }
    
    @Override
    public void load() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            this.onJoin(p);
        }
        this.tab.getCPUManager().startRepeatingMeasuredTask(1000, "refreshing bossbar permissions", this.getFeatureType(), UsageType.REPEATING_TASK, new Runnable() {
            @Override
            public void run() {
                for (final TabPlayer p : BossBar.this.tab.getPlayers()) {
                    if (p.hasBossbarVisible()) {
                        if (BossBar.this.isDisabledWorld(BossBar.this.disabledWorlds, p.getWorldName())) {
                            continue;
                        }
                        for (final BossBarLine bar : p.getActiveBossBars().toArray(new BossBarLine[0])) {
                            if (!bar.isConditionMet(p)) {
                                bar.remove(p);
                                p.getActiveBossBars().remove(bar);
                            }
                        }
                        BossBar.this.showBossBars(p, BossBar.this.defaultBars);
                        BossBar.this.showBossBars(p, BossBar.this.perWorld.get(p.getWorldName()));
                    }
                }
            }
        });
    }
    
    @Override
    public void unload() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            for (final me.neznamy.tab.api.bossbar.BossBar line : p.getActiveBossBars().toArray(new me.neznamy.tab.api.bossbar.BossBar[0])) {
                p.removeBossBar(line);
            }
        }
        this.lines.clear();
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        connectedPlayer.setBossbarVisible(!this.bossbar_off_players.contains(connectedPlayer.getName()) && !this.hiddenByDefault);
        this.detectBossBarsAndSend(connectedPlayer);
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        for (final me.neznamy.tab.api.bossbar.BossBar line : p.getActiveBossBars().toArray(new me.neznamy.tab.api.bossbar.BossBar[0])) {
            p.removeBossBar(line);
        }
        this.detectBossBarsAndSend(p);
    }
    
    @Override
    public boolean onCommand(final TabPlayer sender, final String message) {
        if (message.equalsIgnoreCase(this.toggleCommand)) {
            this.tab.command.execute(sender, new String[] { "bossbar" });
            return true;
        }
        return false;
    }
    
    public void detectBossBarsAndSend(final TabPlayer p) {
        p.getActiveBossBars().clear();
        if (this.isDisabledWorld(this.disabledWorlds, p.getWorldName()) || !p.hasBossbarVisible()) {
            return;
        }
        this.showBossBars(p, this.defaultBars);
        this.showBossBars(p, this.announcements);
        this.showBossBars(p, this.perWorld.get(p.getWorldName()));
    }
    
    private void showBossBars(final TabPlayer p, final List<String> bars) {
        if (bars == null) {
            return;
        }
        for (final String defaultBar : bars) {
            final BossBarLine bar = this.lines.get(defaultBar);
            if (bar.isConditionMet(p) && !p.getActiveBossBars().contains(bar)) {
                bar.create(p);
                p.getActiveBossBars().add(bar);
            }
        }
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.BOSSBAR;
    }
    
    public BossBarLine getLine(final UUID id) {
        for (final BossBarLine line : this.lines.values()) {
            if (line.uuid == id) {
                return line;
            }
        }
        return null;
    }
}
