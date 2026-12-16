// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.entity.Projectile;
import org.bukkit.permissions.PermissionAttachmentInfo;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.permissions.Permission;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.EntityEffect;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.World;
import org.bukkit.util.Vector;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.potion.PotionEffectType;
import java.util.Collection;
import org.bukkit.potion.PotionEffect;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.Egg;
import java.util.Set;
import org.bukkit.block.Block;
import java.util.List;
import java.util.HashSet;
import org.bukkit.GameMode;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.PlayerInventory;
import java.util.Map;
import org.bukkit.entity.Entity;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.WeatherType;
import org.bukkit.entity.EntityType;
import org.bukkit.Statistic;
import org.bukkit.Achievement;
import org.bukkit.map.MapView;
import org.bukkit.Material;
import org.bukkit.Effect;
import org.bukkit.Sound;
import org.bukkit.Note;
import org.bukkit.Instrument;
import org.bukkit.conversations.ConversationAbandonedEvent;
import org.bukkit.conversations.Conversation;
import java.net.InetSocketAddress;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import java.util.UUID;
import org.bukkit.entity.Player;

public class UUIDPlayer implements Player
{
    private final UUID uuid;
    
    public UUIDPlayer(final UUID uuid) {
        this.uuid = uuid;
    }
    
    public UUID getUniqueId() {
        return this.uuid;
    }
    
    public boolean isOnline() {
        return false;
    }
    
    public String getName() {
        return this.uuid.toString();
    }
    
    public Server getServer() {
        return Bukkit.getServer();
    }
    
    public String getDisplayName() {
        throw new UnsupportedOperationException();
    }
    
    public void setDisplayName(final String name) {
        throw new UnsupportedOperationException();
    }
    
    public String getPlayerListName() {
        throw new UnsupportedOperationException();
    }
    
    public void setPlayerListName(final String name) {
        throw new UnsupportedOperationException();
    }
    
    public void setCompassTarget(final Location loc) {
        throw new UnsupportedOperationException();
    }
    
    public Location getCompassTarget() {
        throw new UnsupportedOperationException();
    }
    
    public InetSocketAddress getAddress() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isConversing() {
        throw new UnsupportedOperationException();
    }
    
    public void acceptConversationInput(final String input) {
        throw new UnsupportedOperationException();
    }
    
    public boolean beginConversation(final Conversation conversation) {
        throw new UnsupportedOperationException();
    }
    
    public void abandonConversation(final Conversation conversation) {
        throw new UnsupportedOperationException();
    }
    
    public void abandonConversation(final Conversation conversation, final ConversationAbandonedEvent details) {
        throw new UnsupportedOperationException();
    }
    
    public void sendRawMessage(final String message) {
        throw new UnsupportedOperationException();
    }
    
    public void kickPlayer(final String message) {
        throw new UnsupportedOperationException();
    }
    
    public void chat(final String msg) {
        throw new UnsupportedOperationException();
    }
    
    public boolean performCommand(final String command) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isSneaking() {
        throw new UnsupportedOperationException();
    }
    
    public void setSneaking(final boolean sneak) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isSprinting() {
        throw new UnsupportedOperationException();
    }
    
    public void setSprinting(final boolean sprinting) {
        throw new UnsupportedOperationException();
    }
    
    public void saveData() {
        throw new UnsupportedOperationException();
    }
    
    public void loadData() {
        throw new UnsupportedOperationException();
    }
    
    public void setSleepingIgnored(final boolean isSleeping) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isSleepingIgnored() {
        throw new UnsupportedOperationException();
    }
    
    public void playNote(final Location loc, final byte instrument, final byte note) {
        throw new UnsupportedOperationException();
    }
    
    public void playNote(final Location loc, final Instrument instrument, final Note note) {
        throw new UnsupportedOperationException();
    }
    
    public void playSound(final Location location, final Sound sound, final float volume, final float pitch) {
        throw new UnsupportedOperationException();
    }
    
    public void playSound(final Location location, final String sound, final float volume, final float pitch) {
        throw new UnsupportedOperationException();
    }
    
