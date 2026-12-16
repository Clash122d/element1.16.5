// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.syncdata.tab;

import me.yic.xconomy.AdapterManager;
import java.util.UUID;
import me.yic.xconomy.info.SyncType;
import me.yic.xconomy.data.syncdata.SyncData;

public class SyncTabQuit extends SyncData
{
    private final String name;
    
    public SyncTabQuit(final String name) {
        super(SyncType.TAB_QUIT, null);
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public void SyncStart() {
        AdapterManager.Tab_PlayerList.remove(this.name);
    }
}
