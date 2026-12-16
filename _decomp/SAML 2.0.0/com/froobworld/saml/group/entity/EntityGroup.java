// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity;

import java.util.function.Function;
import com.froobworld.saml.group.GroupStatusUpdater;
import com.froobworld.saml.group.GroupMetadata;
import java.util.HashMap;
import java.util.function.BiFunction;
import java.util.Map;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.group.Group;

public interface EntityGroup extends Group<SnapshotEntity>
{
    Map<EntityGroupPropertyKey, Object> getSnapshotProperties(final LivingEntity p0);
    
    default void scaleToTps(final double tps, final double expectedTps) {
    }
    
    default BiFunction<EntityGroup, EntityGroup, EntityGroup> transformGroupOperation(final BiFunction<EntityGroup, EntityGroup, Group<SnapshotEntity>> operation) {
        return new BiFunction<EntityGroup, EntityGroup, EntityGroup>() {
            @Override
            public EntityGroup apply(final EntityGroup entityGroup1, final EntityGroup entityGroup2) {
                final Group<SnapshotEntity> snapshotEntityGroup = operation.apply(entityGroup1, entityGroup2);
                return new EntityGroup() {
                    @Override
                    public Map<EntityGroupPropertyKey, Object> getSnapshotProperties(final LivingEntity entity) {
                        final Map<EntityGroupPropertyKey, Object> allProperties = new HashMap<EntityGroupPropertyKey, Object>();
                        final Map<EntityGroupPropertyKey, Object> snapshotProperties1 = entityGroup1.getSnapshotProperties(entity);
                        final Map<EntityGroupPropertyKey, Object> snapshotProperties2 = entityGroup2.getSnapshotProperties(entity);
                        if (snapshotProperties1 != null) {
                            allProperties.putAll(snapshotProperties1);
                        }
                        if (snapshotProperties2 != null) {
                            allProperties.putAll(snapshotProperties2);
                        }
                        return allProperties;
                    }
                    
                    @Override
                    public String getName() {
                        return snapshotEntityGroup.getName();
                    }
                    
                    @Override
                    public GroupMetadata getGroupMetadata() {
                        return snapshotEntityGroup.getGroupMetadata();
                    }
                    
                    @Override
                    public MembershipEligibility getMembershipEligibility(final SnapshotEntity candidate) {
                        return snapshotEntityGroup.getMembershipEligibility(candidate);
                    }
                    
                    @Override
                    public GroupStatusUpdater<SnapshotEntity> groupStatusUpdater() {
                        return snapshotEntityGroup.groupStatusUpdater();
                    }
                    
                    @Override
                    public void scaleToTps(final double tps, final double expectedTps) {
                        entityGroup1.scaleToTps(tps, expectedTps);
                        entityGroup2.scaleToTps(tps, expectedTps);
                    }
                };
            }
        };
    }
    
    default Function<EntityGroup, EntityGroup> transformGroupModifier(final Function<EntityGroup, Group<SnapshotEntity>> modifier) {
        return new Function<EntityGroup, EntityGroup>() {
            @Override
            public EntityGroup apply(final EntityGroup entityGroup) {
                final Group<SnapshotEntity> snapshotEntityGroup = modifier.apply(entityGroup);
                return new EntityGroup() {
                    @Override
                    public Map<EntityGroupPropertyKey, Object> getSnapshotProperties(final LivingEntity entity) {
                        return entityGroup.getSnapshotProperties(entity);
                    }
                    
                    @Override
                    public String getName() {
                        return snapshotEntityGroup.getName();
                    }
                    
                    @Override
                    public GroupMetadata getGroupMetadata() {
                        return snapshotEntityGroup.getGroupMetadata();
                    }
                    
                    @Override
                    public MembershipEligibility getMembershipEligibility(final SnapshotEntity candidate) {
                        return snapshotEntityGroup.getMembershipEligibility(candidate);
                    }
                    
                    @Override
                    public void scaleToTps(final double tps, final double expectedTps) {
                        entityGroup.scaleToTps(tps, expectedTps);
                    }
                    
                    @Override
                    public GroupStatusUpdater<SnapshotEntity> groupStatusUpdater() {
                        return snapshotEntityGroup.groupStatusUpdater();
                    }
                };
            }
        };
    }
}
