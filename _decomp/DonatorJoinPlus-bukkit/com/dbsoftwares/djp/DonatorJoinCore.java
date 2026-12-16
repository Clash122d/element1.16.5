// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp;

public class DonatorJoinCore
{
    private static DonatorJoinBase instance;
    
    public static DonatorJoinBase getInstance() {
        return DonatorJoinCore.instance;
    }
    
    public static void setInstance(final DonatorJoinBase inst) {
        DonatorJoinCore.instance = inst;
    }
    
    static {
        DonatorJoinCore.instance = null;
    }
}
