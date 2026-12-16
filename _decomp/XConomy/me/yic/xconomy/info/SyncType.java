// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

public enum SyncType
{
    UPDATEPLAYER("updateplayer"), 
    BALANCEALL("balanceall"), 
    MESSAGE("message"), 
    MESSAGE_SEMI("message#semi"), 
    BROADCAST("broadcast"), 
    SYNCONLINEUUID("syncOnlineUUID"), 
    PERMISSION("permission"), 
    DELETEDATA("deletedata"), 
    TAB_JOIN("tab_join"), 
    TAB_QUIT("tab_quit");
    
    final String value;
    
    private SyncType(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
    
    public boolean equals(final SyncType Other) {
        return this.value.equals(Other.value);
    }
}
