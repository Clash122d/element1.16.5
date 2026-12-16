// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Placeholders;
import java.util.function.Function;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.citizensnpcs.api.util.DataKey;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.entity.Entity;
import java.util.Collection;
import net.citizensnpcs.util.NMS;
import java.util.regex.Matcher;
import net.citizensnpcs.util.Util;
import org.bukkit.ChatColor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import net.citizensnpcs.api.util.SpigotUtil;
import org.bukkit.entity.Display;
import org.bukkit.entity.TextDisplay;
import net.citizensnpcs.Settings;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.npc.NPC;
import java.util.Iterator;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.MemoryNPCDataStore;
import com.google.common.collect.Lists;
import java.util.regex.Pattern;
import net.citizensnpcs.api.npc.NPCRegistry;
import java.util.List;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.entity.Player;
import java.util.function.BiFunction;
import org.bukkit.Location;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("hologramtrait")
public class HologramTrait extends Trait
{
    private Location currentLoc;
    private BiFunction<String, Player, String> customHologramSupplier;
    @Persist
    private HologramDirection direction;
    private double lastEntityHeight;
    private boolean lastNameplateVisible;
    @Persist
    private double lineHeight;
    private final List<HologramLine> lines;
    private HologramLine nameLine;
    private final NPCRegistry registry;
    private int t;
    private boolean useTextDisplay;
    private static final Pattern ITEM_MATCHER;
    private static boolean SUPPORTS_TEXT_DISPLAY;
    
    public HologramTrait() {
        super("hologramtrait");
        this.direction = HologramDirection.BOTTOM_UP;
        this.lastEntityHeight = 0.0;
        this.lineHeight = -1.0;
        this.lines = Lists.newArrayList();
        this.registry = CitizensAPI.createCitizensBackedNPCRegistry(new MemoryNPCDataStore());
    }
    
    public void addLine(final String text) {
        this.lines.add(new HologramLine(text, true));
        this.reloadLineHolograms();
    }
    
    public void addTemporaryLine(final String text, final int ticks) {
        this.lines.add(new HologramLine(text, false, ticks));
        this.reloadLineHolograms();
    }
    
    public void clear() {
        for (final HologramLine line : this.lines) {
            line.removeNPC();
        }
        this.lines.clear();
    }
    
    private NPC createHologram(final String line, final double heightOffset) {
        NPC hologramNPC = null;
        if (this.useTextDisplay) {
            hologramNPC = this.registry.createNPC(EntityType.TEXT_DISPLAY, line);
            hologramNPC.addTrait(new ClickRedirectTrait(this.npc));
        }
        else {
            hologramNPC = this.registry.createNPC(EntityType.ARMOR_STAND, line);
            hologramNPC.getOrAddTrait(ArmorStandTrait.class).setAsHelperEntityWithName(this.npc);
        }
        if (Settings.Setting.PACKET_HOLOGRAMS.asBoolean()) {
            hologramNPC.addTrait(PacketNPC.class);
        }
        hologramNPC.spawn(this.currentLoc.clone().add(0.0, this.getEntityHeight() + ((this.direction == HologramDirection.BOTTOM_UP) ? heightOffset : (this.getMaxHeight() - heightOffset)), 0.0));
        if (this.useTextDisplay) {
            ((TextDisplay)hologramNPC.getEntity()).setBillboard(Display.Billboard.CENTER);
            ((TextDisplay)hologramNPC.getEntity()).setInterpolationDelay(0);
        }
        final Matcher itemMatcher = HologramTrait.ITEM_MATCHER.matcher(line);
        if (itemMatcher.matches()) {
            final Material item = SpigotUtil.isUsing1_13API() ? Material.matchMaterial(itemMatcher.group(1), false) : Material.matchMaterial(itemMatcher.group(1));
            final NPC itemNPC = this.registry.createNPCUsingItem(EntityType.DROPPED_ITEM, "", new ItemStack(item, 1));
            itemNPC.data().setPersistent(NPC.Metadata.NAMEPLATE_VISIBLE, false);
            if (itemMatcher.group(2) != null) {
                itemNPC.getOrAddTrait(ScoreboardTrait.class).setColor(Util.matchEnum(ChatColor.values(), itemMatcher.group(2).substring(1)));
            }
            itemNPC.getOrAddTrait(MountTrait.class).setMountedOn(hologramNPC.getUniqueId());
            itemNPC.spawn(this.currentLoc);
            itemNPC.addRunnable(() -> {
                if (!itemNPC.isSpawned() || !itemNPC.getEntity().isInsideVehicle()) {
                    itemNPC.destroy();
                }
                return;
            });
        }
        this.lastEntityHeight = this.getEntityHeight();
        return hologramNPC;
    }
    
    public HologramDirection getDirection() {
        return this.direction;
    }
    
    private double getEntityHeight() {
        return NMS.getHeight(this.npc.getEntity()) + (this.useTextDisplay ? 0.27 : 0.0);
    }
    
