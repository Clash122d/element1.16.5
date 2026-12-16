// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.versioned;

import net.citizensnpcs.api.command.Requirements;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.util.Util;
import com.google.common.base.Splitter;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import java.util.Collection;
import java.util.Iterator;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.CitizensAPI;
import com.google.common.primitives.Doubles;
import org.bukkit.OfflinePlayer;
import net.citizensnpcs.api.util.Placeholders;
import org.bukkit.entity.Player;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Entity;
import org.bukkit.Bukkit;
import net.citizensnpcs.util.NMS;
import com.google.common.collect.Lists;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarFlag;
import java.util.List;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BossBar;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("bossbar")
public class BossBarTrait extends Trait
{
    private BossBar barCache;
    @Persist
    private BarColor color;
    @Persist
    private List<BarFlag> flags;
    @Persist
    private int range;
    @Persist
    private BarStyle style;
    @Persist
    private String title;
    @Persist
    private String track;
    @Persist
    private boolean visible;
    private static boolean SUPPORT_ATTRIBUTES;
    
    public BossBarTrait() {
        super("bossbar");
        this.color = BarColor.PURPLE;
        this.flags = Lists.newArrayList();
        this.range = -1;
        this.style = BarStyle.SOLID;
        this.title = "";
        this.visible = true;
    }
    
    private BossBar getBar() {
        if (this.npc.isSpawned() && this.isBoss(this.npc.getEntity())) {
            return (BossBar)NMS.getBossBar(this.npc.getEntity());
        }
        if (this.barCache == null) {
            this.barCache = Bukkit.getServer().createBossBar(this.npc.getFullName(), this.color, this.style, (BarFlag[])this.flags.toArray(new BarFlag[this.flags.size()]));
        }
        return this.barCache;
    }
    
    public BarColor getColor() {
        return this.color;
    }
    
    public List<BarFlag> getFlags() {
        return this.flags;
    }
    
    public int getRange() {
        return this.range;
    }
    
    public BarStyle getStyle() {
        return this.style;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public String getTrackingVariable() {
        return this.track;
    }
    
    private boolean isBoss(final Entity entity) {
        final boolean isBoss = entity.getType() == EntityType.ENDER_DRAGON || entity.getType() == EntityType.WITHER || entity.getType() == EntityType.GUARDIAN;
        if (isBoss) {
            this.barCache = null;
        }
        return isBoss;
    }
    
    public boolean isVisible() {
        return this.visible;
    }
    
    @Override
    public void onDespawn() {
        if (this.barCache == null) {
            return;
        }
        this.barCache.removeAll();
        this.barCache.hide();
        this.barCache = null;
    }
    
    @Override
    public void onRemove() {
        this.onDespawn();
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned()) {
            return;
        }
        final BossBar bar = this.getBar();
        if (bar == null) {
            return;
        }
        if (this.track != null && !this.track.isEmpty() && this.npc.getEntity() instanceof LivingEntity) {
            final LivingEntity entity = (LivingEntity)this.npc.getEntity();
            if (this.track.equalsIgnoreCase("health")) {
                double maxHealth = entity.getMaxHealth();
                if (BossBarTrait.SUPPORT_ATTRIBUTES) {
                    try {
                        maxHealth = entity.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
                    }
                    catch (final Throwable t) {
                        BossBarTrait.SUPPORT_ATTRIBUTES = false;
                    }
                }
                bar.setProgress(entity.getHealth() / maxHealth);
            }
            else if (this.track != null && !this.track.isEmpty()) {
                final String replaced = Placeholders.replace(this.track, (this.npc.getEntity() instanceof Player) ? this.npc.getEntity() : null);
                Double number = Doubles.tryParse(replaced);
                if (number == null) {
                    return;
                }
                if (number >= 1.0 && number <= 100.0) {
                    number /= 100.0;
                }
                bar.setProgress(Math.min(0.0, Math.max(1.0, number)));
            }
        }
        bar.setTitle(this.title);
        bar.setVisible(this.visible);
        if (this.style != null) {
            bar.setStyle(this.style);
        }
        if (this.color != null) {
            bar.setColor(this.color);
        }
        for (final BarFlag flag : BarFlag.values()) {
            bar.removeFlag(flag);
        }
        for (final BarFlag flag2 : this.flags) {
            bar.addFlag(flag2);
        }
        if (this.barCache != null) {
            this.barCache.removeAll();
            for (final Player player : CitizensAPI.getLocationLookup().getNearbyPlayers(this.npc.getEntity().getLocation(), (this.range > 0) ? ((double)this.range) : ((double)Settings.Setting.BOSSBAR_RANGE.asInt()))) {
                this.barCache.addPlayer(player);
            }
        }
    }
    
    public void setColor(final BarColor color) {
        this.color = color;
    }
    
    public void setFlags(final Collection<BarFlag> flags) {
        this.flags = Lists.newArrayList((Iterable)flags);
    }
    
    public void setFlags(final List<BarFlag> flags) {
        this.flags = flags;
    }
    
    public void setRange(final int range) {
        this.range = range;
    }
    
    public void setStyle(final BarStyle style) {
        this.style = style;
    }
    
    public void setTitle(final String title) {
        this.title = title;
    }
    
    public void setTrackVariable(final String variable) {
        this.track = variable;
    }
    
    public void setVisible(final boolean visible) {
        this.visible = visible;
    }
    
    @Command(aliases = { "npc" }, usage = "bossbar --style [style] --color [color] --title [title] --visible [visible] --flags [flags] --track [health | placeholder] --range [range]", desc = "Edit bossbar properties", modifiers = { "bossbar" }, min = 1, max = 1)
    @Requirements(selected = true, ownership = true)
    public static void bossbar(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "style" }) final BarStyle style, @Flag({ "track" }) final String track, @Flag({ "color" }) final BarColor color, @Flag({ "visible" }) final Boolean visible, @Flag({ "range" }) final Integer range, @Flag({ "title" }) final String title, @Flag({ "flags" }) final String flags) throws CommandException {
        final BossBarTrait trait = npc.getOrAddTrait(BossBarTrait.class);
        if (style != null) {
            trait.setStyle(style);
        }
        if (color != null) {
            trait.setColor(color);
        }
        if (track != null) {
            trait.setTrackVariable(track);
        }
        if (title != null) {
            trait.setTitle(Messaging.parseComponents(title));
        }
        if (visible != null) {
            trait.setVisible(visible);
        }
        if (range != null) {
            trait.setRange(range);
        }
        if (flags != null) {
            final List<BarFlag> parsed = Lists.newArrayList();
            for (final String s : Splitter.on(',').omitEmptyStrings().trimResults().split((CharSequence)flags)) {
                final BarFlag flag = Util.matchEnum(BarFlag.values(), s);
                if (flag != null) {
                    parsed.add(flag);
                }
            }
            trait.setFlags(parsed);
        }
    }
    
    static {
        BossBarTrait.SUPPORT_ATTRIBUTES = true;
    }
}
