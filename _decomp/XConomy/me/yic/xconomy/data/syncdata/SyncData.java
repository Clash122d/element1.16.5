// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.syncdata;

import java.io.IOException;
import me.yic.xconomy.XConomy;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import me.yic.xconomy.info.SyncInfo;
import me.yic.xconomy.XConomyLoad;
import java.io.ByteArrayOutputStream;
import java.util.UUID;
import me.yic.xconomy.info.SyncType;
import java.io.Serializable;

public abstract class SyncData implements Serializable
{
    String server_key;
    String sign;
    final SyncType st;
    final UUID uuid;
    
    protected SyncData(final SyncType st, final UUID uuid) {
        this.st = st;
        this.uuid = uuid;
    }
    
    public String getSign() {
        return this.sign;
    }
    
    public String getServerKey() {
        return this.server_key;
    }
    
    public UUID getUniqueId() {
        return this.uuid;
    }
    
    public SyncType getSyncType() {
        return this.st;
    }
    
    public ByteArrayOutputStream toByteArray(final String syncversion) {
        this.sign = XConomyLoad.Config.SYNCDATA_SIGN;
        this.server_key = SyncInfo.server_key;
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            final ObjectOutputStream oos = new ObjectOutputStream(output);
            oos.writeUTF(XConomy.syncversion);
            oos.writeObject(this);
            oos.flush();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return output;
    }
    
    public abstract void SyncStart();
}
