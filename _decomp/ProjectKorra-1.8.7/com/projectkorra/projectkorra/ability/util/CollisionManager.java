// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability.util;

import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Set;
import java.util.Collection;
import java.util.Map;
import java.util.Iterator;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.event.AbilityCollisionEvent;
import org.bukkit.Location;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.List;

public class CollisionManager
{
    private boolean removeMultipleInstances;
    private long detectionDelay;
    private double certainNoCollisionDistance;
    private List<Collision> collisions;
    private BukkitRunnable detectionRunnable;
    
    public CollisionManager() {
        this.removeMultipleInstances = true;
        this.detectionDelay = 1L;
        this.certainNoCollisionDistance = 100.0;
        this.collisions = (List<Collision>)FastList.objects.create();
    }
    
    private void detectCollisions() {
        int activeInstanceCount = 0;
        for (final CoreAbility ability : CoreAbility.getAbilitiesByInstances()) {
            if (!(ability instanceof PassiveAbility) && ++activeInstanceCount > 1) {
                break;
            }
        }
        if (activeInstanceCount <= 1) {
            return;
        }
        final Map<CoreAbility, List<Location>> locationsCache = (Map<CoreAbility, List<Location>>)FastMap.newMap();
        for (final Collision collision : this.collisions) {
            final Collection<? extends CoreAbility> instancesFirst = CoreAbility.getAbilities(collision.getAbilityFirst().getClass());
            if (instancesFirst.isEmpty()) {
                continue;
            }
            final Collection<? extends CoreAbility> instancesSecond = CoreAbility.getAbilities(collision.getAbilitySecond().getClass());
            if (instancesSecond.isEmpty()) {
                continue;
            }
            final Set<CoreAbility> alreadyCollided = (Set<CoreAbility>)FastSet.objects.create();
            final double certainNoCollisionDistSquared = Math.pow(this.certainNoCollisionDistance, 2.0);
            for (final CoreAbility abilityFirst : instancesFirst) {
                if (abilityFirst.getPlayer() != null && !alreadyCollided.contains(abilityFirst)) {
                    if (!abilityFirst.isCollidable()) {
                        continue;
                    }
                    if (!locationsCache.containsKey(abilityFirst)) {
                        locationsCache.put(abilityFirst, abilityFirst.getLocations());
                    }
                    final List<Location> locationsFirst = locationsCache.get(abilityFirst);
                    if (locationsFirst == null) {
                        continue;
                    }
                    if (locationsFirst.isEmpty()) {
                        continue;
                    }
                    for (final CoreAbility abilitySecond : instancesSecond) {
                        if (abilitySecond.getPlayer() != null && !alreadyCollided.contains(abilitySecond)) {
                            if (!abilitySecond.isCollidable()) {
                                continue;
                            }
                            if (abilityFirst.getPlayer() == abilitySecond.getPlayer()) {
                                continue;
                            }
                            if (!locationsCache.containsKey(abilitySecond)) {
                                locationsCache.put(abilitySecond, abilitySecond.getLocations());
                            }
                            final List<Location> locationsSecond = locationsCache.get(abilitySecond);
                            if (locationsSecond == null) {
                                continue;
                            }
                            if (locationsSecond.isEmpty()) {
                                continue;
                            }
                            boolean collided = false;
                            boolean certainNoCollision = false;
                            Location locationFirst = null;
                            Location locationSecond = null;
                            final double requiredDist = abilityFirst.getCollisionRadius() + abilitySecond.getCollisionRadius();
                            final double requiredDistSquared = Math.pow(requiredDist, 2.0);
                            final Iterator<Location> iterator5 = locationsFirst.iterator();
                            while (iterator5.hasNext()) {
                                final Location location = locationFirst = iterator5.next();
                                if (locationFirst == null) {
                                    continue;
                                }
                                final Iterator<Location> iterator6 = locationsSecond.iterator();
                                while (iterator6.hasNext()) {
                                    final Location value = locationSecond = iterator6.next();
                                    if (locationSecond == null) {
                                        continue;
                                    }
                                    if (locationFirst.getWorld() != locationSecond.getWorld()) {
                                        continue;
                                    }
                                    final double distSquared = locationFirst.distanceSquared(locationSecond);
                                    if (distSquared <= requiredDistSquared) {
                                        collided = true;
                                        break;
                                    }
                                    if (distSquared >= certainNoCollisionDistSquared) {
                                        certainNoCollision = true;
                                        break;
                                    }
                                }
                                if (collided) {
                                    break;
                                }
                                if (certainNoCollision) {
                                    break;
                                }
                            }
                            if (!collided) {
                                continue;
                            }
                            final Collision forwardCollision = new Collision(abilityFirst, abilitySecond, collision.isRemovingFirst(), collision.isRemovingSecond(), locationFirst, locationSecond);
                            final Collision reverseCollision = new Collision(abilitySecond, abilityFirst, collision.isRemovingSecond(), collision.isRemovingFirst(), locationSecond, locationFirst);
                            final AbilityCollisionEvent event = new AbilityCollisionEvent(forwardCollision);
                            Bukkit.getServer().getPluginManager().callEvent((Event)event);
                            if (event.isCancelled()) {
                                continue;
                            }
                            abilityFirst.handleCollision(forwardCollision);
                            abilitySecond.handleCollision(reverseCollision);
                            if (!this.removeMultipleInstances) {
                                alreadyCollided.add(abilityFirst);
                                alreadyCollided.add(abilitySecond);
                                break;
                            }
                            continue;
                        }
                    }
                }
            }
        }
    }
    