    private double getHeight(final int lineNumber) {
        double base = this.lastNameplateVisible ? 0.0 : (-this.getLineHeight());
        for (int i = 0; i <= lineNumber; ++i) {
            final HologramLine line = this.lines.get(i);
            base += line.mb + this.getLineHeight();
            if (i != lineNumber) {
                base += line.mt;
            }
        }
        return base;
    }
    
    public Collection<Entity> getHologramEntities() {
        return this.lines.stream().filter(l -> l.hologram != null && l.hologram.getEntity() != null).map(l -> l.hologram.getEntity()).collect((Collector<? super Object, ?, Collection<Entity>>)Collectors.toList());
    }
    
    public double getLineHeight() {
        return (this.lineHeight == -1.0) ? Settings.Setting.DEFAULT_NPC_HOLOGRAM_LINE_HEIGHT.asDouble() : this.lineHeight;
    }
    
    public List<String> getLines() {
        return Lists.transform((List)this.lines, l -> l.text);
    }
    
    private double getMaxHeight() {
        return (this.lastNameplateVisible ? this.getLineHeight() : 0.0) + this.getHeight(this.lines.size() - 1);
    }
    
    public Entity getNameEntity() {
        return (this.nameLine != null && this.nameLine.hologram.isSpawned()) ? this.nameLine.hologram.getEntity() : null;
    }
    
    @Override
    public void load(final DataKey root) {
        this.clear();
        for (final DataKey key : root.getRelative("lines").getIntegerSubKeys()) {
            this.lines.add(new HologramLine(key.getString(""), true));
        }
    }
    
    @Override
    public void onDespawn() {
        if (this.nameLine != null) {
            this.nameLine.removeNPC();
            this.nameLine = null;
        }
        for (final HologramLine line : this.lines) {
            line.removeNPC();
        }
    }
    
    @Override
    public void onRemove() {
        this.onDespawn();
    }
    
    @Override
    public void onSpawn() {
        if (!this.npc.isSpawned()) {
            return;
        }
        this.lastNameplateVisible = Boolean.parseBoolean(this.npc.data().get(NPC.Metadata.NAMEPLATE_VISIBLE, true).toString());
        this.currentLoc = this.npc.getStoredLocation();
        if (this.npc.requiresNameHologram() && this.lastNameplateVisible) {
            (this.nameLine = new HologramLine(this.npc.getRawName(), false)).spawnNPC(0.0);
        }
        for (int i = 0; i < this.lines.size(); ++i) {
            this.lines.get(i).spawnNPC(this.getHeight(i));
        }
    }
    
    private void reloadLineHolograms() {
        for (final HologramLine line : this.lines) {
            line.removeNPC();
        }
        if (!this.npc.isSpawned()) {
            return;
        }
        for (int i = 0; i < this.lines.size(); ++i) {
            this.lines.get(i).spawnNPC(this.getHeight(i));
        }
    }
    
