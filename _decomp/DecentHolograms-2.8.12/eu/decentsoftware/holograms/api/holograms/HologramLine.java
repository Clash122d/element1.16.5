// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.holograms;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import lombok.Generated;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import eu.decentsoftware.holograms.api.utils.entity.DecentEntityType;
import java.util.Iterator;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import eu.decentsoftware.holograms.api.utils.Common;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.LinkedHashMap;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import eu.decentsoftware.holograms.api.utils.PAPI;
import java.util.Locale;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.api.nms.NMS;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import eu.decentsoftware.holograms.api.utils.Log;
import java.util.List;
import java.util.function.Function;
import eu.decentsoftware.holograms.api.holograms.enums.EnumFlag;
import eu.decentsoftware.holograms.api.Settings;
import org.bukkit.Location;
import org.jetbrains.annotations.Nullable;
import lombok.NonNull;
import org.bukkit.configuration.ConfigurationSection;
import eu.decentsoftware.holograms.api.utils.entity.HologramEntity;
import eu.decentsoftware.holograms.api.utils.items.HologramItem;
import com.google.common.util.concurrent.AtomicDouble;
import eu.decentsoftware.holograms.api.holograms.enums.HologramLineType;
import java.util.UUID;
import java.util.Map;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.holograms.objects.HologramObject;

public class HologramLine extends HologramObject
{
    protected static final DecentHolograms DECENT_HOLOGRAMS;
    private final HologramPage parent;
    private final Map<UUID, String> playerTextMap;
    private final Map<UUID, String> lastTextMap;
    private HologramLineType type;
    private int[] entityIds;
    private final AtomicDouble offsetX;
    private final AtomicDouble offsetY;
    private final AtomicDouble offsetZ;
    private double height;
    private String content;
    private String text;
    private HologramItem item;
    private HologramEntity entity;
    private volatile boolean containsAnimations;
    private volatile boolean containsPlaceholders;
    
