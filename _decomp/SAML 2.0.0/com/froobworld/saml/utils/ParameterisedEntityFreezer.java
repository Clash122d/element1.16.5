// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import com.froobworld.saml.group.entity.SnapshotEntity;
import com.froobworld.saml.events.SamlMobUnfreezeEvent;
import com.froobworld.saml.data.UnfreezeReason;
import com.froobworld.saml.data.UnfreezeParameters;
import java.util.Optional;
import org.bukkit.event.Event;
import com.froobworld.saml.events.SamlMobFreezeEvent;
import com.froobworld.saml.data.NerfedEntityData;
import com.froobworld.saml.data.FrozenEntityData;
import com.froobworld.saml.group.GroupedObject;
import com.froobworld.saml.group.Group;
import com.froobworld.saml.group.ObjectGrouper;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.Set;
import java.util.Map;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.World;
import java.util.HashMap;
import java.util.Collection;
import com.froobworld.saml.group.entity.EntityGroup;
import java.util.HashSet;
import com.froobworld.saml.data.FreezeReason;
import com.froobworld.saml.data.FreezeParameters;
import com.froobworld.saml.Saml;

public class ParameterisedEntityFreezer
{
    public static void freezeToParameters(final Saml saml, final FreezeParameters parameters, final FreezeReason freezeReason) {
        final long startTime = System.currentTimeMillis();
        final Set<EntityGroup> groups = new HashSet<EntityGroup>();
        groups.addAll(parameters.getIncludeFreezeGroups());
        groups.addAll(parameters.getExcludeFreezeGroups());
        groups.addAll(parameters.getIncludeNerfGroups());
        groups.addAll(parameters.getExcludeNerfGroups());
        groups.forEach(g -> g.scaleToTps(parameters.getCurrentTps(), parameters.getExpectedTps()));
        final Map<World, List<IdentifiedSnapshotEntity>> worldFreezeCandidates = new HashMap<World, List<IdentifiedSnapshotEntity>>();
        for (final World world : parameters.getWorlds()) {
            final List<IdentifiedSnapshotEntity> candidates = new ArrayList<IdentifiedSnapshotEntity>();
            for (final LivingEntity entity : world.getLivingEntities()) {
                if (!parameters.getIgnorePredicate().test(entity)) {
                    candidates.add(new IdentifiedSnapshotEntity(entity, groups));
                }
            }
            worldFreezeCandidates.put(world, candidates);
        }
        final Runnable groupingTask = () -> groupThenFreeze(saml, worldFreezeCandidates, groups, parameters, startTime, freezeReason);
        if (parameters.doAsync()) {
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)saml, groupingTask);
        }
        else {
            Bukkit.getScheduler().runTask((Plugin)saml, groupingTask);
        }
    }
    
    private static void groupThenFreeze(final Saml saml, final Map<World, List<IdentifiedSnapshotEntity>> worldFreezeCandidates, final Set<EntityGroup> groups, final FreezeParameters parameters, final long startTime, final FreezeReason freezeReason) {
        final List<AfflictedEntity> afflictedEntities = new ArrayList<AfflictedEntity>();
        for (final World world : worldFreezeCandidates.keySet()) {
            final long timeRemaining = (parameters.getMaximumOperationTime() == 0L) ? 0L : (parameters.getMaximumOperationTime() - System.currentTimeMillis() + startTime);
            if (parameters.getMaximumOperationTime() != 0L && timeRemaining <= 0L) {
                break;
            }
            for (final GroupedObject<IdentifiedSnapshotEntity> groupedSnapshotEntity : ObjectGrouper.groupObjects((Collection<Object>)worldFreezeCandidates.get(world), (Set<? extends Group<? super Object>>)groups, timeRemaining)) {
                final AfflictedEntity afflictedEntity = new AfflictedEntity(groupedSnapshotEntity.getObject().entity);
                if (SetUtils.disjoint(groupedSnapshotEntity.getGroups(), parameters.getExcludeFreezeGroups()) && !SetUtils.disjoint(groupedSnapshotEntity.getGroups(), parameters.getIncludeFreezeGroups())) {
                    final FrozenEntityData.Builder frozenEntityDataBuilder = new FrozenEntityData.Builder().setFreezeReason(freezeReason).setMinimumFreezeTime(parameters.getMinimumFreezeTime());
                    groupedSnapshotEntity.getGroups().forEach(g -> frozenEntityDataBuilder.addGroup(g.getName()));
                    afflictedEntity.freeze = true;
                    afflictedEntity.frozenEntityData = frozenEntityDataBuilder.build();
                }
                if (SetUtils.disjoint(groupedSnapshotEntity.getGroups(), parameters.getExcludeNerfGroups()) && !SetUtils.disjoint(groupedSnapshotEntity.getGroups(), parameters.getIncludeNerfGroups())) {
                    final NerfedEntityData.Builder nerfedEntityDataBuilder = new NerfedEntityData.Builder().setFreezeReason(freezeReason).setMinimumNerfTime(parameters.getMinimumFreezeTime());
                    groupedSnapshotEntity.getGroups().forEach(g -> nerfedEntityDataBuilder.addGroup(g.getName()));
                    afflictedEntity.nerf = true;
                    afflictedEntity.nerfedEntityData = nerfedEntityDataBuilder.build();
                }
                if (parameters.doCleanup() || afflictedEntity.freeze || afflictedEntity.nerf) {
                    afflictedEntities.add(afflictedEntity);
                }
            }
        }
        synchronized (saml) {
            if (saml.isEnabled()) {
                Bukkit.getScheduler().runTask((Plugin)saml, () -> freeze(saml, afflictedEntities, parameters, startTime, freezeReason));
            }
            else {
                Saml.logger().warning("Plugin was disabled while a freeze was in progress.");
            }
        }
    }
    
    private static void freeze(final Saml saml, final List<AfflictedEntity> afflictedEntities, final FreezeParameters parameters, final long startTime, final FreezeReason freezeReason) {
        final List<LivingEntity> mobsAffected = new ArrayList<LivingEntity>();
        final List<LivingEntity> mobsFrozen = new ArrayList<LivingEntity>();
        final List<LivingEntity> mobsNerfed = new ArrayList<LivingEntity>();
        for (final AfflictedEntity afflictedEntity : afflictedEntities) {
            if (afflictedEntity.entity.isValid()) {
                boolean afflicted = false;
                if (afflictedEntity.freeze && !EntityFreezer.isFrozen(afflictedEntity.entity)) {
                    EntityFreezer.freezeEntity(saml, afflictedEntity.entity, afflictedEntity.frozenEntityData);
                    mobsFrozen.add(afflictedEntity.entity);
                    if (saml.getFrozenChunkCache() != null) {
                        saml.getFrozenChunkCache().addChunk(afflictedEntity.entity.getLocation());
                    }
                    afflicted = true;
                }
                else if (parameters.doCleanup() && !afflictedEntity.freeze) {
                    final Optional<FrozenEntityData> frozenEntityData = FrozenEntityData.getFrozenEntityData(saml, afflictedEntity.entity);
                    if (frozenEntityData.isPresent() && frozenEntityData.get().getFreezeReason() == freezeReason) {
                        EntityFreezer.unfreezeEntity(saml, afflictedEntity.entity);
                    }
                }
                if (afflictedEntity.nerf && !EntityNerfer.isNerfed(afflictedEntity.entity)) {
                    EntityNerfer.nerf(saml, afflictedEntity.entity, afflictedEntity.nerfedEntityData);
                    mobsNerfed.add(afflictedEntity.entity);
                    afflicted = true;
                }
                else if (parameters.doCleanup() && !afflictedEntity.nerf) {
                    final Optional<NerfedEntityData> nerfedEntityData = NerfedEntityData.getNerfedEntityData(saml, afflictedEntity.entity);
                    if (nerfedEntityData.isPresent() && nerfedEntityData.get().getFreezeReason() == freezeReason) {
                        EntityNerfer.unnerf(saml, afflictedEntity.entity);
                    }
                }
                if (!afflicted) {
                    continue;
                }
                mobsAffected.add(afflictedEntity.entity);
            }
        }
        if (saml.getFrozenChunkCache() != null && saml.getFrozenChunkCache().hasUnsavedChanges()) {
            saml.getFrozenChunkCache().saveToFile();
        }
        final long elapsedTime = System.currentTimeMillis() - startTime;
        Bukkit.getPluginManager().callEvent((Event)new SamlMobFreezeEvent(mobsAffected, mobsFrozen, mobsNerfed, elapsedTime, parameters, freezeReason));
    }
    
    public static void unfreezeToParameters(final Saml saml, final UnfreezeParameters unfreezeParameters, final UnfreezeReason reason) {
        int numberUnfrozen = 0;
        final List<LivingEntity> unfrozenList = new ArrayList<LivingEntity>();
        for (final World world : unfreezeParameters.getWorlds()) {
            for (final LivingEntity entity : world.getLivingEntities()) {
                if (unfreezeParameters.getUnfreezeLimit() != -1L && numberUnfrozen >= unfreezeParameters.getUnfreezeLimit()) {
                    break;
                }
                int weight = 1;
                for (final String string : EntityUtils.getTypeIdentifiers(entity)) {
                    final int typeWeight = unfreezeParameters.getUnfreezeWeights().getOrDefault(string, 1);
                    if (typeWeight > weight) {
                        weight = typeWeight;
                    }
                }
                if (numberUnfrozen + weight > unfreezeParameters.getUnfreezeLimit()) {
                    continue;
                }
                if (EntityFreezer.isFrozen(entity) && !unfreezeParameters.getIgnorePredicate().test(entity)) {
                    final Optional<FrozenEntityData> frozenEntityData = FrozenEntityData.getFrozenEntityData(saml, entity);
                    boolean unfreeze = false;
                    if (frozenEntityData.isPresent()) {
                        if ((unfreezeParameters.includeAllGroups() || !SetUtils.disjoint(frozenEntityData.get().getGroups(), unfreezeParameters.getIncludeGroups())) && SetUtils.disjoint(frozenEntityData.get().getGroups(), unfreezeParameters.getExcludeGroups()) && (unfreezeParameters.ignoreRemainingTime() || frozenEntityData.get().getMinimumFreezeTime() <= System.currentTimeMillis() - frozenEntityData.get().getTimeAtFreeze()) && unfreezeParameters.getIncludeFreezeReasons().contains(frozenEntityData.get().getFreezeReason()) && !unfreezeParameters.getExcludeFreezeReasons().contains(frozenEntityData.get().getFreezeReason())) {
                            unfreeze = true;
                        }
                    }
                    else {
                        unfreeze = true;
                    }
                    if (unfreeze) {
                        EntityFreezer.unfreezeEntity(saml, entity);
                        unfrozenList.add(entity);
                        numberUnfrozen += weight;
                    }
                }
                if (unfreezeParameters.getUnfreezeLimit() != -1L && numberUnfrozen >= unfreezeParameters.getUnfreezeLimit()) {
                    break;
                }
                if (numberUnfrozen + weight > unfreezeParameters.getUnfreezeLimit()) {
                    continue;
                }
                if (!EntityNerfer.isNerfed(entity) || unfreezeParameters.getIgnorePredicate().test(entity)) {
                    continue;
                }
                final Optional<NerfedEntityData> nerfedEntityData = NerfedEntityData.getNerfedEntityData(saml, entity);
                boolean unnerf = false;
                if (nerfedEntityData.isPresent()) {
                    if ((unfreezeParameters.includeAllGroups() || !SetUtils.disjoint(nerfedEntityData.get().getGroups(), unfreezeParameters.getIncludeGroups())) && SetUtils.disjoint(nerfedEntityData.get().getGroups(), unfreezeParameters.getExcludeGroups()) && (unfreezeParameters.ignoreRemainingTime() || nerfedEntityData.get().getMinimumNerfTime() <= System.currentTimeMillis() - nerfedEntityData.get().getTimeAtNerf()) && unfreezeParameters.getIncludeFreezeReasons().contains(nerfedEntityData.get().getFreezeReason()) && !unfreezeParameters.getExcludeFreezeReasons().contains(nerfedEntityData.get().getFreezeReason())) {
                        unnerf = true;
                    }
                }
                else {
                    unnerf = true;
                }
                if (!unnerf) {
                    continue;
                }
                EntityNerfer.unnerf(saml, entity);
                unfrozenList.add(entity);
                numberUnfrozen += weight;
            }
        }
        if (!unfrozenList.isEmpty()) {
            final SamlMobUnfreezeEvent samlMobUnfreezeEvent = new SamlMobUnfreezeEvent(unfrozenList, reason);
            Bukkit.getPluginManager().callEvent((Event)samlMobUnfreezeEvent);
        }
    }
    
    private static class IdentifiedSnapshotEntity extends SnapshotEntity
    {
        private LivingEntity entity;
        
        public IdentifiedSnapshotEntity(final LivingEntity entity, final Collection<EntityGroup> groups) {
            super(entity, groups);
            this.entity = entity;
        }
    }
    
    private static class AfflictedEntity
    {
        private LivingEntity entity;
        private boolean freeze;
        private boolean nerf;
        private FrozenEntityData frozenEntityData;
        private NerfedEntityData nerfedEntityData;
        
        private AfflictedEntity(final LivingEntity entity) {
            this.entity = entity;
        }
    }
}
