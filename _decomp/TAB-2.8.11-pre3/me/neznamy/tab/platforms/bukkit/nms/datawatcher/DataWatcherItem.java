// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.nms.datawatcher;

import java.lang.reflect.Field;
import me.neznamy.tab.shared.ProtocolVersion;

public class DataWatcherItem
{
    public DataWatcherObject type;
    public Object value;
    
    public DataWatcherItem(final DataWatcherObject type, final Object value) {
        this.type = type;
        this.value = value;
    }
    
    public static DataWatcherItem fromNMS(final Object nmsItem) throws Exception {
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 9) {
            final Object nmsObject = getValue(nmsItem, "a");
            final DataWatcherObject object = new DataWatcherObject((int)getValue(nmsObject, "a"), getValue(nmsObject, "b"));
            return new DataWatcherItem(object, getValue(nmsItem, "b"));
        }
        return new DataWatcherItem(new DataWatcherObject((int)getValue(nmsItem, "b"), getValue(nmsItem, "a")), getValue(nmsItem, "c"));
    }
    
    public static Object getValue(final Object obj, final String field) throws Exception {
        final Field f = obj.getClass().getDeclaredField(field);
        f.setAccessible(true);
        return f.get(obj);
    }
}
