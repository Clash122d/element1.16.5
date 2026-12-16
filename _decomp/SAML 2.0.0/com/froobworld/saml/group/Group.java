// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group;

public interface Group<T>
{
    String getName();
    
    GroupMetadata getGroupMetadata();
    
    MembershipEligibility getMembershipEligibility(final T p0);
    
    GroupStatusUpdater<T> groupStatusUpdater();
    
    public enum MembershipEligibility
    {
        CENTRE, 
        MEMBER, 
        CENTRE_OR_MEMBER, 
        NONE;
    }
    
    public enum ProtoMemberStatus
    {
        MEMBER, 
        NON_MEMBER, 
        CONDITIONAL;
    }
}
