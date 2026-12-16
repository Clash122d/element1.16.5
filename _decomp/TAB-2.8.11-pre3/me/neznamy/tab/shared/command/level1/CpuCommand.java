// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import me.neznamy.tab.shared.packets.IChatBaseComponent;
import java.util.List;
import java.util.ArrayList;
import me.neznamy.tab.shared.placeholders.Placeholder;
import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Iterator;
import me.neznamy.tab.shared.cpu.UsageType;
import java.util.Map;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import java.text.DecimalFormat;
import me.neznamy.tab.shared.command.SubCommand;

public class CpuCommand extends SubCommand
{
    private final DecimalFormat decimal3;
    private final char LINE_CHAR = '\u2551';
    private final String SEPARATOR = "&8&l\u2551&8&m                                                    ";
    private final String HEADER_FOOTER = "&8&l\u2551&8&m             &r&8&l[ &bTAB CPU Stats &8&l]&r&8&l&m             ";
    private final String TITLE = "&8&l\u2551 &6CPU stats from the last 10 seconds";
    private final String PLACEHOLDERS_TITLE = "&8&l\u2551 &6Placeholders using more than 0.1%:";
    private final String PLACEHOLDER_LINE = "&8&l\u2551 &7%identifier% - %usage%%";
    private final String BUKKIT_BRIDGE_TITLE = "&8&l\u2551 &6Placeholder usage on Bukkit servers:";
    private final String BUKKIT_BRIDGE_LINE = "&8&l\u2551 &7%identifier% - %usage%%";
    private final String FEATURE_NAME = "&8&l\u2551 &7%name% (%usage%%&7):";
    private final String FEATURE_LINE = "&8&l\u2551     &7%category% - %usage%%";
    private final String THREADS = "&8&l\u2551 &7Threads created by the plugin (active/total): &7%n%";
    private final String PLACEHOLDERS_TOTAL = "&8&l\u2551 &6&lPlaceholders Total: &a&l%total%%";
    private final String BRIDGE_PLACEHOLDERS_TOTAL = "&8&l\u2551 &6&lBukkit bridge placeholders Total: &a&l%total%%";
    private final String PLUGIN_INTERNALS = "&8&l\u2551 &6&lPlugin internals: &a&l%total%%";
    private final String TOTAL = "&8&l\u2551 &6&lTotal: &e&l%total%%";
    
