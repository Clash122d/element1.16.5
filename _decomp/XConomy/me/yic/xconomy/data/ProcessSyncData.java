// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data;

import java.util.UUID;
import java.io.IOException;
import me.yic.xconomy.adapter.comp.CPlayer;
import me.yic.xconomy.data.syncdata.SyncMessage;
import me.yic.xconomy.info.SyncType;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.info.SyncInfo;
import me.yic.xconomy.data.syncdata.SyncData;
import me.yic.xconomy.XConomy;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;

public class ProcessSyncData
{
    public static void process(final byte[] message) {
        final ByteArrayInputStream input = new ByteArrayInputStream(message);
        try {
            final ObjectInputStream ios = new ObjectInputStream(input);
            final String sv = ios.readUTF();
            if (!sv.equals(XConomy.syncversion)) {
                XConomy.getInstance().logger("\u6536\u5230\u4e0d\u540c\u7248\u672c\u63d2\u4ef6\u7684\u6570\u636e\uff0c\u65e0\u6cd5\u540c\u6b65\uff0c\u5f53\u524d\u63d2\u4ef6\u7248\u672c ", 1, XConomy.syncversion);
                return;
            }
            final SyncData ob = (SyncData)ios.readObject();
            if (ob.getServerKey().equals(SyncInfo.server_key)) {
                return;
            }
            if (!ob.getSign().equals(XConomyLoad.Config.SYNCDATA_SIGN)) {
                return;
            }
            if (ob.getSyncType().equals(SyncType.MESSAGE) || ob.getSyncType().equals(SyncType.MESSAGE_SEMI)) {
                final SyncMessage sd = (SyncMessage)ob;
                UUID muid = sd.getUniqueId();
                if (ob.getSyncType().equals(SyncType.MESSAGE_SEMI)) {
                    muid = sd.getRUniqueId();
                }
                final CPlayer p = new CPlayer(muid);
                if (p.isOnline()) {
                    p.sendMessage(sd.getMessage());
                }
            }
            else {
                ob.SyncStart();
            }
        }
        catch (final IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
