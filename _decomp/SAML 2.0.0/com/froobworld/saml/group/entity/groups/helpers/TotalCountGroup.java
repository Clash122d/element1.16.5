// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity.groups.helpers;

import com.google.gson.JsonObject;
import com.froobworld.saml.group.entity.EntityGroupParser;
import com.froobworld.saml.group.entity.EntityGroupPropertyKey;
import java.util.Map;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.group.ProtoGroup;
import com.froobworld.saml.group.GroupStatusUpdater;
import com.froobworld.saml.group.Group;
import com.froobworld.saml.group.entity.SnapshotEntity;
import com.froobworld.saml.group.GroupMetadata;
import com.froobworld.saml.group.entity.EntityGroup;

public class TotalCountGroup implements EntityGroup
{
    private static final GroupMetadata METADATA;
    private double minimumSize;
    private double scaledMinimumSize;
    private boolean scaleToTps;
    private double minimumScaledMinimumSize;
    private double minimumScaleTpsRatio;
    
    private TotalCountGroup(final double minimumSize, final boolean scaleToTps, final double minimumScaledMinimumSize, final double minimumScaleTpsRatio) {
        this.minimumSize = minimumSize;
        this.scaledMinimumSize = minimumSize;
        this.scaleToTps = scaleToTps;
        this.minimumScaledMinimumSize = minimumScaledMinimumSize;
        this.minimumScaleTpsRatio = minimumScaleTpsRatio;
    }
    
    @Override
    public String getName() {
        return "default_total_count";
    }
    
    @Override
    public GroupMetadata getGroupMetadata() {
        return TotalCountGroup.METADATA;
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
                return Group.ProtoMemberStatus.MEMBER;
            }
            
            @Override
            public void updateStatus(final SnapshotEntity member) {
                ++this.count;
                this.group = (this.count >= TotalCountGroup.this.scaledMinimumSize);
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
            if (tps <= expectedTps * this.minimumScaleTpsRatio) {
                this.scaledMinimumSize = this.minimumScaledMinimumSize;
                return;
            }
            this.scaledMinimumSize = this.minimumSize + (expectedTps - tps) / (expectedTps - this.minimumScaleTpsRatio * expectedTps) * (this.minimumScaledMinimumSize - this.minimumSize);
        }
    }
    
    public static EntityGroupParser<TotalCountGroup> parser() {
        return new EntityGroupParser<TotalCountGroup>() {
            @Override
            public TotalCountGroup fromJson(final JsonObject jsonObject) {
                final Builder builder = new Builder(jsonObject.get("minimumSize").getAsDouble());
                if (jsonObject.has("scaleToTps")) {
                    builder.setScaleToTps(jsonObject.get("scaleToTps").getAsBoolean());
                }
                if (jsonObject.has("minimumScaledMinimumSize")) {
                    builder.setMinimumScaledMinimumSize(jsonObject.get("minimumScaledMinimumSize").getAsDouble());
                }
                if (jsonObject.has("minimumScaleTpsRatio")) {
                    builder.setMinimumScaleTpsRatio(jsonObject.get("minimumScaleTpsRatio").getAsDouble());
                }
                return builder.build();
            }
        };
    }
    
    static {
        METADATA = new GroupMetadata.Builder().setVolatile(false).setRestrictsEligibility(false).setRestrictsMemberStatus(false).setRestrictsGroupStatus(true).build();
    }
    
    public static class Builder
    {
        private double minimumSize;
        private boolean scaleToTps;
        private double minimumScaledMinimumSize;
        private double minimumScaleTpsRatio;
        
        public Builder(final double minimumSize) {
            this.minimumSize = minimumSize;
            this.scaleToTps = false;
            this.minimumScaledMinimumSize = 1.0;
            this.minimumScaleTpsRatio = 0.0;
        }
        
        public Builder setMinimumSize(final double minimumSize) {
            this.minimumSize = minimumSize;
            return this;
        }
        
        public Builder setScaleToTps(final boolean scaleToTps) {
            this.scaleToTps = scaleToTps;
            return this;
        }
        
        public Builder setMinimumScaledMinimumSize(final double minimumScaledMinimumSize) {
            this.minimumScaledMinimumSize = minimumScaledMinimumSize;
            return this;
        }
        
        public Builder setMinimumScaleTpsRatio(final double minimumScaleTpsRatio) {
            this.minimumScaleTpsRatio = minimumScaleTpsRatio;
            return this;
        }
        
        public TotalCountGroup build() {
            return new TotalCountGroup(this.minimumSize, this.scaleToTps, this.minimumScaledMinimumSize, this.minimumScaleTpsRatio, null);
        }
    }
}
