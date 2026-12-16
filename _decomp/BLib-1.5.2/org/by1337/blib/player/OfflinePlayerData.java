// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.player;

import org.bukkit.Bukkit;
import java.util.Objects;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.GameMode;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import org.by1337.blib.nbt.impl.DoubleNBT;
import org.by1337.blib.geom.Vec3d;
import org.by1337.blib.BLib;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import org.by1337.blib.nbt.impl.CompoundTag;

public class OfflinePlayerData
{
    private CompoundTag tag;
    
    public OfflinePlayerData(final CompoundTag tag) {
        this.tag = tag;
    }
    
    public static CompletableFuture<OfflinePlayerData> read(final UUID uuid) {
        return BLib.getApi().getParseCompoundTag().readOfflinePlayerData(uuid).thenApply(o -> {
            Object o2 = null;
            if (o == null) {
                o2 = null;
            }
            else {
                new(org.by1337.blib.player.OfflinePlayerData.class)();
                new OfflinePlayerData(o);
            }
            return o2;
        });
    }
    
    public short getSleepTimer() {
        return this.tag.getAsShort("SleepTimer", (short)0);
    }
    
    public short getFire() {
        return this.tag.getAsShort("Fire", (short)0);
    }
    
    public short getHurtTime() {
        return this.tag.getAsShort("HurtTime", (short)0);
    }
    
    public short getAir() {
        return this.tag.getAsShort("Air", (short)0);
    }
    
    public short getDeathTime() {
        return this.tag.getAsShort("DeathTime", (short)0);
    }
    
    @Deprecated
    public boolean isSpawnForced() {
        return this.tag.getAsBoolean("SpawnForced", false);
    }
    
    public boolean isInvulnerable() {
        return this.tag.getAsBoolean("Invulnerable", false);
    }
    
    public float getAbsorptionAmount() {
        return this.tag.getAsFloat("AbsorptionAmount", 0.0f);
    }
    
    public float getHealth() {
        return this.tag.getAsFloat("Health", 0.0f);
    }
    
    public float getFoodExhaustionLevel() {
        return this.tag.getAsFloat("foodExhaustionLevel", 0.0f);
    }
    
    public float getFallDistance() {
        return this.tag.getAsFloat("FallDistance", 0.0f);
    }
    
    public int getXpTotal() {
        return this.tag.getAsInt("XpTotal", 0);
    }
    
    public int getFoodLevel() {
        return this.tag.getAsInt("foodLevel", 0);
    }
    
    public int getXpLevel() {
        return this.tag.getAsInt("XpLevel", 0);
    }
    
    public int getScore() {
        return this.tag.getAsInt("Score", 0);
    }
    
    public int getXpSeed() {
        return this.tag.getAsInt("XpSeed", 0);
    }
    
    public int getDataVersion() {
        return this.tag.getAsInt("DataVersion", 0);
    }
    
    public int getSelectedItemSlot() {
        return this.tag.getAsInt("SelectedItemSlot", 0);
    }
    
    public int getPortalCooldown() {
        return this.tag.getAsInt("PortalCooldown", 0);
    }
    
    public byte getFallFlying() {
        return this.tag.getAsByte("FallFlying", (byte)0);
    }
    
    public UUID getUUID() {
        return this.tag.getAsMojangUUID("UUID");
    }
    
    public Vec3d getPos() {
        final List<Double> list = this.tag.getAsList("Pos", DoubleNBT.class, DoubleNBT::getValue);
        if (list.size() != 3) {
            throw new IllegalStateException("Expected Position-Array to be of length 3, but found " + list.size());
        }
        return new Vec3d(list.get(0), list.get(1), list.get(2));
    }
    
    public Map<Integer, CompoundTag> getEnderChest() {
        final List<CompoundTag> items = this.tag.getAsList("EnderItems", CompoundTag.class);
        final Map<Integer, CompoundTag> map = new HashMap<Integer, CompoundTag>();
        for (final CompoundTag item : items) {
            map.put(item.getAsInt("Slot"), item);
        }
        return map;
    }
    
