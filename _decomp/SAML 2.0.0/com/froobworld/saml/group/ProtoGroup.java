// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group;

public class ProtoGroup<T>
{
    private GroupStatusUpdater<? super T> groupStatusUpdater;
    private T centre;
    
    public ProtoGroup(final Group<? super T> group, final T centre) {
        this.groupStatusUpdater = group.groupStatusUpdater();
        this.centre = centre;
        this.groupStatusUpdater.updateStatus(centre);
    }
    
    public Group.ProtoMemberStatus attemptAddMember(final T candidate) {
        return this.groupStatusUpdater.attemptUpdateStatus(candidate, (ProtoGroup<? extends T>)this);
    }
    
    public T getCentre() {
        return this.centre;
    }
    
    public boolean isGroup() {
        return this.groupStatusUpdater.isGroup();
    }
}
