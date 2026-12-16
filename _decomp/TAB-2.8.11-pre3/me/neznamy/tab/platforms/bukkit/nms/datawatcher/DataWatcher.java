// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.nms.datawatcher;

import java.util.List;
import java.util.Iterator;
import me.neznamy.tab.platforms.bukkit.nms.NMSStorage;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.platforms.bukkit.nms.NMSHook;
import java.util.HashMap;
import java.util.Map;

public class DataWatcher
{
    private Map<Integer, DataWatcherItem> dataValues;
    private DataWatcherHelper helper;
    
    public DataWatcher() {
        this.dataValues = new HashMap<Integer, DataWatcherItem>();
        this.helper = new DataWatcherHelper(this);
    }
    
    public void setValue(final DataWatcherObject type, final Object value) {
        this.dataValues.put(type.position, new DataWatcherItem(type, value));
    }
    
    public void removeValue(final int position) {
        this.dataValues.remove(position);
    }
    
    public DataWatcherItem getItem(final int position) {
        return this.dataValues.get(position);
    }
    
    public DataWatcherHelper helper() {
        return this.helper;
    }
    
    public Object toNMS() throws Exception {
        final NMSStorage nms = NMSHook.nms;
        final Object nmsWatcher = nms.newDataWatcher.newInstance(null);
        for (final DataWatcherItem item : this.dataValues.values()) {
            if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 9) {
                nms.DataWatcher_REGISTER.invoke(nmsWatcher, nms.newDataWatcherObject.newInstance(item.type.position, item.type.classType), item.value);
            }
            else {
                nms.DataWatcher_REGISTER.invoke(nmsWatcher, item.type.position, item.value);
            }
        }
        return nmsWatcher;
    }
    
    public static DataWatcher fromNMS(final Object nmsWatcher) throws Exception {
        final DataWatcher watcher = new DataWatcher();
        final List<Object> items = (List<Object>)nmsWatcher.getClass().getMethod("c", (Class<?>[])new Class[0]).invoke(nmsWatcher, new Object[0]);
        if (items != null) {
            for (final Object watchableObject : items) {
                final DataWatcherItem w = DataWatcherItem.fromNMS(watchableObject);
                watcher.setValue(w.type, w.value);
            }
        }
        return watcher;
    }
}