    public CpuCommand() {
        super("cpu", "tab.cpu");
        this.decimal3 = new DecimalFormat("#.###");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        final TAB tab = TAB.getInstance();
        final Map<String, Float> placeholders = tab.getCPUManager().getPlaceholderUsage();
        float placeholdersTotal = 0.0f;
        for (final Float time : placeholders.values()) {
            placeholdersTotal += time;
        }
        final Map<String, Float> bridgeplaceholders = tab.getCPUManager().getBridgeUsage();
        float bridgeplaceholdersTotal = 0.0f;
        for (final Float time2 : bridgeplaceholders.values()) {
            bridgeplaceholdersTotal += time2;
        }
        final Map<TabFeature, Map<UsageType, Float>> features = tab.getCPUManager().getFeatureUsage();
        float featuresTotal = 0.0f;
        for (final Map<UsageType, Float> map : features.values()) {
            for (final Float time3 : map.values()) {
                featuresTotal += time3;
            }
        }
        this.sendMessage(sender, " ");
        this.sendMessage(sender, "&8&l\u2551&8&m             &r&8&l[ &bTAB CPU Stats &8&l]&r&8&l&m             ");
        this.sendMessage(sender, "&8&l\u2551 &6CPU stats from the last 10 seconds");
        this.sendMessage(sender, "&8&l\u2551&8&m                                                    ");
        this.sendMessage(sender, "&8&l\u2551 &6Placeholders using more than 0.1%:");
        for (final Map.Entry<String, Float> entry : placeholders.entrySet()) {
            if (entry.getValue() < 0.1) {
                continue;
            }
            String refresh = "";
            final Placeholder p = TAB.getInstance().getPlaceholderManager().getPlaceholder(entry.getKey() + "");
            if (p != null) {
                refresh = " &8(" + p.getRefresh() + ")&7";
            }
            this.sendMessage(sender, "&8&l\u2551 &7%identifier% - %usage%%".replace("%identifier%", entry.getKey() + refresh).replace("%usage%", this.colorizePlaceholder(this.decimal3.format(entry.getValue()))));
        }
        this.sendMessage(sender, "&8&l\u2551 &8Last refresh: &6" + (System.currentTimeMillis() - TAB.getInstance().getPlaceholderManager().lastSuccessfulRefresh) + "ms ago");
        this.sendMessage(sender, "&8&l\u2551&8&m                                                    ");
        if (tab.getPlatform().getSeparatorType().equals("server")) {
            this.sendMessage(sender, "&8&l\u2551 &6Placeholder usage on Bukkit servers:");
            for (final Map.Entry<String, Float> entry : bridgeplaceholders.entrySet()) {
                if (entry.getValue() < 0.1) {
                    continue;
                }
                this.sendMessage(sender, "&8&l\u2551 &7%identifier% - %usage%%".replace("%identifier%", entry.getKey()).replace("%usage%", this.colorizePlaceholder(this.decimal3.format(entry.getValue()))));
            }
            this.sendMessage(sender, "&8&l\u2551&8&m                                                    ");
        }
        if (sender != null) {
            this.sendToPlayer(sender, features);
        }
        else {
            this.sendToConsole(features);
        }
        this.sendMessage(sender, "&8&l\u2551&8&m                                                    ");
        this.sendMessage(sender, "&8&l\u2551 &7Threads created by the plugin (active/total): &7%n%".replace("%n%", tab.getCPUManager().getThreadCount()));
        if (sender != null) {
            this.sendPacketCountToPlayer(sender);
        }
        else {
            this.sendPacketCountToConsole();
        }
        this.sendMessage(sender, "&8&l\u2551 &6&lPlaceholders Total: &a&l%total%%".replace("%total%", this.colorizeTotalUsage(this.decimal3.format(placeholdersTotal))));
        if (tab.getPlatform().getSeparatorType().equals("server")) {
            this.sendMessage(sender, "&8&l\u2551 &6&lBukkit bridge placeholders Total: &a&l%total%%".replace("%total%", this.colorizeTotalUsage(this.decimal3.format(bridgeplaceholdersTotal))));
        }
        this.sendMessage(sender, "&8&l\u2551 &6&lPlugin internals: &a&l%total%%".replace("%total%", this.colorizeTotalUsage(this.decimal3.format(featuresTotal - placeholdersTotal))));
        this.sendMessage(sender, "&8&l\u2551 &6&lTotal: &e&l%total%%".replace("%total%", this.colorizeTotalUsage(this.decimal3.format(featuresTotal + bridgeplaceholdersTotal))));
        this.sendMessage(sender, "&8&l\u2551&8&m             &r&8&l[ &bTAB CPU Stats &8&l]&r&8&l&m             ");
        this.sendMessage(sender, " ");
    }
    
    public void sendToConsole(final Map<TabFeature, Map<UsageType, Float>> features) {
        TAB.getInstance().getPlatform().sendConsoleMessage("&8&l\u2551 &6Features:", true);
        for (final Map.Entry<TabFeature, Map<UsageType, Float>> entry : features.entrySet()) {
            float featureTotal = 0.0f;
            for (final Float f : entry.getValue().values()) {
                featureTotal += f;
            }
            final String core = "&8&l\u2551 &7%name% (%usage%%&7):".replace("%name%", entry.getKey().toString()).replace("%usage%", this.colorizeFeature(this.decimal3.format(featureTotal)));
            final List<String> messages = new ArrayList<String>();
            for (final Map.Entry<UsageType, Float> type : entry.getValue().entrySet()) {
                messages.add("&8&l\u2551     &7%category% - %usage%%".replace("%category%", type.getKey().toString()).replace("%usage%", this.colorizeFeature(this.decimal3.format(type.getValue()))));
            }
            TAB.getInstance().getPlatform().sendConsoleMessage(core, true);
            for (final String message : messages) {
                TAB.getInstance().getPlatform().sendConsoleMessage(message, true);
            }
        }
    }
    
