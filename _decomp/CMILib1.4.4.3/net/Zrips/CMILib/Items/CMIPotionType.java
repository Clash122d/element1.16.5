// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import java.util.HashMap;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;
import java.util.Map;

public class CMIPotionType
{
    private static final Map<String, PotionType> byName;
    
    public static PotionType get(final PotionEffectType type) {
        final PotionType by = PotionType.getByEffect(type);
        if (by != null) {
            return by;
        }
        return get(type.getName().replace(" ", "").replace("_", ""));
    }
    
    public static PotionType get(final String name) {
        if (name == null) {
            return null;
        }
        return CMIPotionType.byName.get(name);
    }
    
    static {
        byName = new HashMap<String, PotionType>();
        for (final PotionType one : PotionType.values()) {
            if (one != null) {
                CMIPotionType.byName.put(one.toString().replace(" ", "").replace("_", "").toLowerCase(), one);
            }
        }
    }
}
