// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group;

import java.util.ListIterator;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Collection;

public class ObjectGrouper
{
    public static <T> List<GroupedObject<T>> groupObjects(final Collection<T> objects, final Set<? extends Group<? super T>> groups, final long maxOperationTime) {
        final long startTime = System.currentTimeMillis();
        final HashMap<T, List<ProtoGroupedObject<T>>> protoGroupedObjects = new HashMap<T, List<ProtoGroupedObject<T>>>();
        for (final Group<? super T> group : groups) {
            final List<ProtoGroupedObject<T>> groupProtoGroupedObjects = new ArrayList<ProtoGroupedObject<T>>();
            final List<ProtoGroupedObject<T>> definiteGroupProtoGroupedObjects = new ArrayList<ProtoGroupedObject<T>>();
            for (final T object : objects) {
                if (maxOperationTime != 0L && System.currentTimeMillis() - startTime >= maxOperationTime) {
                    break;
                }
                final List<ProtoGroupedObject<T>> protoGroupedObjectsList = protoGroupedObjects.computeIfAbsent(object, k -> new ArrayList());
                final Group.MembershipEligibility nextMembershipEligibility = group.getMembershipEligibility(object);
                if (nextMembershipEligibility == Group.MembershipEligibility.NONE) {
                    continue;
                }
                final ProtoGroupedObject<T> nextProtoGroupedObject = new ProtoGroupedObject<T>(object);
                ((ProtoGroupedObject<Object>)nextProtoGroupedObject).group = (Group<? super Object>)group;
                ((ProtoGroupedObject<Object>)nextProtoGroupedObject).membershipEligibility = nextMembershipEligibility;
                if (nextMembershipEligibility == Group.MembershipEligibility.CENTRE || nextMembershipEligibility == Group.MembershipEligibility.CENTRE_OR_MEMBER) {
                    ((ProtoGroupedObject<Object>)nextProtoGroupedObject).centreGroup = (ProtoGroup<Object>)new ProtoGroup((Group<? super T>)group, (T)object);
                }
                ListIterator<ProtoGroupedObject<T>> iterator = groupProtoGroupedObjects.listIterator(groupProtoGroupedObjects.size());
                while (iterator.hasPrevious()) {
                    final ProtoGroupedObject<T> otherProtoGroupedObject = iterator.previous();
                    if (((ProtoGroupedObject<Object>)otherProtoGroupedObject).definiteGroup) {
                        iterator.remove();
                        definiteGroupProtoGroupedObjects.add(otherProtoGroupedObject);
                    }
                    else {
                        checkMembershipAndUpdate(nextProtoGroupedObject, otherProtoGroupedObject);
                    }
                }
                iterator = definiteGroupProtoGroupedObjects.listIterator(definiteGroupProtoGroupedObjects.size());
                while (iterator.hasPrevious()) {
                    final ProtoGroupedObject<T> otherProtoGroupedObject = iterator.previous();
                    checkMembershipAndUpdate(nextProtoGroupedObject, otherProtoGroupedObject);
                    if (nextProtoGroupedObject.isDefiniteGroup()) {
                        break;
                    }
                }
                protoGroupedObjectsList.add(nextProtoGroupedObject);
                if (nextProtoGroupedObject.isDefiniteGroup()) {
                    definiteGroupProtoGroupedObjects.add(nextProtoGroupedObject);
                }
                else {
                    groupProtoGroupedObjects.add(nextProtoGroupedObject);
                }
            }
        }
        final ArrayList<GroupedObject<T>> groupedObjects = new ArrayList<GroupedObject<T>>(objects.size());
        for (final Map.Entry<T, List<ProtoGroupedObject<T>>> entry : protoGroupedObjects.entrySet()) {
            final Set<Group<? super T>> objectGroups = new HashSet<Group<? super T>>();
            for (final ProtoGroupedObject<T> protoGroupedObject : entry.getValue()) {
                if (protoGroupedObject.inGroup()) {
                    objectGroups.add(((ProtoGroupedObject<Object>)protoGroupedObject).group);
                }
            }
            groupedObjects.add(new GroupedObject<T>(entry.getKey(), objectGroups));
        }
        return groupedObjects;
    }
    
