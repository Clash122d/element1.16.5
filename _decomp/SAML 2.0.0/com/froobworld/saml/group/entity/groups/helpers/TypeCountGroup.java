// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity.groups.helpers;

import java.util.Arrays;
import com.google.gson.JsonObject;
import com.froobworld.saml.group.entity.EntityGroupParser;
import java.util.Iterator;
import com.froobworld.saml.group.entity.EntityGroupPropertyKey;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.group.ProtoGroup;
import java.util.HashMap;
import com.froobworld.saml.group.GroupStatusUpdater;
import com.froobworld.saml.group.Group;
import com.froobworld.saml.group.entity.SnapshotEntity;
import org.bukkit.entity.EntityType;
import java.util.Map;
import com.froobworld.saml.group.GroupMetadata;
import com.froobworld.saml.group.entity.EntityGroup;

public class TypeCountGroup implements EntityGroup
{
    private static final GroupMetadata METADATA;
    private Map<EntityType, Double> typedMinimumSize;
    private Map<EntityType, Double> scaledTypedMinimumSize;
    private boolean scaleToTps;
    private Map<EntityType, Double> typedMinimumScaledMinimumSize;
    private double minimumScaleTpsRatio;
    
    private TypeCountGroup(final Map<EntityType, Double> typedMinimumSize, final boolean scaleToTps, final Map<EntityType, Double> typedMinimumScaledMinimumSize, final double minimumScaleTpsRatio) {
        this.typedMinimumSize = typedMinimumSize;
        this.scaledTypedMinimumSize = typedMinimumSize;
        this.scaleToTps = scaleToTps;
        this.typedMinimumScaledMinimumSize = typedMinimumScaledMinimumSize;
        this.minimumScaleTpsRatio = minimumScaleTpsRatio;
    }
    
    @Override
    public String getName() {
        return "default_type_count";
    }
    
    @Override
    public GroupMetadata getGroupMetadata() {
        return TypeCountGroup.METADATA;
    }
    
    @Override
    public Group.MembershipEligibility getMembershipEligibility(final SnapshotEntity candidate) {
        return Group.MembershipEligibility.CENTRE_OR_MEMBER;
    }
    
    @Override
    public GroupStatusUpdater<SnapshotEntity> groupStatusUpdater() {
        return new GroupStatusUpdater<SnapshotEntity>() {
            private Map<EntityType, Integer> typedCounts = new HashMap<EntityType, Integer>();
            private boolean group = false;
            
            @Override
            public Group.ProtoMemberStatus getProtoMemberStatus(final SnapshotEntity candidate, final ProtoGroup<? extends SnapshotEntity> protoGroup) {
                return Group.ProtoMemberStatus.MEMBER;
            }
            
            @Override
            public void updateStatus(final SnapshotEntity member) {
                this.typedCounts.put(member.getType(), this.typedCounts.getOrDefault(member.getType(), 0) + 1);
                this.group = TypeCountGroup.this.typedMinimumSize.entrySet().stream().allMatch(e -> this.typedCounts.getOrDefault(e.getKey(), 0) >= TypeCountGroup.this.scaledTypedMinimumSize.get(e.getKey()));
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
            for (final Map.Entry<EntityType, Double> entry : this.typedMinimumSize.entrySet()) {
                final double scaledSize = (tps <= this.minimumScaleTpsRatio * expectedTps) ? this.typedMinimumScaledMinimumSize.get(entry.getKey()) : (entry.getValue() + (expectedTps - tps) / (expectedTps - this.minimumScaleTpsRatio * expectedTps) * (this.typedMinimumScaledMinimumSize.get(entry.getKey()) - entry.getValue()));
                this.scaledTypedMinimumSize.put(entry.getKey(), scaledSize);
            }
        }
    }
    
    public static EntityGroupParser<TypeCountGroup> parser() {
        return new EntityGroupParser<TypeCountGroup>() {
            @Override
            public TypeCountGroup fromJson(final JsonObject jsonObject) {
                final Builder builder = new Builder();
                if (jsonObject.has("typedMinimumSize")) {
                    final JsonObject typeCountObject = jsonObject.get("typedMinimumSize").getAsJsonObject();
                    for (final EntityType type : EntityType.values()) {
                        if (typeCountObject.has(type.name())) {
                            builder.setTypeMinimumSize(type, typeCountObject.get(type.name()).getAsDouble());
                        }
                    }
                }
                if (jsonObject.has("scaleToTps")) {
                    builder.setScaleToTps(jsonObject.get("scaleToTps").getAsBoolean());
                }
                if (jsonObject.has("typedMinimumScaledMinimumSize")) {
                    final JsonObject typeMinimumScaledObject = jsonObject.get("typedMinimumScaledMinimumSize").getAsJsonObject();
                    for (final EntityType type : EntityType.values()) {
                        if (typeMinimumScaledObject.has(type.name())) {
                            builder.setTypeMinimumScaledMinimumSize(type, typeMinimumScaledObject.get(type.name()).getAsDouble());
                        }
                    }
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
        private Map<EntityType, Double> typedMinimumSize;
        private boolean scaleToTps;
        private Map<EntityType, Double> typedMinimumScaledMinimumSize;
        private double minimumScaleTpsRatio;
        
        public Builder() {
            this.typedMinimumSize = new HashMap<EntityType, Double>();
            Arrays.stream(EntityType.values()).forEach(e -> {
                final Double n = this.typedMinimumSize.put(e, 0.0);
                return;
            });
            this.scaleToTps = false;
            this.typedMinimumScaledMinimumSize = new HashMap<EntityType, Double>();
            Arrays.stream(EntityType.values()).forEach(e -> {
                final Double n2 = this.typedMinimumScaledMinimumSize.put(e, 0.0);
                return;
            });
            this.minimumScaleTpsRatio = 0.0;
        }
        
        public Builder setTypeMinimumSize(final EntityType type, final double minimumSize) {
            this.typedMinimumSize.put(type, minimumSize);
            return this;
        }
        
        public Builder setScaleToTps(final boolean scaleToTps) {
            this.scaleToTps = scaleToTps;
            return this;
        }
        
        public Builder setTypeMinimumScaledMinimumSize(final EntityType type, final double minimumScaledMinimumSize) {
            this.typedMinimumScaledMinimumSize.put(type, minimumScaledMinimumSize);
            return this;
        }
        
        public Builder setMinimumScaleTpsRatio(final double minimumScaleTpsRatio) {
            this.minimumScaleTpsRatio = minimumScaleTpsRatio;
            return this;
        }
        
        public TypeCountGroup build() {
            return new TypeCountGroup(this.typedMinimumSize, this.scaleToTps, this.typedMinimumScaledMinimumSize, this.minimumScaleTpsRatio, null);
        }
    }
}