    public void playEffect(final Location loc, final Effect effect, final int data) {
        throw new UnsupportedOperationException();
    }
    
    public <T> void playEffect(final Location loc, final Effect effect, final T data) {
        throw new UnsupportedOperationException();
    }
    
    public void sendBlockChange(final Location loc, final Material material, final byte data) {
        throw new UnsupportedOperationException();
    }
    
    public boolean sendChunkChange(final Location loc, final int sx, final int sy, final int sz, final byte[] data) {
        throw new UnsupportedOperationException();
    }
    
    public void sendBlockChange(final Location loc, final int material, final byte data) {
        throw new UnsupportedOperationException();
    }
    
    public void sendSignChange(final Location loc, final String[] lines) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void sendMap(final MapView map) {
        throw new UnsupportedOperationException();
    }
    
    public void updateInventory() {
        throw new UnsupportedOperationException();
    }
    
    public void awardAchievement(final Achievement achievement) {
        throw new UnsupportedOperationException();
    }
    
    public void removeAchievement(final Achievement achievement) {
        throw new UnsupportedOperationException();
    }
    
    public boolean hasAchievement(final Achievement achievement) {
        throw new UnsupportedOperationException();
    }
    
    public void incrementStatistic(final Statistic statistic) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void decrementStatistic(final Statistic statistic) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void incrementStatistic(final Statistic statistic, final int amount) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void decrementStatistic(final Statistic statistic, final int amount) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void setStatistic(final Statistic statistic, final int newValue) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public int getStatistic(final Statistic statistic) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void incrementStatistic(final Statistic statistic, final Material material) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void decrementStatistic(final Statistic statistic, final Material material) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public int getStatistic(final Statistic statistic, final Material material) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void incrementStatistic(final Statistic statistic, final Material material, final int amount) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void decrementStatistic(final Statistic statistic, final Material material, final int amount) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void setStatistic(final Statistic statistic, final Material material, final int newValue) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void incrementStatistic(final Statistic statistic, final EntityType entityType) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void decrementStatistic(final Statistic statistic, final EntityType entityType) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public int getStatistic(final Statistic statistic, final EntityType entityType) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void incrementStatistic(final Statistic statistic, final EntityType entityType, final int amount) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void decrementStatistic(final Statistic statistic, final EntityType entityType, final int amount) {
        throw new UnsupportedOperationException();
    }
    
    public void setStatistic(final Statistic statistic, final EntityType entityType, final int newValue) {
        throw new UnsupportedOperationException();
    }
    
    public void setPlayerTime(final long time, final boolean relative) {
        throw new UnsupportedOperationException();
    }
    
    public long getPlayerTime() {
        throw new UnsupportedOperationException();
    }
    
    public long getPlayerTimeOffset() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isPlayerTimeRelative() {
        throw new UnsupportedOperationException();
    }
    
    public void resetPlayerTime() {
        throw new UnsupportedOperationException();
    }
    
    public void setPlayerWeather(final WeatherType type) {
        throw new UnsupportedOperationException();
    }
    
    public WeatherType getPlayerWeather() {
        throw new UnsupportedOperationException();
    }
    
    public void resetPlayerWeather() {
        throw new UnsupportedOperationException();
    }
    
    public void giveExp(final int amount) {
        throw new UnsupportedOperationException();
    }
    
    public void giveExpLevels(final int amount) {
        throw new UnsupportedOperationException();
    }
    
    public float getExp() {
        throw new UnsupportedOperationException();
    }
    
    public void setExp(final float exp) {
        throw new UnsupportedOperationException();
    }
    
    public int getLevel() {
        throw new UnsupportedOperationException();
    }
    
    public void setLevel(final int level) {
        throw new UnsupportedOperationException();
    }
    
    public int getTotalExperience() {
        throw new UnsupportedOperationException();
    }
    
    public void setTotalExperience(final int exp) {
        throw new UnsupportedOperationException();
    }
    
    public float getExhaustion() {
        throw new UnsupportedOperationException();
    }
    
