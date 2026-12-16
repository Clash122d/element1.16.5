// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.inventory.ItemStack;
import java.util.PriorityQueue;
import org.bukkit.entity.LivingEntity;
import java.util.Map;

public class TempArmor
{
    private static final Map<LivingEntity, PriorityQueue<TempArmor>> INSTANCES;
    private static final Map<LivingEntity, ItemStack[]> ORIGINAL;
    private static final long defaultDuration = 30000L;
    private final LivingEntity entity;
    private final long startTime;
    private final long duration;
    private final ItemStack[] oldArmor;
    private final CoreAbility ability;
    private ItemStack[] newArmor;
    private boolean removeAbilOnForceRevert;
    
    public TempArmor(final LivingEntity entity, final ItemStack[] armorItems) {
        this(entity, 30000L, null, armorItems);
    }
    
    public TempArmor(final LivingEntity entity, final CoreAbility ability, final ItemStack[] armorItems) {
        this(entity, 30000L, ability, armorItems);
    }
    
    public TempArmor(final LivingEntity entity, long duration, final CoreAbility ability, final ItemStack[] armorItems) {
        this.removeAbilOnForceRevert = false;
        if (duration <= 0L) {
            duration = 30000L;
        }
        this.entity = entity;
        this.startTime = System.currentTimeMillis();
        this.duration = duration;
        this.ability = ability;
        this.oldArmor = new ItemStack[] { new ItemStack(Material.AIR), new ItemStack(Material.AIR), new ItemStack(Material.AIR), new ItemStack(Material.AIR) };
        for (int i = 0; i < 4; ++i) {
            if (this.entity.getEquipment().getArmorContents()[i] != null) {
                this.oldArmor[i] = this.entity.getEquipment().getArmorContents()[i].clone();
            }
        }
        if (!TempArmor.INSTANCES.containsKey(entity)) {
            TempArmor.ORIGINAL.put(entity, this.oldArmor);
            final PriorityQueue<TempArmor> queue = new PriorityQueue<TempArmor>(10, (a, b) -> {
                final long current = System.currentTimeMillis();
                final long remainingA = a.getStartTime() + a.getDuration() - current;
                final long remainingB = b.getStartTime() + b.getDuration() - current;
                return (int)(remainingA - remainingB);
            });
            TempArmor.INSTANCES.put(entity, queue);
        }
        this.setArmor(armorItems);
        TempArmor.INSTANCES.get(entity).add(this);
    }
    
    public static void cleanup() {
        for (final PriorityQueue<TempArmor> priorityQueue : TempArmor.INSTANCES.values()) {
            while (!priorityQueue.isEmpty()) {
                final TempArmor tempArmor = priorityQueue.peek();
                if (System.currentTimeMillis() < tempArmor.getStartTime() + tempArmor.getDuration()) {
                    break;
                }
                tempArmor.revert();
            }
        }
    }
    
    public static void revertAll() {
        for (final PriorityQueue<TempArmor> priorityQueue : TempArmor.INSTANCES.values()) {
            while (!priorityQueue.isEmpty()) {
                final TempArmor armor = priorityQueue.poll();
                armor.revert();
            }
        }
    }
    
    public static boolean hasTempArmor(final LivingEntity entity) {
        return TempArmor.INSTANCES.containsKey(entity) && !TempArmor.INSTANCES.get(entity).isEmpty();
    }
    
    public static TempArmor getVisibleTempArmor(final LivingEntity entity) {
        if (!hasTempArmor(entity)) {
            return null;
        }
        return TempArmor.INSTANCES.get(entity).peek();
    }
    
    public static List<TempArmor> getTempArmorList(final LivingEntity entity) {
        if (!hasTempArmor(entity)) {
            return Collections.emptyList();
        }
        return new ArrayList<TempArmor>(TempArmor.INSTANCES.get(entity));
    }
    
    public List<ItemStack> filterArmor(final List<ItemStack> drops) {
        final List<ItemStack> newDrops = new ArrayList<ItemStack>();
        for (final ItemStack drop : drops) {
            boolean match = false;
            for (final ItemStack armorPiece : this.newArmor) {
                if (armorPiece.isSimilar(drop)) {
                    match = true;
                    break;
                }
            }
            if (!match) {
                newDrops.add(drop);
            }
        }
        for (final ItemStack armorPiece2 : this.oldArmor) {
            if (armorPiece2 != null && armorPiece2.getType() != Material.AIR) {
                newDrops.add(armorPiece2);
            }
        }
        return newDrops;
    }
    
    public void setArmor(final ItemStack[] armor) {
        this.newArmor = armor;
        final ItemStack[] actualArmor = new ItemStack[4];
        for (int i = 0; i < 4; ++i) {
            if (armor[i] == null) {
                actualArmor[i] = this.oldArmor[i];
            }
            else {
                actualArmor[i] = armor[i];
            }
        }
        this.entity.getEquipment().setArmorContents(actualArmor);
    }
    
    private void updateArmor(final TempArmor next) {
        final ItemStack[] armor = next.newArmor;
        final ItemStack[] actualArmor = new ItemStack[4];
        for (int i = 0; i < 4; ++i) {
            if (armor[i] == null) {
                actualArmor[i] = next.oldArmor[i];
            }
            else {
                actualArmor[i] = armor[i];
            }
        }
        this.entity.getEquipment().setArmorContents(actualArmor);
    }
    
    public void setRemovesAbilityOnForceRevert(final boolean removesAbilityOnForceRevert) {
        this.removeAbilOnForceRevert = removesAbilityOnForceRevert;
    }
    
    public void revert() {
        if (this.removeAbilOnForceRevert && this.ability != null && !this.ability.isRemoved()) {
            this.ability.remove();
        }
        final PriorityQueue<TempArmor> queue = TempArmor.INSTANCES.get(this.entity);
        if (queue == null) {
            return;
        }
        if (queue.contains(this)) {
            final TempArmor head = queue.peek();
            if (head.equals(this)) {
                queue.poll();
                if (!queue.isEmpty()) {
                    this.updateArmor(queue.peek());
                }
            }
            else {
                queue.remove(this);
            }
        }
        if (queue.isEmpty()) {
            final ItemStack[] originalArmor = TempArmor.ORIGINAL.get(this.entity);
            if (this.entity.isDead()) {
                for (final ItemStack itemStack : originalArmor) {
                    if (itemStack != null) {
                        if (itemStack.getType() != Material.AIR) {
                            this.entity.getWorld().dropItem(this.entity.getLocation(), itemStack);
                        }
                    }
                }
            }
            else {
                this.entity.getEquipment().setArmorContents(originalArmor);
            }
            this.remove();
        }
    }
    
    public void remove() {
        TempArmor.INSTANCES.remove(this.entity);
        TempArmor.ORIGINAL.remove(this.entity);
    }
    
    @Generated
    public LivingEntity getEntity() {
        return this.entity;
    }
    
    @Generated
    public long getStartTime() {
        return this.startTime;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public ItemStack[] getOldArmor() {
        return this.oldArmor;
    }
    
    @Generated
    public CoreAbility getAbility() {
        return this.ability;
    }
    
    @Generated
    public ItemStack[] getNewArmor() {
        return this.newArmor;
    }
    
    @Generated
    public boolean isRemoveAbilOnForceRevert() {
        return this.removeAbilOnForceRevert;
    }
    
    static {
        INSTANCES = new ConcurrentHashMap<LivingEntity, PriorityQueue<TempArmor>>();
        ORIGINAL = new HashMap<LivingEntity, ItemStack[]>();
    }
}
