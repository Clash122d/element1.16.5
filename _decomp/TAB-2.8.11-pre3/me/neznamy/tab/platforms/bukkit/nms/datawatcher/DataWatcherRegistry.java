// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.nms.datawatcher;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.platforms.bukkit.nms.NMSStorage;

public class DataWatcherRegistry
{
    public Object Byte;
    public Object Integer;
    public Object Float;
    public Object String;
    public Object Optional_IChatBaseComponent;
    public Object Boolean;
    
    public DataWatcherRegistry(final NMSStorage nms) throws Exception {
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 9) {
            final Map<String, Object> fields = this.getStaticFields(nms.DataWatcherRegistry);
            this.Byte = fields.get("a");
            this.Integer = fields.get("b");
            this.Float = fields.get("c");
            this.String = fields.get("d");
            if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 13) {
                this.Optional_IChatBaseComponent = fields.get("f");
                this.Boolean = fields.get("i");
            }
            else {
                this.Boolean = fields.get("h");
            }
        }
        else {
            this.Byte = 0;
            this.Integer = 2;
            this.Float = 3;
            this.String = 4;
        }
    }
    
    private Map<String, Object> getStaticFields(final Class<?> clazz) {
        final Map<String, Object> fields = new HashMap<String, Object>();
        if (clazz == null) {
            return fields;
        }
        for (final Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            if (Modifier.isStatic(field.getModifiers())) {
                try {
                    fields.put(field.getName(), field.get(null));
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return fields;
    }
}
