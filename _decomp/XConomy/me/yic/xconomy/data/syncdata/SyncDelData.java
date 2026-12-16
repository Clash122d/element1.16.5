// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.syncdata;

import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.info.SyncType;

public class SyncDelData extends PlayerData
{
    public SyncDelData(final PlayerData pd) {
        super(SyncType.DELETEDATA, pd.getUniqueId(), pd.getName(), pd.getBalance());
    }
    
    @Override
    public void SyncStart() {
        DataCon.deletePlayerData(this);
    }
}
