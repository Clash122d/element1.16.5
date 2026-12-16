// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity.groups.helpers;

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

public class SpecificCentreTypeGroup implements EntityGroup
{
    private static final GroupMetadata METADATA;
    private Set<String> acceptedTypes;
    
    public SpecificCentreTypeGroup(final Set<String> acceptedTypes) {
        this.acceptedTypes = acceptedTypes;
    }
    
    @Override
    public String getName() {
        return "default_specific_center_type";
    }
    
    @Override
    public GroupMetadata getGroupMetadata() {
        return SpecificCentreTypeGroup.METADATA;
    }
    
    @Override
    public Group.MembershipEligibility getMembershipEligibility(final SnapshotEntity candidate) {
        return SetUtils.disjoint(this.acceptedTypes, candidate.getTypeIdentifiers()) ? Group.MembershipEligibility.MEMBER : Group.MembershipEligibility.CENTRE_OR_MEMBER;
    }
    
    @Override
    public GroupStatusUpdater<SnapshotEntity> groupStatusUpdater() {
        return new GroupStatusUpdater<SnapshotEntity>() {
            @Override
            public Group.ProtoMemberStatus getProtoMemberStatus(final SnapshotEntity candidate, final ProtoGroup<? extends SnapshotEntity> protoGroup) {
                return Group.ProtoMemberStatus.MEMBER;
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
    
    public static EntityGroupParser<SpecificCentreTypeGroup> parser() {
        return new EntityGroupParser<SpecificCentreTypeGroup>() {
            @Override
            public SpecificCentreTypeGroup fromJson(final JsonObject jsonObject) {
                final Set<String> acceptedTypes = new HashSet<String>();
                for (final JsonElement jsonElement : jsonObject.get("acceptedTypes").getAsJsonArray()) {
                    acceptedTypes.add(jsonElement.getAsString());
                }
                return new SpecificCentreTypeGroup(acceptedTypes);
            }
        };
    }
    
    static {
        METADATA = new GroupMetadata.Builder().setVolatile(false).setRestrictsEligibility(true).setRestrictsMemberStatus(false).setRestrictsGroupStatus(false).build();
    }
}