    public Map<Integer, CompoundTag> getInventory() {
        final List<CompoundTag> items = this.tag.getAsList("Inventory", CompoundTag.class);
        final Map<Integer, CompoundTag> map = new HashMap<Integer, CompoundTag>();
        for (final CompoundTag item : items) {
            map.put(item.getAsInt("Slot"), item);
        }
        return map;
    }
    
    public GameMode getGameType() {
        final int type = this.tag.getAsInt("playerGameType", 0);
        return switch (type) {
            case 0 -> GameMode.SURVIVAL;
            case 1 -> GameMode.CREATIVE;
            case 2 -> GameMode.ADVENTURE;
            case 3 -> GameMode.SPECTATOR;
            default -> throw new IllegalStateException("Unexpected value: " + type);
        };
    }
    
    public boolean seenCredits() {
        return this.tag.getAsBoolean("seenCredits", false);
    }
    
    public Vec3d getVelocity() {
        return this.getMotion();
    }
    
    public Vec3d getMotion() {
        final List<Double> list = this.tag.getAsList("Motion", DoubleNBT.class, DoubleNBT::getValue);
        if (list.size() != 3) {
            throw new IllegalStateException("Expected Motion-Array to be of length 3, but found " + list.size());
        }
        return new Vec3d(list.get(0), list.get(1), list.get(2));
    }
    
    public String getDimension() {
        return this.tag.getAsString("Dimension", null);
    }
    
    public World getWorld() {
        final String dimension = this.getDimension();
        if (dimension == null) {
            throw new NullPointerException("Dimension is null");
        }
        return Bukkit.getWorld((NamespacedKey)Objects.requireNonNull(NamespacedKey.fromString(dimension), "bad world id " + dimension));
    }
    
    public long getLastLogin() {
        return this.tag.getAsCompoundTag("Paper").getAsLong("LastLogin", 0L);
    }
    
    public long getLastSeen() {
        return this.tag.getAsCompoundTag("Paper").getAsLong("LastSeen", 0L);
    }
    
    public long getFirstPlayed() {
        return this.tag.getAsCompoundTag("bukkit").getAsLong("firstPlayed", 0L);
    }
    
    public String getLastKnownName() {
        return this.tag.getAsCompoundTag("bukkit").getAsString("lastKnownName", null);
    }
    
    public int getWardenWarningLevel() {
        return this.tag.getAsCompoundTag("warden_spawn_tracker").getAsInt("warning_level", 0);
    }
    
    public int getWardenTicksSinceLastWarning() {
        return this.tag.getAsCompoundTag("warden_spawn_tracker").getAsInt("ticks_since_last_warning", 0);
    }
    
    public int getWardenCooldownTicks() {
        return this.tag.getAsCompoundTag("warden_spawn_tracker").getAsInt("cooldown_ticks", 0);
    }
    
    @Deprecated
    public Vec3d getLastDeathLocation() {
        final List<Double> list = this.tag.getAsCompoundTag("LastDeathLocation").getAsList("pos", DoubleNBT.class, DoubleNBT::getValue);
        if (list.size() != 3) {
            throw new IllegalStateException("Expected Position-Array to be of length 3, but found " + list.size());
        }
        return new Vec3d(list.get(0), list.get(1), list.get(2));
    }
    
    @Deprecated
    public String getLastDeathDimension() {
        return this.tag.getAsCompoundTag("LastDeathLocation").getAsString("dimension", null);
    }
    
    @Deprecated
    public World getLastDeathWorld() {
        final String dimension = this.getDimension();
        if (dimension == null) {
            throw new NullPointerException("Dimension is null");
        }
        return Bukkit.getWorld((NamespacedKey)Objects.requireNonNull(NamespacedKey.fromString(dimension), "bad world id " + dimension));
    }
}
