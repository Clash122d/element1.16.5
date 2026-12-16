// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.blocks;

import com.sk89q.worldedit.world.storage.InvalidFormatException;
import com.sk89q.jnbt.NBTUtils;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.sk89q.jnbt.IntTag;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.ShortTag;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BaseBlock;

@Deprecated(forRemoval = true)
public class MobSpawnerBlock extends BaseBlock
{
    private String mobType;
    private short delay;
    private short spawnCount;
    private short spawnRange;
    private CompoundTag spawnData;
    private ListTag spawnPotentials;
    private short minSpawnDelay;
    private short maxSpawnDelay;
    private short maxNearbyEntities;
    private short requiredPlayerRange;
    
    public MobSpawnerBlock(final BlockState blockState) {
        super(blockState);
        this.delay = -1;
        this.spawnCount = 4;
        this.spawnRange = 4;
        this.minSpawnDelay = 200;
        this.maxSpawnDelay = 800;
        this.maxNearbyEntities = 6;
        this.requiredPlayerRange = 16;
    }
    
    public MobSpawnerBlock(final BlockState blockState, final String mobType) {
        super(blockState);
        this.delay = -1;
        this.spawnCount = 4;
        this.spawnRange = 4;
        this.minSpawnDelay = 200;
        this.maxSpawnDelay = 800;
        this.maxNearbyEntities = 6;
        this.requiredPlayerRange = 16;
        this.mobType = mobType;
    }
    
    public String getMobType() {
        return this.mobType;
    }
    
    public void setMobType(final String mobType) {
        this.mobType = mobType;
    }
    
    public short getDelay() {
        return this.delay;
    }
    
    public void setDelay(final short delay) {
        this.delay = delay;
    }
    
    @Override
    public boolean hasNbtData() {
        return true;
    }
    
    @Override
    public String getNbtId() {
        return "minecraft:mob_spawner";
    }
    
    @Override
    public CompoundTag getNbtData() {
        final Map<String, Tag> values = new HashMap<String, Tag>();
        values.put("Delay", new ShortTag(this.delay));
        values.put("SpawnCount", new ShortTag(this.spawnCount));
        values.put("SpawnRange", new ShortTag(this.spawnRange));
        values.put("MinSpawnDelay", new ShortTag(this.minSpawnDelay));
        values.put("MaxSpawnDelay", new ShortTag(this.maxSpawnDelay));
        values.put("MaxNearbyEntities", new ShortTag(this.maxNearbyEntities));
        values.put("RequiredPlayerRange", new ShortTag(this.requiredPlayerRange));
        if (this.spawnData == null) {
            values.put("SpawnData", new CompoundTag((Map<String, Tag>)ImmutableMap.of((Object)"id", (Object)new StringTag(this.mobType))));
        }
        else {
            values.put("SpawnData", new CompoundTag(this.spawnData.getValue()));
        }
        if (this.spawnPotentials == null) {
            values.put("SpawnPotentials", new ListTag(CompoundTag.class, (List<? extends Tag>)ImmutableList.of((Object)new CompoundTag((Map<String, Tag>)ImmutableMap.of((Object)"Weight", (Object)new IntTag(1), (Object)"Entity", (Object)new CompoundTag((Map<String, Tag>)ImmutableMap.of((Object)"id", (Object)new StringTag(this.mobType))))))));
        }
        else {
            values.put("SpawnPotentials", new ListTag(CompoundTag.class, this.spawnPotentials.getValue()));
        }
        return new CompoundTag(values);
    }
    
    @Override
    public void setNbtData(final CompoundTag rootTag) {
        if (rootTag == null) {
            return;
        }
        final Map<String, Tag> values = rootTag.getValue();
        final Tag t = values.get("id");
        if (!(t instanceof StringTag) || !((StringTag)t).getValue().equals(this.getNbtId())) {
            throw new RuntimeException(String.format("'%s' tile entity expected", this.getNbtId()));
        }
        try {
            final CompoundTag spawnDataTag = NBTUtils.getChildTag(values, "SpawnData", CompoundTag.class);
            final String mobType = spawnDataTag.getString("id");
            if (mobType.equals("")) {
                throw new InvalidFormatException("No spawn id.");
            }
            this.mobType = mobType;
            this.spawnData = spawnDataTag;
        }
        catch (final InvalidFormatException ignored) {
            throw new RuntimeException("Invalid mob spawner data: no SpawnData and/or no Delay");
        }
        try {
            final ShortTag delayTag = NBTUtils.getChildTag(values, "Delay", ShortTag.class);
            this.delay = delayTag.getValue();
        }
        catch (final InvalidFormatException ignored) {
            this.delay = -1;
        }
        ShortTag spawnCountTag = null;
        ShortTag spawnRangeTag = null;
        ShortTag minSpawnDelayTag = null;
        ShortTag maxSpawnDelayTag = null;
        ShortTag maxNearbyEntitiesTag = null;
        ShortTag requiredPlayerRangeTag = null;
        ListTag spawnPotentialsTag = null;
        try {
            spawnCountTag = NBTUtils.getChildTag(values, "SpawnCount", ShortTag.class);
        }
        catch (final InvalidFormatException ex) {}
        try {
            spawnRangeTag = NBTUtils.getChildTag(values, "SpawnRange", ShortTag.class);
        }
        catch (final InvalidFormatException ex2) {}
        try {
            minSpawnDelayTag = NBTUtils.getChildTag(values, "MinSpawnDelay", ShortTag.class);
        }
        catch (final InvalidFormatException ex3) {}
        try {
            maxSpawnDelayTag = NBTUtils.getChildTag(values, "MaxSpawnDelay", ShortTag.class);
        }
        catch (final InvalidFormatException ex4) {}
        try {
            maxNearbyEntitiesTag = NBTUtils.getChildTag(values, "MaxNearbyEntities", ShortTag.class);
        }
        catch (final InvalidFormatException ex5) {}
        try {
            requiredPlayerRangeTag = NBTUtils.getChildTag(values, "RequiredPlayerRange", ShortTag.class);
        }
        catch (final InvalidFormatException ex6) {}
        try {
            spawnPotentialsTag = NBTUtils.getChildTag(values, "SpawnPotentials", ListTag.class);
        }
        catch (final InvalidFormatException ex7) {}
        if (spawnCountTag != null) {
            this.spawnCount = spawnCountTag.getValue();
        }
        if (spawnRangeTag != null) {
            this.spawnRange = spawnRangeTag.getValue();
        }
        if (minSpawnDelayTag != null) {
            this.minSpawnDelay = minSpawnDelayTag.getValue();
        }
        if (maxSpawnDelayTag != null) {
            this.maxSpawnDelay = maxSpawnDelayTag.getValue();
        }
        if (maxNearbyEntitiesTag != null) {
            this.maxNearbyEntities = maxNearbyEntitiesTag.getValue();
        }
        if (requiredPlayerRangeTag != null) {
            this.requiredPlayerRange = requiredPlayerRangeTag.getValue();
        }
        if (spawnPotentialsTag != null) {
            this.spawnPotentials = new ListTag(CompoundTag.class, spawnPotentialsTag.getValue());
        }
    }
}