    @NonNull
    public static HologramLine fromFile(@NonNull final ConfigurationSection config, @Nullable final HologramPage parent, @NonNull final Location location) {
        if (config == null) {
            throw new NullPointerException("config is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        final HologramLine line = new HologramLine(parent, location, config.getString("content", Settings.DEFAULT_TEXT));
        if (config.isString("permission")) {
            line.setPermission(config.getString("permission", (String)null));
        }
        if (config.isList("flags")) {
            line.addFlags((EnumFlag[])config.getStringList("flags").stream().map(EnumFlag::valueOf).toArray(EnumFlag[]::new));
        }
        if (config.isDouble("height")) {
            line.setHeight(config.getDouble("height"));
        }
        if (config.isDouble("offsetX")) {
            line.setOffsetX(config.getDouble("offsetX"));
        }
        if (config.isDouble("offsetZ")) {
            line.setOffsetZ(config.getDouble("offsetZ"));
        }
        if (config.isDouble("facing")) {
            line.setFacing((float)config.getDouble("facing"));
        }
        return line;
    }
    
    @NonNull
    public static HologramLine fromMap(@NonNull final Map<String, Object> map, @Nullable final HologramPage parent, @NonNull final Location location) {
        if (map == null) {
            throw new NullPointerException("map is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        final String content = map.getOrDefault("content", Settings.DEFAULT_TEXT);
        final HologramLine line = new HologramLine(parent, location, content);
        if (map.containsKey("height")) {
            final Object height = map.get("height");
            if (height instanceof Double) {
                line.setHeight((double)height);
            }
        }
        if (map.containsKey("flags")) {
            final Object flags = map.get("flags");
            if (flags instanceof List) {
                try {
                    line.addFlags((EnumFlag[])((List)flags).stream().map(EnumFlag::valueOf).toArray(EnumFlag[]::new));
                }
                catch (final Exception e) {
                    Log.warn("Flags for line %s seem to be invalid!", content);
                }
            }
        }
        if (map.containsKey("permission")) {
            final Object permission = map.get("permission");
            if (permission instanceof String) {
                line.setPermission((String)permission);
            }
        }
        if (map.containsKey("offsetX")) {
            final Object offsetX = map.get("offsetX");
            if (offsetX instanceof Double) {
                line.setOffsetX((double)offsetX);
            }
        }
        if (map.containsKey("offsetZ")) {
            final Object offsetZ = map.get("offsetZ");
            if (offsetZ instanceof Double) {
                line.setOffsetZ((double)offsetZ);
            }
        }
        if (map.containsKey("facing")) {
            final Object facing = map.get("facing");
            if (facing instanceof Double) {
                line.setFacing(((Double)facing).floatValue());
            }
        }
        return line;
    }
    
    public HologramLine(@Nullable final HologramPage parent, @NonNull final Location location, @NotNull final String content) {
        super(location);
        this.playerTextMap = new ConcurrentHashMap<UUID, String>();
        this.lastTextMap = new ConcurrentHashMap<UUID, String>();
        this.entityIds = new int[2];
        this.offsetX = new AtomicDouble(0.0);
        this.offsetY = new AtomicDouble(0.0);
        this.offsetZ = new AtomicDouble(0.0);
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        this.parent = parent;
        final NMS nms = NMS.getInstance();
        this.entityIds[0] = nms.getFreeEntityId();
        this.entityIds[1] = nms.getFreeEntityId();
        this.content = content;
        this.type = HologramLineType.UNKNOWN;
        this.height = Settings.DEFAULT_HEIGHT_TEXT;
        this.parseContent();
    }
    
    @Override
    public String toString() {
        return "DefaultHologramLine{content=" + this.content + "} " + super.toString();
    }
    
    public void setContent(@Nullable final String content) {
        this.content = ((content == null) ? "" : content);
        this.parseContent();
        this.update(true, new Player[0]);
    }
    
    @Override
    public void enable() {
        super.enable();
        this.show(new Player[0]);
    }
    
    @Override
    public void disable() {
        super.disable();
        this.hide(new Player[0]);
    }
    
    public void parseContent() {
        final HologramLineType prevType = this.type;
        final String contentU = this.content.toUpperCase(Locale.ROOT);
        if (contentU.startsWith("#ICON:")) {
            this.type = HologramLineType.ICON;
            if (prevType != this.type) {
                this.height = Settings.DEFAULT_HEIGHT_ICON;
            }
            this.item = new HologramItem(this.content.substring("#ICON:".length()));
            this.containsPlaceholders = PAPI.containsPlaceholders(this.item.getContent());
        }
        else if (contentU.startsWith("#SMALLHEAD:")) {
            this.type = HologramLineType.SMALLHEAD;
            if (prevType != this.type) {
                this.height = Settings.DEFAULT_HEIGHT_SMALLHEAD;
            }
            this.item = new HologramItem(this.content.substring("#SMALLHEAD:".length()));
            this.containsPlaceholders = PAPI.containsPlaceholders(this.item.getContent());
        }
        else if (contentU.startsWith("#HEAD:")) {
            this.type = HologramLineType.HEAD;
            if (prevType != this.type) {
                this.height = Settings.DEFAULT_HEIGHT_HEAD;
            }
            this.item = new HologramItem(this.content.substring("#HEAD:".length()));
            this.containsPlaceholders = PAPI.containsPlaceholders(this.item.getContent());
        }
        else {
            if (contentU.startsWith("#ENTITY:")) {
                this.type = HologramLineType.ENTITY;
                this.entity = new HologramEntity(this.content.substring("#ENTITY:".length()));
                this.height = NMS.getInstance().getEntityHeight(this.entity.getType()) + 0.15;
                this.setOffsetY(-(this.height + (Version.afterOrEqual(13) ? 0.1 : 0.2)));
                return;
            }
            this.type = HologramLineType.TEXT;
            if (prevType != this.type) {
                this.height = Settings.DEFAULT_HEIGHT_TEXT;
            }
            this.text = this.parseCustomReplacements();
            this.containsAnimations = HologramLine.DECENT_HOLOGRAMS.getAnimationManager().containsAnimations(this.text);
            this.containsPlaceholders = PAPI.containsPlaceholders(this.text);
        }
        this.setOffsetY(this.type.getOffsetY());
    }
    
    @NonNull
    public Map<String, Object> serializeToMap() {
        final Map<String, Object> map = new LinkedHashMap<String, Object>();
        map.put("content", this.content);
        map.put("height", this.height);
        if (!this.flags.isEmpty()) {
            map.put("flags", this.flags.stream().map((Function<? super Object, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        if (this.permission != null && !this.permission.trim().isEmpty()) {
            map.put("permission", this.permission);
        }
        if (this.getOffsetX() != 0.0) {
            map.put("offsetX", this.offsetX);
        }
        if (this.getOffsetZ() != 0.0) {
            map.put("offsetZ", this.offsetZ);
        }
        if (this.parent == null || this.getFacing() != this.parent.getParent().getFacing()) {
            map.put("facing", this.facing);
        }
        return map;
    }
    
    @NonNull
    public HologramLine clone(@Nullable final HologramPage parent, @NonNull final Location location) {
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        final HologramLine line = new HologramLine(parent, location, this.getContent());
        line.setHeight(this.getHeight());
        line.setOffsetY(this.getOffsetY());
        line.setOffsetX(this.getOffsetX());
        line.setOffsetZ(this.getOffsetZ());
        line.setFacing(this.getFacing());
        line.setPermission(this.getPermission());
        line.addFlags((EnumFlag[])this.getFlags().toArray(new EnumFlag[0]));
        return line;
    }
    
    @NonNull
    public HologramLineType getType() {
        return (this.type != null) ? this.type : HologramLineType.UNKNOWN;
    }
    
    @NotNull
    private String getText(@NonNull final Player player, final boolean update) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (this.type != HologramLineType.TEXT) {
            return "";
        }
        final UUID uuid = player.getUniqueId();
        String string = this.playerTextMap.get(uuid);
        if (update || string == null) {
            string = ((this.text == null) ? "" : this.text);
            if (!this.hasFlag(EnumFlag.DISABLE_PLACEHOLDERS)) {
                string = this.parsePlaceholders(string, player, this.containsPlaceholders);
            }
            this.playerTextMap.put(uuid, string);
        }
        if (this.containsAnimations && !this.hasFlag(EnumFlag.DISABLE_ANIMATIONS)) {
            string = HologramLine.DECENT_HOLOGRAMS.getAnimationManager().parseTextAnimations(string);
            if (Settings.ALLOW_PLACEHOLDERS_INSIDE_ANIMATIONS && !this.hasFlag(EnumFlag.DISABLE_PLACEHOLDERS)) {
                string = this.parsePlaceholders(string, player, true);
            }
        }
        return Common.colorize(string);
    }
    
    @NonNull
    private List<Player> getPlayers(final boolean onlyViewers, final Player... players) {
        List<Player> playerList;
        if (players == null || players.length == 0) {
            playerList = (onlyViewers ? this.getViewerPlayers() : new ArrayList<Player>(Bukkit.getOnlinePlayers()));
        }
        else {
            playerList = Arrays.asList(players);
        }
        return playerList;
    }
    
    @NotNull
    private String parsePlaceholders(@NotNull String string, @NonNull final Player player, final boolean papi) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        string = string.replace("{player}", player.getName());
        string = string.replace("{page}", String.valueOf((this.parent != null) ? (this.parent.getIndex() + 1) : 1));
        string = string.replace("{pages}", String.valueOf((this.parent != null) ? this.parent.getParent().size() : 1));
        if (papi) {
            string = PAPI.setPlaceholders(player, string);
            if (string == null) {
                string = "";
            }
        }
        return string;
    }
    
    @NonNull
    private String parseCustomReplacements() {
        if (!this.content.isEmpty()) {
            for (final Map.Entry<String, String> replacement : Settings.CUSTOM_REPLACEMENTS.entrySet()) {
                this.content = this.content.replace(replacement.getKey(), replacement.getValue());
            }
        }
        return this.content;
    }
    
    public boolean hasPermission(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.permission == null || this.permission.isEmpty() || player.hasPermission(this.permission);
    }
    
    public void updateVisibility(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (this.isVisible(player) && (!this.hasPermission(player) || !this.isInDisplayRange(player))) {
            this.hide(player);
        }
        else if (!this.isVisible(player) && this.hasPermission(player) && this.isInDisplayRange(player)) {
            this.show(player);
        }
    }
    
    public void show(final Player... players) {
        if (this.isDisabled()) {
            return;
        }
        final List<Player> playerList = this.getPlayers(false, players);
        final NMS nms = NMS.getInstance();
        for (final Player player : playerList) {
            if (player == null) {
                continue;
            }
            if (this.parent != null && this.parent.getParent().isHideState(player)) {
                continue;
            }
            if (this.isVisible(player) || !this.canShow(player) || !this.isInDisplayRange(player)) {
                continue;
            }
            switch (this.type) {
                case TEXT: {
                    nms.showFakeEntityArmorStand(player, this.getLocation(), this.entityIds[0], true, true, false);
                    nms.updateFakeEntityCustomName(player, this.getText(player, true), this.entityIds[0]);
                    break;
                }
                case HEAD:
                case SMALLHEAD: {
                    nms.showFakeEntityArmorStand(player, this.getLocation(), this.entityIds[0], true, HologramLineType.HEAD != this.type, false);
                    final ItemStack itemStack = HologramItem.parseItemStack(this.item.getContent(), player);
                    nms.helmetFakeEntity(player, itemStack, this.entityIds[0]);
                    break;
                }
                case ICON: {
                    nms.showFakeEntityArmorStand(player, this.getLocation(), this.entityIds[0], true, true, false);
                    final ItemStack itemStack2 = HologramItem.parseItemStack(this.item.getContent(), player);
                    nms.showFakeEntityItem(player, this.getLocation(), itemStack2, this.entityIds[1]);
                    nms.attachFakeEntity(player, this.entityIds[0], this.entityIds[1]);
                    break;
                }
                case ENTITY: {
                    final EntityType entityType = new HologramEntity(PAPI.setPlaceholders(player, this.getEntity().getContent())).getType();
                    if (entityType == null) {
                        break;
                    }
                    if (!DecentEntityType.isAllowed(entityType)) {
                        break;
                    }
                    nms.showFakeEntityArmorStand(player, this.getLocation(), this.entityIds[0], true, true, false);
                    if (this.entity.getType().isAlive()) {
                        nms.showFakeEntityLiving(player, this.getLocation(), entityType, this.entityIds[1]);
                    }
                    else {
                        nms.showFakeEntity(player, this.getLocation(), entityType, this.entityIds[1]);
                    }
                    nms.attachFakeEntity(player, this.entityIds[0], this.entityIds[1]);
                    break;
                }
            }
            this.viewers.add(player.getUniqueId());
        }
    }
    
    public void update(final Player... players) {
        this.update(false, players);
    }
    
    public void update(final boolean force, final Player... players) {
        if (this.isDisabled() || this.hasFlag(EnumFlag.DISABLE_UPDATING)) {
            return;
        }
        final List<Player> playerList = this.getPlayers(true, players);
        final NMS nms = NMS.getInstance();
        for (final Player player : playerList) {
            if (this.type == HologramLineType.TEXT) {
                final UUID uuid = player.getUniqueId();
                final String lastText = this.lastTextMap.get(uuid);
                final String updatedText = this.getText(player, true);
                if (updatedText.equals(lastText)) {
                    continue;
                }
                this.lastTextMap.put(uuid, updatedText);
                nms.updateFakeEntityCustomName(player, updatedText, this.entityIds[0]);
            }
            else if ((this.type == HologramLineType.HEAD || this.type == HologramLineType.SMALLHEAD) && (this.containsPlaceholders || force)) {
                nms.helmetFakeEntity(player, HologramItem.parseItemStack(this.getItem().getContent(), player), this.entityIds[0]);
            }
            else {
                if (this.type != HologramLineType.ICON || (!this.containsPlaceholders && !force)) {
                    continue;
                }
                nms.updateFakeEntityItem(player, HologramItem.parseItemStack(this.getItem().getContent(), player), this.entityIds[1]);
            }
        }
    }
    
    public void updateLocation(final boolean updateRotation, final Player... players) {
        if (this.isDisabled()) {
            return;
        }
        final List<Player> playerList = this.getPlayers(true, players);
        for (final Player player : playerList) {
            if (this.type == HologramLineType.ENTITY && updateRotation) {
                this.hide(new Player[0]);
                this.show(new Player[0]);
            }
            else {
                NMS.getInstance().teleportFakeEntity(player, this.getLocation(), this.entityIds[0]);
            }
        }
    }
    
    public void updateAnimations(final Player... players) {
        if (this.isDisabled() || this.type != HologramLineType.TEXT || this.hasFlag(EnumFlag.DISABLE_ANIMATIONS)) {
            return;
        }
        final List<Player> playerList = this.getPlayers(true, players);
        final NMS nms = NMS.getInstance();
        for (final Player player : playerList) {
            final UUID uuid = player.getUniqueId();
            final String lastText = this.lastTextMap.get(uuid);
            final String updatedText = this.getText(player, false);
            if (!updatedText.equals(lastText)) {
                this.lastTextMap.put(uuid, updatedText);
                nms.updateFakeEntityCustomName(player, updatedText, this.entityIds[0]);
            }
        }
    }
    
    public void hide(final Player... players) {
        final List<Player> playerList = this.getPlayers(true, players);
        for (final Player player : playerList) {
            NMS.getInstance().hideFakeEntities(player, this.entityIds[0], this.entityIds[1]);
            this.viewers.remove(player.getUniqueId());
        }
    }
    
    public boolean isInDisplayRange(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.parent == null || this.parent.getParent().isInDisplayRange(player);
    }
    
    public boolean isInUpdateRange(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.parent == null || this.parent.getParent().isInUpdateRange(player);
    }
    
    public double getOffsetX() {
        return this.offsetX.get();
    }
    
    public double getOffsetY() {
        return this.offsetY.get();
    }
    
    public double getOffsetZ() {
        return this.offsetZ.get();
    }
    
    public void setOffsetX(final double offsetX) {
        this.offsetX.set(offsetX);
    }
    
    public void setOffsetY(final double offsetY) {
        this.offsetY.set(offsetY);
    }
    
    public void setOffsetZ(final double offsetZ) {
        this.offsetZ.set(offsetZ);
    }
    
    @Override
    public boolean hasFlag(@NonNull final EnumFlag flag) {
        if (flag == null) {
            throw new NullPointerException("flag is marked non-null but is null");
        }
        return super.hasFlag(flag) || (this.parent != null && this.parent.getParent().hasFlag(flag));
    }
    
    @Override
    public boolean canShow(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return super.canShow(player) && (this.parent == null || this.parent.getParent().canShow(player));
    }
    
    @Generated
    public HologramPage getParent() {
        return this.parent;
    }
    
    @Generated
    public Map<UUID, String> getPlayerTextMap() {
        return this.playerTextMap;
    }
    
    @Generated
    public Map<UUID, String> getLastTextMap() {
        return this.lastTextMap;
    }
    
    @Generated
    public int[] getEntityIds() {
        return this.entityIds;
    }
    
    @Generated
    public double getHeight() {
        return this.height;
    }
    
    @Generated
    public String getContent() {
        return this.content;
    }
    
    @Generated
    public String getText() {
        return this.text;
    }
    
    @Generated
    public HologramItem getItem() {
        return this.item;
    }
    
    @Generated
    public HologramEntity getEntity() {
        return this.entity;
    }
    
    @Generated
    public boolean isContainsAnimations() {
        return this.containsAnimations;
    }
    
    @Generated
    public boolean isContainsPlaceholders() {
        return this.containsPlaceholders;
    }
    
    @Generated
    public void setType(final HologramLineType type) {
        this.type = type;
    }
    
    @Generated
    public void setEntityIds(final int[] entityIds) {
        this.entityIds = entityIds;
    }
    
    @Generated
    public void setHeight(final double height) {
        this.height = height;
    }
    
    @Generated
    public void setText(final String text) {
        this.text = text;
    }
    
    @Generated
    public void setItem(final HologramItem item) {
        this.item = item;
    }
    
    @Generated
    public void setEntity(final HologramEntity entity) {
        this.entity = entity;
    }
    
    @Generated
    public void setContainsAnimations(final boolean containsAnimations) {
        this.containsAnimations = containsAnimations;
    }
    
    @Generated
    public void setContainsPlaceholders(final boolean containsPlaceholders) {
        this.containsPlaceholders = containsPlaceholders;
    }
    
    static {
        DECENT_HOLOGRAMS = DecentHologramsAPI.get();
    }
}
