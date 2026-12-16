// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity.groups.helpers;

import com.froobworld.saml.utils.metric.SupremumMetric;
import com.froobworld.saml.utils.metric.EuclideanMetric;
import com.google.gson.JsonObject;
import com.froobworld.saml.group.entity.EntityGroupParser;
import com.froobworld.saml.group.entity.EntityGroupPropertyKey;
import java.util.Map;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.group.ProtoGroup;
import com.froobworld.saml.group.GroupStatusUpdater;
import com.froobworld.saml.group.Group;
import com.froobworld.saml.group.entity.SnapshotEntity;
import com.froobworld.saml.utils.metric.Metric;
import com.froobworld.saml.group.GroupMetadata;
import com.froobworld.saml.group.entity.EntityGroup;

public class DistanceGroup implements EntityGroup
{
    private static final GroupMetadata METADATA;
    private double separationDistance;
    private Metric metric;
    private boolean scaleToTps;
    private double scaledSeparationDistanceSquared;
    private double maximumScaledSeparationDistance;
    private double minimumScaleTpsRatio;
    
    private DistanceGroup(final double separationDistance, final Metric metric, final boolean scaleToTps, final double maximumScaledSeparationDistance, final double minimumScaleTpsRatio) {
        this.separationDistance = separationDistance;
        this.scaledSeparationDistanceSquared = Math.pow(separationDistance, 2.0);
        this.metric = metric;
        this.scaleToTps = scaleToTps;
        this.maximumScaledSeparationDistance = maximumScaledSeparationDistance;
        this.minimumScaleTpsRatio = minimumScaleTpsRatio;
    }
    
    @Override
    public String getName() {
        return "default_distance";
    }
    
    @Override
    public GroupMetadata getGroupMetadata() {
        return DistanceGroup.METADATA;
    }
    
    @Override
    public Group.MembershipEligibility getMembershipEligibility(final SnapshotEntity candidate) {
        return Group.MembershipEligibility.CENTRE_OR_MEMBER;
    }
    
    @Override
    public GroupStatusUpdater<SnapshotEntity> groupStatusUpdater() {
        return new GroupStatusUpdater<SnapshotEntity>() {
            @Override
            public Group.ProtoMemberStatus getProtoMemberStatus(final SnapshotEntity candidate, final ProtoGroup<? extends SnapshotEntity> protoGroup) {
                return (DistanceGroup.this.metric.distanceSquared(candidate.getLocation(), ((SnapshotEntity)protoGroup.getCentre()).getLocation()) <= DistanceGroup.this.scaledSeparationDistanceSquared) ? Group.ProtoMemberStatus.MEMBER : Group.ProtoMemberStatus.NON_MEMBER;
            }
            
            @Override
            public void updateStatus(final SnapshotEntity member) {
            }
            
            @Override
            public boolean isGroup() {
                return true;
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
    }
    
    public static EntityGroupParser<DistanceGroup> parser() {
        return new EntityGroupParser<DistanceGroup>() {
            @Override
            public DistanceGroup fromJson(final JsonObject jsonObject) {
                final Builder builder = new Builder(jsonObject.get("separationDistance").getAsDouble());
                if (jsonObject.has("metric")) {
                    builder.setMetric(jsonObject.get("metric").getAsString());
                }
                if (jsonObject.has("weightX")) {
                    builder.setWeightX(jsonObject.get("weightX").getAsDouble());
                }
                if (jsonObject.has("weightY")) {
                    builder.setWeightY(jsonObject.get("weightY").getAsDouble());
                }
                if (jsonObject.has("weightZ")) {
                    builder.setWeightZ(jsonObject.get("weightZ").getAsDouble());
                }
                if (jsonObject.has("scaleToTps")) {
                    builder.setScaleToTps(jsonObject.get("scaleToTps").getAsBoolean());
                }
                if (jsonObject.has("maximumScaledSeparationDistance")) {
                    builder.setMaximumScaledSeparationDistance(jsonObject.get("maximumScaledSeparationDistance").getAsDouble());
                }
                if (jsonObject.has("minimumScaleTpsRatio")) {
                    builder.setMinimumScaleTpsRatio(jsonObject.get("minimumScaleTpsRatio").getAsDouble());
                }
                return builder.build();
            }
        };
    }
    
    static {
        METADATA = new GroupMetadata.Builder().setVolatile(false).setRestrictsEligibility(false).setRestrictsMemberStatus(true).setRestrictsGroupStatus(false).build();
    }
    
    public static class Builder
    {
        private double seperationDistance;
        private Metric metric;
        private double weightX;
        private double weightY;
        private double weightZ;
        private boolean scaleToTps;
        private double maximumScaledSeparationDistance;
        private double minimumScaleTpsRatio;
        
        public Builder(final double separationDistance) {
            this.seperationDistance = separationDistance;
            this.weightX = 1.0;
            this.weightY = 1.0;
            this.weightZ = 1.0;
            this.metric = new EuclideanMetric(this.weightX, this.weightY, this.weightZ);
            this.scaleToTps = false;
            this.maximumScaledSeparationDistance = Double.POSITIVE_INFINITY;
            this.minimumScaleTpsRatio = 0.0;
        }
        
        public Builder setSeparationDistance(final double separationDistance) {
            this.seperationDistance = separationDistance;
            return this;
        }
        
        public Builder setMetric(final String metric) {
            if (metric.equalsIgnoreCase("euclidean")) {
                this.metric = new EuclideanMetric(this.weightX, this.weightY, this.weightZ);
                return this;
            }
            if (metric.equalsIgnoreCase("supremum")) {
                this.metric = new SupremumMetric(this.weightX, this.weightY, this.weightZ);
                return this;
            }
            throw new IllegalArgumentException("Unknown metric '" + metric + "'");
        }
        
        public Builder setMetric(final Metric metric) {
            (this.metric = metric).weight(this.weightX, this.weightY, this.weightZ);
            return this;
        }
        
        public Builder setWeightX(final double weightX) {
            this.weightX = weightX;
            this.metric.weight(weightX, this.weightY, this.weightZ);
            return this;
        }
        
        public Builder setWeightY(final double weightY) {
            this.weightY = weightY;
            this.metric.weight(this.weightX, weightY, this.weightZ);
            return this;
        }
        
        public Builder setWeightZ(final double weightZ) {
            this.weightZ = weightZ;
            this.metric.weight(this.weightX, this.weightY, weightZ);
            return this;
        }
        
        public Builder setScaleToTps(final boolean scaleToTps) {
            this.scaleToTps = scaleToTps;
            return this;
        }
        
        public Builder setMaximumScaledSeparationDistance(final double maximumScaledSeparationDistance) {
            this.maximumScaledSeparationDistance = maximumScaledSeparationDistance;
            return this;
        }
        
        public Builder setMinimumScaleTpsRatio(final double minimumScaleTpsRatio) {
            this.minimumScaleTpsRatio = minimumScaleTpsRatio;
            return this;
        }
        
        public DistanceGroup build() {
            return new DistanceGroup(this.seperationDistance, this.metric, this.scaleToTps, this.maximumScaledSeparationDistance, this.minimumScaleTpsRatio, null);
        }
    }
}