    public void addCollision(final Collision collision) {
        if (collision == null || collision.getAbilityFirst() == null || collision.getAbilitySecond() == null) {
            return;
        }
        final Iterator<Collision> iterator = this.collisions.iterator();
        while (iterator.hasNext()) {
            final Collision x = iterator.next();
            if (x.getAbilityFirst().equals(collision.getAbilityFirst()) && x.getAbilitySecond().equals(collision.getAbilitySecond())) {
                iterator.remove();
            }
        }
        this.collisions.add(collision);
    }
    
    public void startCollisionDetection() {
        this.stopCollisionDetection();
        (this.detectionRunnable = new BukkitRunnable() {
            public void run() {
                CollisionManager.this.detectCollisions();
            }
        }).runTaskTimer((Plugin)ProjectKorra.plugin, 0L, this.detectionDelay);
    }
    
    public void stopCollisionDetection() {
        if (this.detectionRunnable != null) {
            this.detectionRunnable.cancel();
            this.detectionRunnable = null;
        }
    }
    
    public boolean isRemoveMultipleInstances() {
        return this.removeMultipleInstances;
    }
    
    public void setRemoveMultipleInstances(final boolean removeMultipleInstances) {
        this.removeMultipleInstances = removeMultipleInstances;
    }
    
    public long getDetectionDelay() {
        return this.detectionDelay;
    }
    
    public void setDetectionDelay(final long detectionDelay) {
        this.detectionDelay = detectionDelay;
    }
    
    public double getCertainNoCollisionDistance() {
        return this.certainNoCollisionDistance;
    }
    
    public void setCertainNoCollisionDistance(final double certainNoCollisionDistance) {
        this.certainNoCollisionDistance = certainNoCollisionDistance;
    }
    
    public List<Collision> getCollisions() {
        return this.collisions;
    }
    
    public void setCollisions(final ArrayList<Collision> collisions) {
        this.collisions = collisions;
    }
    
    public BukkitRunnable getDetectionRunnable() {
        return this.detectionRunnable;
    }
    
    public void setDetectionRunnable(final BukkitRunnable detectionRunnable) {
        this.detectionRunnable = detectionRunnable;
    }
}