    public static <T> List<GroupedObject<T>> groupObjects(final Collection<T> objects, final Set<? extends Group<? super T>> groups) {
        return groupObjects(objects, groups, 0L);
    }
    
    private static boolean isDefiniteGroup(final ProtoGroupedObject protoGroupedObject) {
        return !protoGroupedObject.group.getGroupMetadata().isVolatile() && protoGroupedObject.centreGroup != null && protoGroupedObject.centreGroup.isGroup();
    }
    
    private static <T> void checkMembershipAndUpdate(final ProtoGroupedObject<T> protoGroupedObject1, final ProtoGroupedObject<T> protoGroupedObject2) {
        final ProtoGroup<T> centreGroup1 = (ProtoGroup<T>)((ProtoGroupedObject<Object>)protoGroupedObject1).centreGroup;
        final ProtoGroup<T> centreGroup2 = (ProtoGroup<T>)((ProtoGroupedObject<Object>)protoGroupedObject2).centreGroup;
        final boolean isDefiniteGroup1 = protoGroupedObject1.isDefiniteGroup();
        final boolean isDefiniteGroup2 = protoGroupedObject2.isDefiniteGroup();
        if (isDefiniteGroup1 && isDefiniteGroup2) {
            return;
        }
        if ((!isDefiniteGroup1 || !((ProtoGroupedObject<Object>)protoGroupedObject2).quickMemberStatus) && centreGroup1 != null && (((ProtoGroupedObject<Object>)protoGroupedObject2).membershipEligibility == Group.MembershipEligibility.MEMBER || ((ProtoGroupedObject<Object>)protoGroupedObject2).membershipEligibility == Group.MembershipEligibility.CENTRE_OR_MEMBER)) {
            final Group.ProtoMemberStatus protoMemberStatus = centreGroup1.attemptAddMember((T)((ProtoGroupedObject<Object>)protoGroupedObject2).object);
            if (protoMemberStatus == Group.ProtoMemberStatus.MEMBER) {
                ((ProtoGroupedObject<Object>)protoGroupedObject2).memberGroups.add(centreGroup1);
                if (isDefiniteGroup1) {
                    ((ProtoGroupedObject<Object>)protoGroupedObject2).quickMemberStatus = true;
                }
            }
        }
        if ((!isDefiniteGroup2 || !((ProtoGroupedObject<Object>)protoGroupedObject1).quickMemberStatus) && centreGroup2 != null && (((ProtoGroupedObject<Object>)protoGroupedObject1).membershipEligibility == Group.MembershipEligibility.MEMBER || ((ProtoGroupedObject<Object>)protoGroupedObject1).membershipEligibility == Group.MembershipEligibility.CENTRE_OR_MEMBER)) {
            final Group.ProtoMemberStatus protoMemberStatus = centreGroup2.attemptAddMember((T)((ProtoGroupedObject<Object>)protoGroupedObject1).object);
            if (protoMemberStatus == Group.ProtoMemberStatus.MEMBER) {
                ((ProtoGroupedObject<Object>)protoGroupedObject1).memberGroups.add(centreGroup2);
                if (isDefiniteGroup2) {
                    ((ProtoGroupedObject<Object>)protoGroupedObject1).quickMemberStatus = true;
                }
            }
        }
    }
    
    private static class ProtoGroupedObject<T>
    {
        private T object;
        private Group<? super T> group;
        private Group.MembershipEligibility membershipEligibility;
        private ProtoGroup<T> centreGroup;
        private List<ProtoGroup<T>> memberGroups;
        private boolean quickMemberStatus;
        private boolean definiteGroup;
        
        public ProtoGroupedObject(final T object) {
            this.object = object;
            this.memberGroups = new ArrayList<ProtoGroup<T>>();
        }
        
        public boolean inGroup() {
            if (this.quickMemberStatus) {
                return true;
            }
            if (this.centreGroup != null && this.centreGroup.isGroup()) {
                return true;
            }
            for (final ProtoGroup protoGroup : this.memberGroups) {
                if (protoGroup.isGroup()) {
                    return true;
                }
            }
            return false;
        }
        
        public boolean isDefiniteGroup() {
            return this.definiteGroup || (isDefiniteGroup(this) && (this.definiteGroup = true));
        }
    }
}
