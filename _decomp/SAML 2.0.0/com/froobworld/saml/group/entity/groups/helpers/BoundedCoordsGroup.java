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

public class BoundedCoordsGroup implements EntityGroup
{
    private static final GroupMetadata METADATA;
    private double lowerX;
    private double lowerY;
    private double lowerZ;
    private double upperX;
    private double upperY;
    private double upperZ;
    
    private BoundedCoordsGroup(final double lowerX, final double lowerY, final double lowerZ, final double upperX, final double upperY, final double upperZ) {
        this.lowerX = lowerX;
        this.lowerY = lowerY;
        this.lowerZ = lowerZ;
        this.upperX = upperX;
        this.upperY = upperY;
        this.upperZ = upperZ;
    }
    
    @Override
    public String getName() {
        return "default_bounded_coords";
    }
    
    @Override
    public GroupMetadata getGroupMetadata() {
        return BoundedCoordsGroup.METADATA;
    }
    
    @Override
    public Group.MembershipEligibility getMembershipEligibility(final SnapshotEntity candidate) {
        final double x = candidate.getLocation().getX();
        final double y = candidate.getLocation().getY();
        final double z = candidate.getLocation().getZ();
        return (x > this.lowerX && x < this.upperX && y > this.lowerY && y < this.upperY && z > this.lowerZ && z < this.upperZ) ? Group.MembershipEligibility.CENTRE_OR_MEMBER : Group.MembershipEligibility.NONE;
    }
    
    @Override
    public GroupStatusUpdater<SnapshotEntity> groupStatusUpdater() {
        return new GroupStatusUpdater<SnapshotEntity>() {
            @Override
            public Group.ProtoMemberStatus getProtoMemberStatus(final SnapshotEntity candidate, final ProtoGroup<? extends SnapshotEntity> protoGroup) {
                final double x = candidate.getLocation().getX();
                final double y = candidate.getLocation().getY();
                final double z = candidate.getLocation().getZ();
                return (x > BoundedCoordsGroup.this.lowerX && x < BoundedCoordsGroup.this.upperX && y > BoundedCoordsGroup.this.lowerY && y < BoundedCoordsGroup.this.upperY && z > BoundedCoordsGroup.this.lowerZ && z < BoundedCoordsGroup.this.upperZ) ? Group.ProtoMemberStatus.MEMBER : Group.ProtoMemberStatus.NON_MEMBER;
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
    
    public static EntityGroupParser<BoundedCoordsGroup> parser() {
        return new EntityGroupParser<BoundedCoordsGroup>() {
            @Override
            public BoundedCoordsGroup fromJson(final JsonObject jsonObject) {
                final Builder builder = new Builder();
                if (jsonObject.has("lowerX")) {
                    builder.setLowerX(jsonObject.get("lowerX").getAsDouble());
                }
                if (jsonObject.has("lowerY")) {
                    builder.setLowerY(jsonObject.get("lowerY").getAsDouble());
                }
                if (jsonObject.has("lowerZ")) {
                    builder.setLowerZ(jsonObject.get("lowerZ").getAsDouble());
                }
                if (jsonObject.has("upperX")) {
                    builder.setUpperX(jsonObject.get("upperX").getAsDouble());
                }
                if (jsonObject.has("upperY")) {
                    builder.setUpperY(jsonObject.get("upperY").getAsDouble());
                }
                if (jsonObject.has("upperZ")) {
                    builder.setUpperZ(jsonObject.get("upperZ").getAsDouble());
                }
                return builder.build();
            }
        };
    }
    
    static {
        METADATA = new GroupMetadata.Builder().setVolatile(false).setRestrictsEligibility(true).setRestrictsMemberStatus(true).setRestrictsGroupStatus(false).build();
    }
    
    public static class Builder
    {
        private double lowerX;
        private double lowerY;
        private double lowerZ;
        private double upperX;
        private double upperY;
        private double upperZ;
        
        public Builder() {
            this.lowerX = Double.NEGATIVE_INFINITY;
            this.lowerY = Double.NEGATIVE_INFINITY;
            this.lowerZ = Double.NEGATIVE_INFINITY;
            this.upperX = Double.POSITIVE_INFINITY;
            this.upperY = Double.POSITIVE_INFINITY;
            this.upperZ = Double.POSITIVE_INFINITY;
        }
        
        public Builder setLowerX(final double lowerX) {
            this.lowerX = lowerX;
            return this;
        }
        
        public Builder setLowerY(final double lowerY) {
            this.lowerY = lowerY;
            return this;
        }
        
        public Builder setLowerZ(final double lowerZ) {
            this.lowerZ = lowerZ;
            return this;
        }
        
        public Builder setUpperX(final double upperX) {
            this.upperX = upperX;
            return this;
        }
        
        public Builder setUpperY(final double upperY) {
            this.upperY = upperY;
            return this;
        }
        
        public Builder setUpperZ(final double upperZ) {
            this.upperZ = upperZ;
            return this;
        }
        
        public BoundedCoordsGroup build() {
            return new BoundedCoordsGroup(this.lowerX, this.lowerY, this.lowerZ, this.upperX, this.upperY, this.upperZ, null);
        }
    }
}