    public void setExhaustion(final float value) {
        throw new UnsupportedOperationException();
    }
    
    public float getSaturation() {
        throw new UnsupportedOperationException();
    }
    
    public void setSaturation(final float value) {
        throw new UnsupportedOperationException();
    }
    
    public int getFoodLevel() {
        throw new UnsupportedOperationException();
    }
    
    public void setFoodLevel(final int value) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isBanned() {
        throw new UnsupportedOperationException();
    }
    
    public void setBanned(final boolean banned) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isWhitelisted() {
        throw new UnsupportedOperationException();
    }
    
    public void setWhitelisted(final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    public Player getPlayer() {
        throw new UnsupportedOperationException();
    }
    
    public long getFirstPlayed() {
        throw new UnsupportedOperationException();
    }
    
    public long getLastPlayed() {
        throw new UnsupportedOperationException();
    }
    
    public boolean hasPlayedBefore() {
        throw new UnsupportedOperationException();
    }
    
    public Location getBedSpawnLocation() {
        throw new UnsupportedOperationException();
    }
    
    public void setBedSpawnLocation(final Location location) {
        throw new UnsupportedOperationException();
    }
    
    public void setBedSpawnLocation(final Location location, final boolean force) {
        throw new UnsupportedOperationException();
    }
    
    public boolean getAllowFlight() {
        throw new UnsupportedOperationException();
    }
    
    public void setAllowFlight(final boolean flight) {
        throw new UnsupportedOperationException();
    }
    
    public void hidePlayer(final Player player) {
        throw new UnsupportedOperationException();
    }
    
    public void showPlayer(final Player player) {
        throw new UnsupportedOperationException();
    }
    
    public boolean canSee(final Player player) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isFlying() {
        throw new UnsupportedOperationException();
    }
    
    public void setFlying(final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    public void setFlySpeed(final float value) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public void setWalkSpeed(final float value) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public float getFlySpeed() {
        throw new UnsupportedOperationException();
    }
    
    public float getWalkSpeed() {
        throw new UnsupportedOperationException();
    }
    
    public void setTexturePack(final String url) {
        throw new UnsupportedOperationException();
    }
    
    public void setResourcePack(final String url) {
        throw new UnsupportedOperationException();
    }
    
    public Scoreboard getScoreboard() {
        throw new UnsupportedOperationException();
    }
    
    public void setScoreboard(final Scoreboard scoreboard) throws IllegalArgumentException, IllegalStateException {
        throw new UnsupportedOperationException();
    }
    
    public boolean isHealthScaled() {
        throw new UnsupportedOperationException();
    }
    
    public void setHealthScaled(final boolean scale) {
        throw new UnsupportedOperationException();
    }
    
    public void setHealthScale(final double scale) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }
    
    public double getHealthScale() {
        throw new UnsupportedOperationException();
    }
    
    public Entity getSpectatorTarget() {
        throw new UnsupportedOperationException();
    }
    
    public void setSpectatorTarget(final Entity entity) {
        throw new UnsupportedOperationException();
    }
    
    public void sendTitle(final String title, final String subtitle) {
        throw new UnsupportedOperationException();
    }
    
    public void resetTitle() {
        throw new UnsupportedOperationException();
    }
    
    public Player.Spigot spigot() {
        throw new UnsupportedOperationException();
    }
    
    public Map<String, Object> serialize() {
        throw new UnsupportedOperationException();
    }
    
    public PlayerInventory getInventory() {
        throw new UnsupportedOperationException();
    }
    
    public Inventory getEnderChest() {
        throw new UnsupportedOperationException();
    }
    
    public boolean setWindowProperty(final InventoryView.Property prop, final int value) {
        throw new UnsupportedOperationException();
    }
    
    public InventoryView getOpenInventory() {
        throw new UnsupportedOperationException();
    }
    
    public InventoryView openInventory(final Inventory inventory) {
        throw new UnsupportedOperationException();
    }
    
    public InventoryView openWorkbench(final Location location, final boolean force) {
        throw new UnsupportedOperationException();
    }
    
    public InventoryView openEnchanting(final Location location, final boolean force) {
        throw new UnsupportedOperationException();
    }
    
    public void openInventory(final InventoryView inventory) {
        throw new UnsupportedOperationException();
    }
    
    public void closeInventory() {
        throw new UnsupportedOperationException();
    }
    
    public ItemStack getItemInHand() {
        throw new UnsupportedOperationException();
    }
    
    public void setItemInHand(final ItemStack item) {
        throw new UnsupportedOperationException();
    }
    
    public ItemStack getItemOnCursor() {
        throw new UnsupportedOperationException();
    }
    
    public void setItemOnCursor(final ItemStack item) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isSleeping() {
        throw new UnsupportedOperationException();
    }
    
    public int getSleepTicks() {
        throw new UnsupportedOperationException();
    }
    
    public GameMode getGameMode() {
        throw new UnsupportedOperationException();
    }
    
    public void setGameMode(final GameMode mode) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isBlocking() {
        throw new UnsupportedOperationException();
    }
    
    public int getExpToLevel() {
        throw new UnsupportedOperationException();
    }
    
    public double getEyeHeight() {
        throw new UnsupportedOperationException();
    }
    
    public double getEyeHeight(final boolean ignorePose) {
        throw new UnsupportedOperationException();
    }
    
    public Location getEyeLocation() {
        throw new UnsupportedOperationException();
    }
    
    public List<Block> getLineOfSight(final HashSet<Byte> transparent, final int maxDistance) {
        throw new UnsupportedOperationException();
    }
    
    public List<Block> getLineOfSight(final Set<Material> transparent, final int maxDistance) {
        throw new UnsupportedOperationException();
    }
    
    public Block getTargetBlock(final HashSet<Byte> transparent, final int maxDistance) {
        throw new UnsupportedOperationException();
    }
    
    public Block getTargetBlock(final Set<Material> transparent, final int maxDistance) {
        throw new UnsupportedOperationException();
    }
    
    public List<Block> getLastTwoTargetBlocks(final HashSet<Byte> transparent, final int maxDistance) {
        throw new UnsupportedOperationException();
    }
    
    public List<Block> getLastTwoTargetBlocks(final Set<Material> transparent, final int maxDistance) {
        throw new UnsupportedOperationException();
    }
    
    public Egg throwEgg() {
        throw new UnsupportedOperationException();
    }
    
    public Snowball throwSnowball() {
        throw new UnsupportedOperationException();
    }
    
    public Arrow shootArrow() {
        throw new UnsupportedOperationException();
    }
    
    public int getRemainingAir() {
        throw new UnsupportedOperationException();
    }
    
    public void setRemainingAir(final int ticks) {
        throw new UnsupportedOperationException();
    }
    
    public int getMaximumAir() {
        throw new UnsupportedOperationException();
    }
    
    public void setMaximumAir(final int ticks) {
        throw new UnsupportedOperationException();
    }
    
    public int getMaximumNoDamageTicks() {
        throw new UnsupportedOperationException();
    }
    
    public void setMaximumNoDamageTicks(final int ticks) {
        throw new UnsupportedOperationException();
    }
    
    public double getLastDamage() {
        throw new UnsupportedOperationException();
    }
    
    public int _INVALID_getLastDamage() {
        throw new UnsupportedOperationException();
    }
    
    public void setLastDamage(final double damage) {
        throw new UnsupportedOperationException();
    }
    
    public void _INVALID_setLastDamage(final int damage) {
        throw new UnsupportedOperationException();
    }
    
    public int getNoDamageTicks() {
        throw new UnsupportedOperationException();
    }
    
    public void setNoDamageTicks(final int ticks) {
        throw new UnsupportedOperationException();
    }
    
    public Player getKiller() {
        throw new UnsupportedOperationException();
    }
    
    public boolean addPotionEffect(final PotionEffect effect) {
        throw new UnsupportedOperationException();
    }
    
    public boolean addPotionEffect(final PotionEffect effect, final boolean force) {
        throw new UnsupportedOperationException();
    }
    
    public boolean addPotionEffects(final Collection<PotionEffect> effects) {
        throw new UnsupportedOperationException();
    }
    
    public boolean hasPotionEffect(final PotionEffectType type) {
        throw new UnsupportedOperationException();
    }
    
    public void removePotionEffect(final PotionEffectType type) {
        throw new UnsupportedOperationException();
    }
    
    public Collection<PotionEffect> getActivePotionEffects() {
        throw new UnsupportedOperationException();
    }
    
    public boolean hasLineOfSight(final Entity other) {
        throw new UnsupportedOperationException();
    }
    
    public boolean getRemoveWhenFarAway() {
        throw new UnsupportedOperationException();
    }
    
    public void setRemoveWhenFarAway(final boolean remove) {
        throw new UnsupportedOperationException();
    }
    
    public EntityEquipment getEquipment() {
        throw new UnsupportedOperationException();
    }
    
    public void setCanPickupItems(final boolean pickup) {
        throw new UnsupportedOperationException();
    }
    
    public boolean getCanPickupItems() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isLeashed() {
        throw new UnsupportedOperationException();
    }
    
    public Entity getLeashHolder() throws IllegalStateException {
        throw new UnsupportedOperationException();
    }
    
    public boolean setLeashHolder(final Entity holder) {
        throw new UnsupportedOperationException();
    }
    
    public void damage(final double amount) {
        throw new UnsupportedOperationException();
    }
    
    public void _INVALID_damage(final int amount) {
        throw new UnsupportedOperationException();
    }
    
    public void damage(final double amount, final Entity source) {
        throw new UnsupportedOperationException();
    }
    
    public void _INVALID_damage(final int amount, final Entity source) {
        throw new UnsupportedOperationException();
    }
    
    public double getHealth() {
        throw new UnsupportedOperationException();
    }
    
    public int _INVALID_getHealth() {
        throw new UnsupportedOperationException();
    }
    
    public void setHealth(final double health) {
        throw new UnsupportedOperationException();
    }
    
    public void _INVALID_setHealth(final int health) {
        throw new UnsupportedOperationException();
    }
    
    public double getMaxHealth() {
        throw new UnsupportedOperationException();
    }
    
    public int _INVALID_getMaxHealth() {
        throw new UnsupportedOperationException();
    }
    
    public void setMaxHealth(final double health) {
        throw new UnsupportedOperationException();
    }
    
    public void _INVALID_setMaxHealth(final int health) {
        throw new UnsupportedOperationException();
    }
    
    public void resetMaxHealth() {
        throw new UnsupportedOperationException();
    }
    
    public Location getLocation() {
        throw new UnsupportedOperationException();
    }
    
    public Location getLocation(final Location loc) {
        throw new UnsupportedOperationException();
    }
    
    public void setVelocity(final Vector velocity) {
        throw new UnsupportedOperationException();
    }
    
    public Vector getVelocity() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isOnGround() {
        throw new UnsupportedOperationException();
    }
    
    public World getWorld() {
        throw new UnsupportedOperationException();
    }
    
    public boolean teleport(final Location location) {
        throw new UnsupportedOperationException();
    }
    
    public boolean teleport(final Location location, final PlayerTeleportEvent.TeleportCause cause) {
        throw new UnsupportedOperationException();
    }
    
    public boolean teleport(final Entity destination) {
        throw new UnsupportedOperationException();
    }
    
    public boolean teleport(final Entity destination, final PlayerTeleportEvent.TeleportCause cause) {
        throw new UnsupportedOperationException();
    }
    
    public List<Entity> getNearbyEntities(final double x, final double y, final double z) {
        throw new UnsupportedOperationException();
    }
    
    public int getEntityId() {
        throw new UnsupportedOperationException();
    }
    
    public int getFireTicks() {
        throw new UnsupportedOperationException();
    }
    
    public int getMaxFireTicks() {
        throw new UnsupportedOperationException();
    }
    
    public void setFireTicks(final int ticks) {
        throw new UnsupportedOperationException();
    }
    
    public void remove() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isDead() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isValid() {
        throw new UnsupportedOperationException();
    }
    
    public void sendMessage(final String message) {
        throw new UnsupportedOperationException();
    }
    
    public void sendMessage(final String[] messages) {
        throw new UnsupportedOperationException();
    }
    
    public Entity getPassenger() {
        throw new UnsupportedOperationException();
    }
    
    public boolean setPassenger(final Entity passenger) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isEmpty() {
        throw new UnsupportedOperationException();
    }
    
    public boolean eject() {
        throw new UnsupportedOperationException();
    }
    
    public float getFallDistance() {
        throw new UnsupportedOperationException();
    }
    
    public void setFallDistance(final float distance) {
        throw new UnsupportedOperationException();
    }
    
    public void setLastDamageCause(final EntityDamageEvent event) {
        throw new UnsupportedOperationException();
    }
    
    public EntityDamageEvent getLastDamageCause() {
        throw new UnsupportedOperationException();
    }
    
    public int getTicksLived() {
        throw new UnsupportedOperationException();
    }
    
    public void setTicksLived(final int value) {
        throw new UnsupportedOperationException();
    }
    
    public void playEffect(final EntityEffect type) {
        throw new UnsupportedOperationException();
    }
    
    public EntityType getType() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isInsideVehicle() {
        throw new UnsupportedOperationException();
    }
    
    public boolean leaveVehicle() {
        throw new UnsupportedOperationException();
    }
    
    public Entity getVehicle() {
        throw new UnsupportedOperationException();
    }
    
    public void setCustomNameVisible(final boolean flag) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isCustomNameVisible() {
        throw new UnsupportedOperationException();
    }
    
    public String getCustomName() {
        throw new UnsupportedOperationException();
    }
    
    public void setCustomName(final String name) {
        throw new UnsupportedOperationException();
    }
    
    public void setMetadata(final String metadataKey, final MetadataValue newMetadataValue) {
        throw new UnsupportedOperationException();
    }
    
    public List<MetadataValue> getMetadata(final String metadataKey) {
        throw new UnsupportedOperationException();
    }
    
    public boolean hasMetadata(final String metadataKey) {
        throw new UnsupportedOperationException();
    }
    
    public void removeMetadata(final String metadataKey, final Plugin owningPlugin) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isPermissionSet(final String name) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isPermissionSet(final Permission perm) {
        throw new UnsupportedOperationException();
    }
    
    public boolean hasPermission(final String name) {
        throw new UnsupportedOperationException();
    }
    
    public boolean hasPermission(final Permission perm) {
        throw new UnsupportedOperationException();
    }
    
    public PermissionAttachment addAttachment(final Plugin plugin, final String name, final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    public PermissionAttachment addAttachment(final Plugin plugin) {
        throw new UnsupportedOperationException();
    }
    
    public PermissionAttachment addAttachment(final Plugin plugin, final String name, final boolean value, final int ticks) {
        throw new UnsupportedOperationException();
    }
    
    public PermissionAttachment addAttachment(final Plugin plugin, final int ticks) {
        throw new UnsupportedOperationException();
    }
    
    public void removeAttachment(final PermissionAttachment attachment) {
        throw new UnsupportedOperationException();
    }
    
    public void recalculatePermissions() {
        throw new UnsupportedOperationException();
    }
    
    public Set<PermissionAttachmentInfo> getEffectivePermissions() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isOp() {
        throw new UnsupportedOperationException();
    }
    
    public void setOp(final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    public void sendPluginMessage(final Plugin source, final String channel, final byte[] message) {
        throw new UnsupportedOperationException();
    }
    
    public Set<String> getListeningPluginChannels() {
        throw new UnsupportedOperationException();
    }
    
    public <T extends Projectile> T launchProjectile(final Class<? extends T> projectile) {
        throw new UnsupportedOperationException();
    }
    
    public <T extends Projectile> T launchProjectile(final Class<? extends T> projectile, final Vector velocity) {
        throw new UnsupportedOperationException();
    }
}
