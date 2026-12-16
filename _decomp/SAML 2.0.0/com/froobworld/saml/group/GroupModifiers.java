// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group;

public class GroupModifiers
{
    public static <T> Group<T> conditionalise(final String resultName, final Group<T> group) {
        return new Group<T>() {
            @Override
            public String getName() {
                return resultName;
            }
            
            @Override
            public GroupMetadata getGroupMetadata() {
                return group.getGroupMetadata();
            }
            
            @Override
            public MembershipEligibility getMembershipEligibility(final T candidate) {
                return group.getMembershipEligibility(candidate);
            }
            
            @Override
            public GroupStatusUpdater<T> groupStatusUpdater() {
                final GroupStatusUpdater<T> groupStatusUpdater = group.groupStatusUpdater();
                return new GroupStatusUpdater<T>() {
                    @Override
                    public ProtoMemberStatus getProtoMemberStatus(final T candidate, final ProtoGroup<? extends T> protoGroup) {
                        final ProtoMemberStatus protoMemberStatus = groupStatusUpdater.getProtoMemberStatus(candidate, protoGroup);
                        return (protoMemberStatus == ProtoMemberStatus.MEMBER) ? ProtoMemberStatus.CONDITIONAL : protoMemberStatus;
                    }
                    
                    @Override
                    public void updateStatus(final T member) {
                        groupStatusUpdater.updateStatus(member);
                    }
                    
                    @Override
                    public ProtoMemberStatus attemptUpdateStatus(final T candidate, final ProtoGroup<? extends T> protoGroup) {
                        final ProtoMemberStatus protoMemberStatus = groupStatusUpdater.attemptUpdateStatus(candidate, protoGroup);
                        return (protoMemberStatus == ProtoMemberStatus.MEMBER) ? ProtoMemberStatus.CONDITIONAL : protoMemberStatus;
                    }
                    
                    @Override
                    public boolean isGroup() {
                        return groupStatusUpdater.isGroup();
                    }
                };
            }
        };
    }
    
    public static <T> Group<T> negateStatus(final String resultName, final Group<T> group) {
        return new Group<T>() {
            private final GroupMetadata metadata = new GroupMetadata.Builder().setRestrictsEligibility(true).setRestrictsMemberStatus(group.getGroupMetadata().restrictsMemberStatus()).setRestrictsGroupStatus(group.getGroupMetadata().restrictsGroupStatus()).setVolatile(true).build();
            
            @Override
            public String getName() {
                return resultName;
            }
            
            @Override
            public GroupMetadata getGroupMetadata() {
                return this.metadata;
            }
            
            @Override
            public MembershipEligibility getMembershipEligibility(final T candidate) {
                return group.getMembershipEligibility(candidate);
            }
            
            @Override
            public GroupStatusUpdater<T> groupStatusUpdater() {
                final GroupStatusUpdater<T> groupStatusUpdater = group.groupStatusUpdater();
                return new GroupStatusUpdater<T>() {
                    @Override
                    public ProtoMemberStatus getProtoMemberStatus(final T candidate, final ProtoGroup<? extends T> protoGroup) {
                        return groupStatusUpdater.getProtoMemberStatus(candidate, protoGroup);
                    }
                    
                    @Override
                    public void updateStatus(final T member) {
                        groupStatusUpdater.updateStatus(member);
                    }
                    
                    @Override
                    public ProtoMemberStatus attemptUpdateStatus(final T candidate, final ProtoGroup<? extends T> protoGroup) {
                        return groupStatusUpdater.attemptUpdateStatus(candidate, protoGroup);
                    }
                    
                    @Override
                    public boolean isGroup() {
                        return !groupStatusUpdater.isGroup();
                    }
                };
            }
        };
    }
    
    public static <T> Group<T> negateEligibility(final String resultName, final Group<T> group) {
        return new Group<T>() {
            private final GroupMetadata metadata = new GroupMetadata.Builder().setRestrictsEligibility(true).setRestrictsMemberStatus(group.getGroupMetadata().restrictsMemberStatus()).setRestrictsGroupStatus(group.getGroupMetadata().restrictsGroupStatus()).setVolatile(group.getGroupMetadata().isVolatile()).build();
            
            @Override
            public String getName() {
                return resultName;
            }
            
            @Override
            public GroupMetadata getGroupMetadata() {
                return this.metadata;
            }
            
            @Override
            public MembershipEligibility getMembershipEligibility(final T candidate) {
                switch (group.getMembershipEligibility(candidate)) {
                    case CENTRE: {
                        return MembershipEligibility.MEMBER;
                    }
                    case MEMBER: {
                        return MembershipEligibility.CENTRE;
                    }
                    case CENTRE_OR_MEMBER: {
                        return MembershipEligibility.NONE;
                    }
                    case NONE: {
                        return MembershipEligibility.CENTRE_OR_MEMBER;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            @Override
            public GroupStatusUpdater<T> groupStatusUpdater() {
                return group.groupStatusUpdater();
            }
        };
    }
    
    public static <T> Group<T> negateMemberStatus(final String resultName, final Group<T> group) {
        return new Group<T>() {
            private final GroupMetadata metadata = new GroupMetadata.Builder().setRestrictsGroupStatus(group.getGroupMetadata().restrictsGroupStatus()).setRestrictsEligibility(group.getGroupMetadata().restrictsEligibility()).setRestrictsMemberStatus(true).setVolatile(group.getGroupMetadata().isVolatile()).build();
            
            @Override
            public String getName() {
                return resultName;
            }
            
            @Override
            public GroupMetadata getGroupMetadata() {
                return this.metadata;
            }
            
            @Override
            public MembershipEligibility getMembershipEligibility(final T candidate) {
                return group.getMembershipEligibility(candidate);
            }
            
            @Override
            public GroupStatusUpdater<T> groupStatusUpdater() {
                final GroupStatusUpdater<T> groupStatusUpdater = group.groupStatusUpdater();
                return new GroupStatusUpdater<T>() {
                    @Override
                    public ProtoMemberStatus getProtoMemberStatus(final T candidate, final ProtoGroup<? extends T> protoGroup) {
                        final ProtoMemberStatus protoMemberStatus = groupStatusUpdater.getProtoMemberStatus(candidate, protoGroup);
                        return (protoMemberStatus == ProtoMemberStatus.NON_MEMBER) ? ProtoMemberStatus.MEMBER : ProtoMemberStatus.NON_MEMBER;
                    }
                    
                    @Override
                    public void updateStatus(final T member) {
                        groupStatusUpdater.updateStatus(member);
                    }
                    
                    @Override
                    public boolean isGroup() {
                        return groupStatusUpdater.isGroup();
                    }
                };
            }
        };
    }
    
    public static <T> Group<T> negateMembers(final String resultName, Group<T> group) {
        final Group<T> result = group;
        if (group.getGroupMetadata().restrictsEligibility()) {
            group = (Group<T>)negateEligibility(resultName, (Group<Object>)group);
        }
        if (group.getGroupMetadata().restrictsMemberStatus()) {
            group = (Group<T>)negateMemberStatus(resultName, (Group<Object>)group);
        }
        return result;
    }
}
