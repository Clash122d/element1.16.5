// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity.groups;

import java.util.Iterator;
import com.google.gson.JsonElement;
import java.util.HashSet;
import com.google.gson.JsonObject;
import com.froobworld.saml.group.entity.EntityGroupParser;
import com.froobworld.saml.group.entity.EntityGroupPropertyKey;
import java.util.Map;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.group.ProtoGroup;
import com.froobworld.saml.group.GroupStatusUpdater;
import com.froobworld.saml.utils.SetUtils;
import com.froobworld.saml.group.Group;
import com.froobworld.saml.group.entity.SnapshotEntity;
import java.util.Set;
import com.froobworld.saml.group.GroupMetadata;
import com.froobworld.saml.group.entity.EntityGroup;

public class SingularGroup implements EntityGroup
{
    private final GroupMetadata metadata;
    private Set<String> acceptedTypes;
    
    private SingularGroup(final Set<String> acceptedTypes) {
        this.acceptedTypes = acceptedTypes;
        this.metadata = new GroupMetadata.Builder().setVolatile(false).setRestrictsEligibility(acceptedTypes != null).setRestrictsMemberStatus(true).setRestrictsGroupStatus(false).build();
    }
    
    @Override
    public String getName() {
        return "default_singular";
    }
    
    @Override
    public GroupMetadata getGroupMetadata() {
        return this.metadata;
    }
    
    @Override
    public Group.MembershipEligibility getMembershipEligibility(final SnapshotEntity candidate) {
        return (this.acceptedTypes == null || !SetUtils.disjoint(this.acceptedTypes, candidate.getTypeIdentifiers())) ? Group.MembershipEligibility.CENTRE : Group.MembershipEligibility.NONE;
    }
    
    @Override
    public GroupStatusUpdater<SnapshotEntity> groupStatusUpdater() {
        return new GroupStatusUpdater<SnapshotEntity>() {
            @Override
            public Group.ProtoMemberStatus getProtoMemberStatus(final SnapshotEntity candidate, final ProtoGroup<? extends SnapshotEntity> protoGroup) {
                return Group.ProtoMemberStatus.NON_MEMBER;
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
    
    public static EntityGroupParser<SingularGroup> parser() {
        return new EntityGroupParser<SingularGroup>() {
            @Override
            public SingularGroup fromJson(final JsonObject jsonObject) {
                Set<String> acceptedTypes = null;
                if (jsonObject.has("acceptedTypes")) {
                    acceptedTypes = new HashSet<String>();
                    for (final JsonElement jsonElement : jsonObject.get("acceptedTypes").getAsJsonArray()) {
                        acceptedTypes.add(jsonElement.getAsString());
                    }
                }
                return new SingularGroup(acceptedTypes, null);
            }
        };
    }
}
