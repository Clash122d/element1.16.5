// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.association;

import com.google.common.base.Preconditions;
import com.sk89q.worldguard.domains.Association;

public final class Associables
{
    private static final RegionAssociable OWNER_ASSOCIABLE;
    private static final RegionAssociable MEMBER_ASSOCIABLE;
    private static final RegionAssociable NON_MEMBER_ASSOCIABLE;
    
    private Associables() {
    }
    
    public static RegionAssociable constant(final Association association) {
        Preconditions.checkNotNull((Object)association);
        switch (association) {
            case OWNER: {
                return Associables.OWNER_ASSOCIABLE;
            }
            case MEMBER: {
                return Associables.MEMBER_ASSOCIABLE;
            }
            case NON_MEMBER: {
                return Associables.NON_MEMBER_ASSOCIABLE;
            }
            default: {
                return new ConstantAssociation(association);
            }
        }
    }
    
    static {
        OWNER_ASSOCIABLE = new ConstantAssociation(Association.OWNER);
        MEMBER_ASSOCIABLE = new ConstantAssociation(Association.MEMBER);
        NON_MEMBER_ASSOCIABLE = new ConstantAssociation(Association.NON_MEMBER);
    }
}
