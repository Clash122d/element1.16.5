// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Set;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.Particle;
import org.bukkit.WorldBorder;
import org.bukkit.SoundCategory;
import org.bukkit.Sound;
import org.bukkit.WorldType;
import java.io.File;
import org.bukkit.Difficulty;
import org.bukkit.block.Biome;
import org.bukkit.ChunkSnapshot;
import org.bukkit.Effect;
import org.bukkit.Material;
import org.bukkit.entity.FallingBlock;
import org.bukkit.material.MaterialData;
import org.bukkit.util.Consumer;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.entity.LivingEntity;
import java.util.List;
import org.bukkit.entity.LightningStrike;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.BlockChangeDelegate;
import org.bukkit.TreeType;
import org.bukkit.entity.Arrow;
import org.bukkit.util.Vector;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.block.Block;
import java.util.UUID;
import org.bukkit.World;

public class FakeWorld implements World
{
    private final String name;
    private final World.Environment env;
    private final UUID uid;
    
    public FakeWorld(final String string, final World.Environment environment) {
        this.name = string;
        this.env = environment;
        this.uid = UUID.randomUUID();
    }
    
    public Block getBlockAt(final int x, final int y, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Block getBlockAt(final Location location) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getBlockTypeIdAt(final int x, final int y, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getBlockTypeIdAt(final Location location) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getHighestBlockYAt(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getHighestBlockYAt(final Location location) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Block getHighestBlockAt(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Block getHighestBlockAt(final Location location) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Chunk getChunkAt(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Chunk getChunkAt(final Location location) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Chunk getChunkAt(final Block block) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean isChunkLoaded(final Chunk chunk) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Chunk[] getLoadedChunks() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void loadChunk(final Chunk chunk) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean isChunkLoaded(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean isChunkInUse(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void loadChunk(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean loadChunk(final int x, final int z, final boolean generate) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean unloadChunk(final Chunk chunk) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean unloadChunk(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean unloadChunk(final int x, final int z, final boolean save) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean unloadChunk(final int x, final int z, final boolean save, final boolean safe) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean unloadChunkRequest(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean unloadChunkRequest(final int x, final int z, final boolean safe) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean regenerateChunk(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean refreshChunk(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Item dropItem(final Location location, final ItemStack item) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Item dropItemNaturally(final Location location, final ItemStack item) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Arrow spawnArrow(final Location location, final Vector direction, final float speed, final float spread) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T extends Arrow> T spawnArrow(final Location location, final Vector direction, final float speed, final float spread, final Class<T> clazz) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean generateTree(final Location location, final TreeType type) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean generateTree(final Location loc, final TreeType type, final BlockChangeDelegate delegate) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Entity spawnEntity(final Location loc, final EntityType type) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public LightningStrike strikeLightning(final Location loc) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public LightningStrike strikeLightningEffect(final Location loc) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public List<Entity> getEntities() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public List<LivingEntity> getLivingEntities() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    @SafeVarargs
    public final <T extends Entity> Collection<T> getEntitiesByClass(final Class<T>... classes) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T extends Entity> Collection<T> getEntitiesByClass(final Class<T> cls) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Collection<Entity> getEntitiesByClasses(final Class<?>... classes) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public List<Player> getPlayers() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Collection<Entity> getNearbyEntities(final Location location, final double x, final double y, final double z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public String getName() {
        return this.name;
    }
    
    public UUID getUID() {
        return this.uid;
    }
    
    public Location getSpawnLocation() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean setSpawnLocation(final Location location) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean setSpawnLocation(final int x, final int y, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public long getTime() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setTime(final long time) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public long getFullTime() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setFullTime(final long time) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean hasStorm() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setStorm(final boolean hasStorm) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getWeatherDuration() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setWeatherDuration(final int duration) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean isThundering() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setThundering(final boolean thundering) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getThunderDuration() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setThunderDuration(final int duration) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean createExplosion(final double x, final double y, final double z, final float power) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean createExplosion(final double x, final double y, final double z, final float power, final boolean setFire) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean createExplosion(final double x, final double y, final double z, final float power, final boolean setFire, final boolean breakBlocks) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean createExplosion(final Location loc, final float power) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean createExplosion(final Location loc, final float power, final boolean setFire) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public World.Environment getEnvironment() {
        return this.env;
    }
    
    public long getSeed() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean getPVP() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setPVP(final boolean pvp) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public ChunkGenerator getGenerator() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void save() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public List<BlockPopulator> getPopulators() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T extends Entity> T spawn(final Location location, final Class<T> clazz) throws IllegalArgumentException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T extends Entity> T spawn(final Location location, final Class<T> clazz, final Consumer<T> function) throws IllegalArgumentException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public FallingBlock spawnFallingBlock(final Location location, final MaterialData data) throws IllegalArgumentException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public FallingBlock spawnFallingBlock(final Location location, final Material material, final byte data) throws IllegalArgumentException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public FallingBlock spawnFallingBlock(final Location location, final int blockId, final byte blockData) throws IllegalArgumentException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void playEffect(final Location location, final Effect effect, final int data) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void playEffect(final Location location, final Effect effect, final int data, final int radius) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T> void playEffect(final Location location, final Effect effect, final T data) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T> void playEffect(final Location location, final Effect effect, final T data, final int radius) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public ChunkSnapshot getEmptyChunkSnapshot(final int x, final int z, final boolean includeBiome, final boolean includeBiomeTempRain) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setSpawnFlags(final boolean allowMonsters, final boolean allowAnimals) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean getAllowAnimals() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean getAllowMonsters() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Biome getBiome(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setBiome(final int x, final int z, final Biome bio) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public double getTemperature(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public double getHumidity(final int x, final int z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getMaxHeight() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getSeaLevel() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean getKeepSpawnInMemory() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setKeepSpawnInMemory(final boolean keepLoaded) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean isAutoSave() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setAutoSave(final boolean value) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setDifficulty(final Difficulty difficulty) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Difficulty getDifficulty() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public File getWorldFolder() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public WorldType getWorldType() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean canGenerateStructures() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public long getTicksPerAnimalSpawns() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setTicksPerAnimalSpawns(final int ticksPerAnimalSpawns) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public long getTicksPerMonsterSpawns() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setTicksPerMonsterSpawns(final int ticksPerMonsterSpawns) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getMonsterSpawnLimit() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setMonsterSpawnLimit(final int limit) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getAnimalSpawnLimit() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setAnimalSpawnLimit(final int limit) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getWaterAnimalSpawnLimit() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setWaterAnimalSpawnLimit(final int limit) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public int getAmbientSpawnLimit() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setAmbientSpawnLimit(final int limit) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void playSound(final Location location, final Sound sound, final float volume, final float pitch) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void playSound(final Location location, final String sound, final float volume, final float pitch) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void playSound(final Location location, final Sound sound, final SoundCategory category, final float volume, final float pitch) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void playSound(final Location location, final String sound, final SoundCategory category, final float volume, final float pitch) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public String[] getGameRules() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public String getGameRuleValue(final String rule) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean setGameRuleValue(final String rule, final String value) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean isGameRule(final String rule) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public WorldBorder getWorldBorder() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void spawnParticle(final Particle particle, final Location location, final int count) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void spawnParticle(final Particle particle, final double x, final double y, final double z, final int count) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T> void spawnParticle(final Particle particle, final Location location, final int count, final T data) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T> void spawnParticle(final Particle particle, final double x, final double y, final double z, final int count, final T data) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void spawnParticle(final Particle particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void spawnParticle(final Particle particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T> void spawnParticle(final Particle particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ, final T data) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T> void spawnParticle(final Particle particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final T data) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void spawnParticle(final Particle particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void spawnParticle(final Particle particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T> void spawnParticle(final Particle particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra, final T data) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public <T> void spawnParticle(final Particle particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra, final T data) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void setMetadata(final String metadataKey, final MetadataValue newMetadataValue) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public List<MetadataValue> getMetadata(final String metadataKey) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public boolean hasMetadata(final String metadataKey) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void removeMetadata(final String metadataKey, final Plugin owningPlugin) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public void sendPluginMessage(final Plugin source, final String channel, final byte[] message) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    public Set<String> getListeningPluginChannels() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
