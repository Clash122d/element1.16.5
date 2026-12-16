// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.bossbar;

import java.util.Iterator;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.PacketPlayOutBoss;
import me.neznamy.tab.api.bossbar.BarStyle;
import me.neznamy.tab.api.bossbar.BarColor;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.features.interfaces.Feature;
import java.util.UUID;
import me.neznamy.tab.shared.placeholders.conditions.Condition;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.bossbar.BossBar;

public class BossBarLine implements BossBar
{
    private static int idCounter;
    private TAB tab;
    public String name;
    public Condition displayCondition;
    public UUID uuid;
    public int entityId;
    public String style;
    public String color;
    public String title;
    public String progress;
    
    public BossBarLine(final TAB tab, final String name, final String displayCondition, final String color, final String style, final String title, final String progress) {
        this.entityId = BossBarLine.idCounter++;
        this.tab = tab;
        this.name = name;
        this.displayCondition = Condition.getCondition(displayCondition);
        this.uuid = UUID.randomUUID();
        this.color = color;
        this.style = style;
        this.title = title;
        this.progress = progress;
        TAB.getInstance().getPlaceholderManager().checkForRegistration(title, progress, color, style);
        tab.getFeatureManager().registerFeature("bossbar-title-" + name, new TextRefresher(this));
        tab.getFeatureManager().registerFeature("bossbar-progress-" + name, new ProgressRefresher(this));
        tab.getFeatureManager().registerFeature("bossbar-color-style-" + name, new ColorAndStyleRefresher(this));
    }
    
    public boolean isConditionMet(final TabPlayer p) {
        return this.displayCondition == null || this.displayCondition.isMet(p);
    }
    
    public BarColor parseColor(final String color) {
        return this.tab.getErrorManager().parseColor(color, BarColor.PURPLE, "bossbar color");
    }
    
    public BarStyle parseStyle(final String style) {
        return this.tab.getErrorManager().parseStyle(style, BarStyle.PROGRESS, "bossbar style");
    }
    
    public float parseProgress(final String progress) {
        return this.tab.getErrorManager().parseFloat(progress, 100.0f, "bossbar progress");
    }
    
    public void create(final TabPlayer to) {
        to.setProperty("bossbar-title-" + this.name, this.title);
        to.setProperty("bossbar-progress-" + this.name, this.progress);
        to.setProperty("bossbar-color-" + this.name, this.color);
        to.setProperty("bossbar-style-" + this.name, this.style);
        to.sendCustomPacket(new PacketPlayOutBoss(this.uuid, to.getProperty("bossbar-title-" + this.name).get(), this.parseProgress(to.getProperty("bossbar-progress-" + this.name).get()) / 100.0f, this.parseColor(to.getProperty("bossbar-color-" + this.name).get()), this.parseStyle(to.getProperty("bossbar-style-" + this.name).get())), TabFeature.BOSSBAR);
    }
    
    public void remove(final TabPlayer to) {
        to.sendCustomPacket(new PacketPlayOutBoss(this.uuid), TabFeature.BOSSBAR);
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public int getEntityId() {
        return this.entityId;
    }
    
    @Override
    public void setTitle(final String title) {
        this.title = title;
        TAB.getInstance().getPlaceholderManager().checkForRegistration(title);
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (p.getActiveBossBars().contains(this)) {
                p.setProperty("bossbar-title-" + this.name, title);
                p.sendCustomPacket(new PacketPlayOutBoss(this.uuid, p.getProperty("bossbar-title-" + this.name).get()), TabFeature.BOSSBAR);
            }
        }
    }
    
    @Override
    public void setProgress(final String progress) {
        this.progress = progress;
        TAB.getInstance().getPlaceholderManager().checkForRegistration(progress);
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (p.getActiveBossBars().contains(this)) {
                p.setProperty("bossbar-progress-" + this.name, progress);
                p.sendCustomPacket(new PacketPlayOutBoss(this.uuid, this.parseProgress(p.getProperty("bossbar-progress-" + this.name).get()) / 100.0f), TabFeature.BOSSBAR);
            }
        }
    }
    
    @Override
    public void setProgress(final float progress) {
        this.setProgress(progress + "");
    }
    
    @Override
    public void setColor(final String color) {
        this.color = color;
        TAB.getInstance().getPlaceholderManager().checkForRegistration(color);
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (p.getActiveBossBars().contains(this)) {
                p.setProperty("bossbar-color-" + this.name, color);
                p.sendCustomPacket(new PacketPlayOutBoss(this.uuid, this.parseColor(p.getProperty("bossbar-color-" + this.name).get()), this.parseStyle(p.getProperty("bossbar-style-" + this.name).get())), TabFeature.BOSSBAR);
            }
        }
    }
    
    @Override
    public void setColor(final BarColor color) {
        this.setColor(color.toString());
    }
    
    @Override
    public void setStyle(final String style) {
        this.style = style;
        TAB.getInstance().getPlaceholderManager().checkForRegistration(style);
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (p.getActiveBossBars().contains(this)) {
                p.setProperty("bossbar-style-" + this.name, style);
                p.sendCustomPacket(new PacketPlayOutBoss(this.uuid, this.parseColor(p.getProperty("bossbar-color-" + this.name).get()), this.parseStyle(p.getProperty("bossbar-style-" + this.name).get())), TabFeature.BOSSBAR);
            }
        }
    }
    
    @Override
    public void setStyle(final BarStyle style) {
        this.setStyle(style.toString());
    }
    
    public static BossBarLine fromConfig(final String bar) {
        final TAB tab = TAB.getInstance();
        String condition = tab.getConfiguration().bossbar.getString("bars." + bar + ".display-condition", null);
        if (condition == null) {
            final Object permRequired = tab.getConfiguration().bossbar.getBoolean("bars." + bar + ".permission-required");
            if (permRequired != null && (boolean)permRequired) {
                condition = "permission:tab.bossbar." + bar;
            }
        }
        String style = tab.getConfiguration().bossbar.getString("bars." + bar + ".style");
        String color = tab.getConfiguration().bossbar.getString("bars." + bar + ".color");
        String progress = tab.getConfiguration().bossbar.getString("bars." + bar + ".progress");
        String text = tab.getConfiguration().bossbar.getString("bars." + bar + ".text");
        if (style == null) {
            tab.getErrorManager().missingAttribute("BossBar", bar, "style");
            style = "PROGRESS";
        }
        if (color == null) {
            tab.getErrorManager().missingAttribute("BossBar", bar, "color");
            color = "WHITE";
        }
        if (progress == null) {
            progress = "100";
            tab.getErrorManager().missingAttribute("BossBar", bar, "progress");
        }
        if (text == null) {
            text = "";
            tab.getErrorManager().missingAttribute("BossBar", bar, "text");
        }
        return new BossBarLine(tab, bar, condition, color, style, text, progress);
    }
    
    static {
        BossBarLine.idCounter = 1000000000;
    }
}
