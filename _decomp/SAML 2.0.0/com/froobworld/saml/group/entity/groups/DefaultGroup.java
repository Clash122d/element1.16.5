// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity.groups;

import com.google.gson.JsonObject;
import com.froobworld.saml.group.entity.EntityGroupParser;
import com.froobworld.saml.group.entity.EntityGroupPropertyKey;
import java.util.Map;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.group.ProtoGroup;
import com.froobworld.saml.group.GroupStatusUpdater;
import com.froobworld.saml.group.Group;
import com.froobworld.saml.group.entity.SnapshotEntity;
import com.froobworld.saml.Saml;
import com.froobworld.saml.group.GroupMetadata;
import com.froobworld.saml.group.entity.EntityGroup;

public class DefaultGroup implements EntityGroup
{
    private static final GroupMetadata METADATA;
    private double minimumSize;
    private double scaledMinimumSize;
    private double minimumScaledMinimumSize;
    private double separationDistance;
    private boolean scaleToTps;
    private double scaledSeparationDistanceSquared;
    private double maximumScaledSeparationDistance;
    private double minimumScaleTpsRatio;
    private boolean sameType;
    
    public DefaultGroup(final Saml saml) {
        this.minimumSize = saml.getSamlConfig().getDouble("group-minimum-size");
        this.scaledMinimumSize = this.minimumSize;
        this.minimumScaledMinimumSize = saml.getSamlConfig().getDouble("group-minimum-scaled-size");
        this.separationDistance = saml.getSamlConfig().getDouble("group-maximum-radius");
        this.scaleToTps = saml.getSamlConfig().getBoolean("group-use-smart-scaling");
        this.scaledSeparationDistanceSquared = Math.pow(this.separationDistance, 2.0);
        this.maximumScaledSeparationDistance = saml.getSamlConfig().getDouble("group-maximum-scaled-radius");
        this.minimumScaleTpsRatio = saml.getSamlConfig().getDouble("group-minimum-scale-tps-ratio");
        this.sameType = saml.getSamlConfig().getBoolean("group-require-same-type");
    }
    
    @Override
    public String getName() {
        return "default_group";
    }
    
    @Override
    public GroupMetadata getGroupMetadata() {
        return DefaultGroup.METADATA;
    }
    
    @Override
    public Group.MembershipEligibility getMembershipEligibility(final SnapshotEntity candidate) {
        return Group.MembershipEligibility.CENTRE_OR_MEMBER;
    }
    
    @Override
    public GroupStatusUpdater<SnapshotEntity> groupStatusUpdater() {
        return new GroupStatusUpdater<SnapshotEntity>() {
            private int count;
            private boolean group;
            
            @Override
            public Group.ProtoMemberStatus getProtoMemberStatus(final SnapshotEntity candidate, final ProtoGroup<? extends SnapshotEntity> protoGroup) {
                return ((!DefaultGroup.this.sameType || candidate.getType() == ((SnapshotEntity)protoGroup.getCentre()).getType()) && candidate.getLocation().distanceSquared(((SnapshotEntity)protoGroup.getCentre()).getLocation()) <= DefaultGroup.this.scaledSeparationDistanceSquared) ? Group.ProtoMemberStatus.MEMBER : Group.ProtoMemberStatus.NON_MEMBER;
            }
            
            @Override
            public void updateStatus(final SnapshotEntity member) {
                ++this.count;
                if (this.count >= DefaultGroup.this.scaledMinimumSize) {
                    this.group = true;
                }
            }
            
            @Override
            public boolean isGroup() {
                return this.group;
            }
        };
    }
    
    @Override
    public Map<EntityGroupPropertyKey, Object> getSnapshotProperties(final LivingEntity entity) {
        return null;
    }
    
    @Override
    public void scaleToTps(final double tps, final double expectedTps) {
        if (this.scaleToTps) {
            if (tps <= expectedTps * this.minimumScaleTpsRatio || this.minimumScaleTpsRatio == 1.0) {
                if (this.maximumScaledSeparationDistance == Double.POSITIVE_INFINITY) {
                    this.scaledSeparationDistanceSquared = Double.POSITIVE_INFINITY;
                }
                else {
                    this.scaledSeparationDistanceSquared = Math.pow(this.maximumScaledSeparationDistance, 2.0);
                }
                return;
            }
            if (this.maximumScaledSeparationDistance == Double.POSITIVE_INFINITY) {
                this.scaledSeparationDistanceSquared = Math.pow(this.separationDistance - 1.0 + 1.0 / ((tps - expectedTps * this.minimumScaleTpsRatio) / (expectedTps - expectedTps * this.minimumScaleTpsRatio)), 2.0);
            }
            else {
                this.scaledSeparationDistanceSquared = Math.pow(this.separationDistance + (expectedTps - tps) / (expectedTps - this.minimumScaleTpsRatio * expectedTps) * (this.maximumScaledSeparationDistance - this.separationDistance), 2.0);
            }
        }
        if (this.scaleToTps) {
            if (tps <= expectedTps * this.minimumScaleTpsRatio) {
                this.scaledMinimumSize = this.minimumScaledMinimumSize;
                return;
            }
            this.scaledMinimumSize = this.minimumSize + (expectedTps - tps) / (expectedTps - this.minimumScaleTpsRatio * expectedTps) * (this.minimumScaledMinimumSize - this.minimumSize);
        }
    }
    
    public static EntityGroupParser<DefaultGroup> parser(final Saml saml) {
        return new EntityGroupParser<DefaultGroup>() {
            @Override
            public DefaultGroup fromJson(final JsonObject jsonObject) {
                return new DefaultGroup(saml);
            }
        };
    }
    
    static {
        METADATA = new GroupMetadata.Builder().setVolatile(false).setRestrictsEligibility(true).setRestrictsMemberStatus(true).setRestrictsGroupStatus(true).build();
    }
}
