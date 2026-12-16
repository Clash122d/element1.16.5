// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group;

public interface GroupStatusUpdater<T>
{
    Group.ProtoMemberStatus getProtoMemberStatus(final T p0, final ProtoGroup<? extends T> p1);
    
    void updateStatus(final T p0);
    
    boolean isGroup();
    
    default Group.ProtoMemberStatus attemptUpdateStatus(final T candidate, final ProtoGroup<? extends T> protoGroup) {
        final Group.ProtoMemberStatus protoMemberStatus = this.getProtoMemberStatus(candidate, protoGroup);
        if (protoMemberStatus != Group.ProtoMemberStatus.NON_MEMBER) {
            this.updateStatus(candidate);
        }
        return protoMemberStatus;
    }
}