    public void removeLine(final int idx) {
        if (idx < 0 || idx >= this.lines.size()) {
            return;
        }
        this.lines.remove(idx).removeNPC();
        this.reloadLineHolograms();
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned()) {
            this.onDespawn();
            return;
        }
        if (this.currentLoc == null) {
            this.currentLoc = this.npc.getStoredLocation().clone();
        }
        final boolean nameplateVisible = Boolean.parseBoolean(this.npc.data().get(NPC.Metadata.NAMEPLATE_VISIBLE, true).toString());
        if (this.npc.requiresNameHologram()) {
            if (this.nameLine != null && !nameplateVisible) {
                this.nameLine.removeNPC();
                this.nameLine = null;
            }
            else if (this.nameLine == null && nameplateVisible) {
                (this.nameLine = new HologramLine(this.npc.getRawName(), false)).spawnNPC(0.0);
            }
        }
        final boolean updatePosition = this.currentLoc.getWorld() != this.npc.getStoredLocation().getWorld() || this.currentLoc.distance(this.npc.getStoredLocation()) >= 0.001 || this.lastNameplateVisible != nameplateVisible || Math.abs(this.lastEntityHeight - this.getEntityHeight()) >= 0.05;
        boolean updateName = false;
        if (this.t++ >= Settings.Setting.HOLOGRAM_UPDATE_RATE.asTicks() + Util.getFastRandom().nextInt(3)) {
            this.t = 0;
            updateName = true;
        }
        this.lastNameplateVisible = nameplateVisible;
        if (updatePosition) {
            this.currentLoc = this.npc.getStoredLocation();
            this.lastEntityHeight = this.getEntityHeight();
        }
        if (this.nameLine != null && this.nameLine.hologram.isSpawned()) {
            if (updatePosition) {
                this.nameLine.hologram.teleport(this.currentLoc.clone().add(0.0, this.getEntityHeight(), 0.0), PlayerTeleportEvent.TeleportCause.PLUGIN);
            }
            if (updateName) {
                this.nameLine.setText(this.npc.getRawName());
            }
        }
        for (int i = 0; i < this.lines.size(); ++i) {
            final HologramLine line = this.lines.get(i);
            final NPC hologramNPC = line.hologram;
            if (hologramNPC != null) {
                if (hologramNPC.isSpawned()) {
                    if (updatePosition) {
                        final Location tp = this.currentLoc.clone().add(0.0, this.lastEntityHeight + ((this.direction == HologramDirection.BOTTOM_UP) ? this.getHeight(i) : (this.getMaxHeight() - this.getHeight(i))), 0.0);
                        hologramNPC.teleport(tp, PlayerTeleportEvent.TeleportCause.PLUGIN);
                    }
                    if (line.ticks > 0) {
                        final HologramLine hologramLine = line;
                        if (--hologramLine.ticks == 0) {
                            line.removeNPC();
                            this.lines.remove(i--);
                            continue;
                        }
                    }
                    final String text = line.text;
                    if (HologramTrait.ITEM_MATCHER.matcher(text).matches()) {
                        hologramNPC.data().set(NPC.Metadata.NAMEPLATE_VISIBLE, false);
                    }
                    else if (updateName) {
                        line.setText(text);
                    }
                }
            }
        }
    }
    
    @Override
    public void save(final DataKey root) {
        root.removeKey("lines");
        int i = 0;
        for (final HologramLine line : this.lines) {
            if (!line.persist) {
                continue;
            }
            root.setString("lines." + i, line.text);
            ++i;
        }
    }
    
    public void setDirection(final HologramDirection direction) {
        this.direction = direction;
        this.reloadLineHolograms();
    }
    
    public void setLine(final int idx, final String text) {
        if (idx == this.lines.size()) {
            this.addLine(text);
            return;
        }
        final HologramLine line = this.lines.get(idx);
        line.setText(text);
        if (line.hologram == null) {
            this.reloadLineHolograms();
        }
    }
    
    public void setLineHeight(final double height) {
        this.lineHeight = height;
        this.reloadLineHolograms();
    }
    
    public void setPerPlayerTextSupplier(final BiFunction<String, Player, String> nameSupplier) {
        this.customHologramSupplier = nameSupplier;
    }
    
    public void setUseTextDisplay(final boolean use) {
        this.useTextDisplay = use;
        this.reloadLineHolograms();
    }
    
    static {
        ITEM_MATCHER = Pattern.compile("<item:(.*?)([:].*?)?>");
        HologramTrait.SUPPORTS_TEXT_DISPLAY = false;
        try {
            EntityType.valueOf("TEXT_DISPLAY");
            HologramTrait.SUPPORTS_TEXT_DISPLAY = true;
        }
        catch (final IllegalArgumentException ex) {}
    }
    
    public enum HologramDirection
    {
        BOTTOM_UP, 
        TOP_DOWN;
    }
    
    private class HologramLine implements Function<Player, String>
    {
        NPC hologram;
        double mb;
        double mt;
        boolean persist;
        String text;
        int ticks;
        
        public HologramLine(final HologramTrait hologramTrait, final String text, final boolean persist) {
            this(hologramTrait, text, persist, -1);
        }
        
        public HologramLine(final String text, final boolean persist, final int ticks) {
            this.setText(text);
            this.persist = persist;
            this.ticks = ticks;
            if (HologramTrait.ITEM_MATCHER.matcher(text).matches()) {
                this.mb = 0.21;
                this.mt = 0.07;
            }
        }
        
        @Override
        public String apply(final Player viewer) {
            return Placeholders.replace(this.text, (CommandSender)viewer, HologramTrait.this.npc);
        }
        
        public void removeNPC() {
            if (this.hologram == null) {
                return;
            }
            this.hologram.destroy();
            this.hologram = null;
        }
        
        public void setText(final String text) {
            this.text = ((text == null) ? "" : text);
            if (this.hologram != null) {
                final String name = Placeholders.replace(text, null, HologramTrait.this.npc);
                this.hologram.setName(name);
                this.hologram.data().set(NPC.Metadata.NAMEPLATE_VISIBLE, ChatColor.stripColor(name).length() > 0);
                if (Placeholders.containsPlayerPlaceholder(text)) {
                    this.hologram.data().set(NPC.Metadata.HOLOGRAM_LINE_SUPPLIER, this);
                }
                else {
                    this.hologram.data().remove(NPC.Metadata.HOLOGRAM_LINE_SUPPLIER);
                }
            }
        }
        
        public void spawnNPC(final double height) {
            final String name = Placeholders.replace(this.text, null, HologramTrait.this.npc);
            this.hologram = HologramTrait.this.createHologram(name, height);
            if (HologramTrait.this.customHologramSupplier != null) {
                this.hologram.data().set(NPC.Metadata.HOLOGRAM_LINE_SUPPLIER, p -> HologramTrait.this.customHologramSupplier.apply(this.text, p));
            }
            else if (Placeholders.containsPlayerPlaceholder(this.text)) {
                this.hologram.data().set(NPC.Metadata.HOLOGRAM_LINE_SUPPLIER, this);
            }
        }
    }
}
