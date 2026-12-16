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

public class ChunkGroup implements EntityGroup
{
    private static final GroupMetadata METADATA;
    
    @Override
    public String getName() {
        return "default_chunk";
    }
    
    @Override
    public GroupMetadata getGroupMetadata() {
        return ChunkGroup.METADATA;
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
                return (candidate.getLocation().getBlockX() >> 4 == ((SnapshotEntity)protoGroup.getCentre()).getLocation().getBlockX() >> 4 && candidate.getLocation().getBlockZ() >> 4 == ((SnapshotEntity)protoGroup.getCentre()).getLocation().getBlockZ() >> 4) ? Group.ProtoMemberStatus.MEMBER : Group.ProtoMemberStatus.NON_MEMBER;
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
    
    public static EntityGroupParser<ChunkGroup> parser() {
        return new EntityGroupParser<ChunkGroup>() {
            @Override
            public ChunkGroup fromJson(final JsonObject jsonObject) {
                return new ChunkGroup();
            }
        };
    }
    
    static {
        METADATA = new GroupMetadata.Builder().setVolatile(false).setRestrictsEligibility(false).setRestrictsMemberStatus(true).setRestrictsGroupStatus(false).build();
    }
}