    public void sendToPlayer(final TabPlayer sender, final Map<TabFeature, Map<UsageType, Float>> features) {
        this.sendMessage(sender, "&8&l\u2551 &6Features (hover with cursor for more info):");
        for (final Map.Entry<TabFeature, Map<UsageType, Float>> entry : features.entrySet()) {
            float featureTotal = 0.0f;
            for (final Float f : entry.getValue().values()) {
                featureTotal += f;
            }
            final String core = "&8&l\u2551 &7%name% (%usage%%&7):".replace("%name%", entry.getKey().toString()).replace("%usage%", this.colorizeFeature(this.decimal3.format(featureTotal)));
            final List<String> messages = new ArrayList<String>();
            for (final Map.Entry<UsageType, Float> type : entry.getValue().entrySet()) {
                messages.add("&3" + type.getKey().toString() + " - " + this.colorizeFeature(this.decimal3.format(type.getValue())) + "%");
            }
            final IChatBaseComponent message = new IChatBaseComponent(TAB.getInstance().getPlaceholderManager().color(core));
            message.onHoverShowText(TAB.getInstance().getPlaceholderManager().color(String.join("\n", messages)));
            sender.sendMessage(message);
        }
    }
    
    public void sendPacketCountToConsole() {
        final Map<TabFeature, Integer> packets = TAB.getInstance().getCPUManager().getSentPackets();
        int count = 0;
        final List<String> messages = new ArrayList<String>();
        for (final Map.Entry<TabFeature, Integer> entry : packets.entrySet()) {
            count += entry.getValue();
            messages.add("&8&l\u2551     &7" + entry.getKey().toString() + " - " + entry.getValue());
        }
        TAB.getInstance().getPlatform().sendConsoleMessage("&8&l\u2551 &r&7Packets sent by the plugin: " + count, true);
        for (final String message : messages) {
            TAB.getInstance().getPlatform().sendConsoleMessage(message, true);
        }
    }
    
    public void sendPacketCountToPlayer(final TabPlayer sender) {
        final Map<TabFeature, Integer> packets = TAB.getInstance().getCPUManager().getSentPackets();
        int count = 0;
        final List<String> messages = new ArrayList<String>();
        for (final Map.Entry<TabFeature, Integer> entry : packets.entrySet()) {
            count += entry.getValue();
            messages.add("&3" + entry.getKey().toString() + " - " + entry.getValue());
        }
        final IChatBaseComponent message = new IChatBaseComponent(TAB.getInstance().getPlaceholderManager().color("&8&l\u2551 &r&7Packets sent by the plugin (hover for more info): " + count));
        message.onHoverShowText(TAB.getInstance().getPlaceholderManager().color(String.join("\n", messages)));
        sender.sendMessage(message);
    }
    
    private String colorizePlaceholder(final String usage) {
        final float percent = Float.parseFloat(usage.replace(",", "."));
        if (percent > 1.0f) {
            return "&c" + usage;
        }
        if (percent > 0.3) {
            return "&e" + usage;
        }
        return "&a" + usage;
    }
    
    private String colorizeFeature(final String usage) {
        final float percent = Float.parseFloat(usage.replace(",", "."));
        if (percent > 5.0f) {
            return "&c" + usage;
        }
        if (percent > 1.0f) {
            return "&e" + usage;
        }
        return "&a" + usage;
    }
    
    private String colorizeTotalUsage(final String usage) {
        final float percent = Float.parseFloat(usage.replace(",", "."));
        if (percent > 10.0f) {
            return "&c" + usage;
        }
        if (percent > 5.0f) {
            return "&e" + usage;
        }
        return "&a" + usage;
    }
}
