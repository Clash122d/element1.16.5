// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.FallingBlock;
import java.util.Map;

public class TempFallingBlock
{
    private static final Map<FallingBlock, TempFallingBlock> INSTANCES;
    private final FallingBlock fallingblock;
    private final Ability ability;
    private final long creation;
    private final boolean expire;
    private Runnable removeCallback;
    private boolean removed;
    
    public TempFallingBlock(final Location location, final Material material, final byte data, final Vector velocity, final Ability ability) {
        this(location, material, data, velocity, ability, false);
    }
    
    public TempFallingBlock(final Location location, final Material material, final byte data, final Vector velocity, final Ability ability, final boolean expire) {
        this.removed = false;
        (this.fallingblock = location.getWorld().spawnFallingBlock(location, material.createBlockData())).setVelocity(velocity);
        this.fallingblock.setDropItem(false);
        this.ability = ability;
        this.creation = System.currentTimeMillis();
        this.expire = expire;
        TempFallingBlock.INSTANCES.put(this.fallingblock, this);
    }
    
    public static void manage() {
        final Iterator<TempFallingBlock> iterator = TempFallingBlock.INSTANCES.values().iterator();
        while (iterator.hasNext()) {
            final TempFallingBlock tfb = iterator.next();
            if (tfb.canExpire() && System.currentTimeMillis() > tfb.getCreationTime() + 5000L) {
                tfb.despawn();
                iterator.remove();
            }
        }
    }
    
    public static TempFallingBlock get(final FallingBlock fallingblock) {
        return TempFallingBlock.INSTANCES.get(fallingblock);
    }
    
    public static boolean isTempFallingBlock(final FallingBlock fallingblock) {
        return TempFallingBlock.INSTANCES.containsKey(fallingblock);
    }
    
    public static void removeFallingBlock(final FallingBlock fallingblock) {
        final TempFallingBlock tempFallingBlock = TempFallingBlock.INSTANCES.get(fallingblock);
        if (tempFallingBlock != null) {
            tempFallingBlock.remove();
        }
    }
    
    public static void removeAllFallingBlocks() {
        final Iterator<TempFallingBlock> iterator = TempFallingBlock.INSTANCES.values().iterator();
        while (iterator.hasNext()) {
            final TempFallingBlock tfb = iterator.next();
            tfb.despawn();
            iterator.remove();
        }
    }
    
    @Deprecated
    public static List<TempFallingBlock> getFromAbility(final Ability ability) {
        final List<TempFallingBlock> tempBlocks = new ArrayList<TempFallingBlock>();
        for (final TempFallingBlock tfb : TempFallingBlock.INSTANCES.values()) {
            if (tfb.getAbility().equals(ability)) {
                tempBlocks.add(tfb);
            }
        }
        return tempBlocks;
    }
    
    public boolean despawn() {
        if (this.removed) {
            return false;
        }
        this.fallingblock.remove();
        if (this.removeCallback != null) {
            this.removeCallback.run();
        }
        return this.removed = true;
    }
    
    public void remove() {
        if (!this.despawn()) {
            return;
        }
        TempFallingBlock.INSTANCES.remove(this.fallingblock);
    }
    
    public FallingBlock getFallingBlock() {
        return this.fallingblock;
    }
    
    public Ability getAbility() {
        return this.ability;
    }
    
    public Material getMaterial() {
        return this.fallingblock.getMaterial();
    }
    
    public Location getLocation() {
        return this.fallingblock.getLocation();
    }
    
    public long getCreationTime() {
        return this.creation;
    }
    
    public boolean canExpire() {
        return this.expire;
    }
    
    public Runnable getRemoveCallback() {
        return this.removeCallback;
    }
    
    public void setRemoveCallback(final Runnable removeCallback) {
        this.removeCallback = removeCallback;
    }
    
    static {
        INSTANCES = new HashMap<FallingBlock, TempFallingBlock>();
    }
}
