// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.syncdata.tab;

import me.yic.xconomy.AdapterManager;
import java.util.UUID;
import me.yic.xconomy.info.SyncType;
import me.yic.xconomy.data.syncdata.SyncData;

public class SyncTabJoin extends SyncData
{
    private final String name;
    
    public SyncTabJoin(final String name) {
        super(SyncType.TAB_JOIN, null);
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public void SyncStart() {
        if (!AdapterManager.Tab_PlayerList.contains(this.name)) {
            AdapterManager.Tab_PlayerList.add(this.name);
        }
    }
}
