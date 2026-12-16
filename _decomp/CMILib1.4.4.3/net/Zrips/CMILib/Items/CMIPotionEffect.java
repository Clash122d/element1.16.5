// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import net.Zrips.CMILib.FileHandler.ConfigReader;
import java.util.Arrays;
import net.Zrips.CMILib.Container.CMIText;
import java.util.ArrayList;
import net.Zrips.CMILib.CMILib;
import java.util.Iterator;
import org.bukkit.potion.PotionEffectType;
import java.util.Map;
import java.util.List;
import java.util.HashMap;

public class CMIPotionEffect
{
    private static HashMap<String, List<String>> potyionEffectList;
    private static final Map<Integer, PotionEffectType> byId;
    private static final Map<String, PotionEffectType> byName;
    
    public static void saveEnchants() {
        for (final PotionEffectType one : PotionEffectType.values()) {
            if (one != null) {
                CMIPotionEffect.byId.put(one.getId(), one);
                CMIPotionEffect.byName.put(one.getName(), one);
            }
        }
    }
    
    public static PotionEffectType getById(final int id) {
        return CMIPotionEffect.byId.get(id);
    }
    
    public static PotionEffectType get(final String nameId) {
        PotionEffectType enchant = getByName(nameId);
        if (enchant == null) {
            try {
                enchant = getById(Integer.parseInt(nameId));
            }
            catch (final Exception ex) {}
        }
        return enchant;
    }
    
    public static PotionEffectType getByName(String name) {
        name = name.replace("_", "");
    Label_0110:
        for (final Map.Entry<String, List<String>> oneEntry : CMIPotionEffect.potyionEffectList.entrySet()) {
            for (final String oneVar : oneEntry.getValue()) {
                if (oneVar.replace("_", "").equalsIgnoreCase(name)) {
                    name = oneEntry.getKey();
                    break Label_0110;
                }
            }
        }
        name = name.replace("_", "");
        for (final PotionEffectType one : PotionEffectType.values()) {
            if (one != null) {
                if (one.getName() != null) {
                    if (one.getName().replace("_", "").equalsIgnoreCase(name)) {
                        return one;
                    }
                    if (one.toString().replace("_", "").equalsIgnoreCase(name)) {
                        return one;
                    }
                }
            }
        }
        return null;
    }
    
    public static PotionEffectType[] values() {
        return CMIPotionEffect.byId.values().toArray(new PotionEffectType[CMIPotionEffect.byId.size()]);
    }
    
    public static String getName(final PotionEffectType enchant) {
        if (enchant == null || enchant.getName() == null) {
            return null;
        }
        for (final Map.Entry<String, List<String>> oneEntry : CMIPotionEffect.potyionEffectList.entrySet()) {
            if (oneEntry.getKey().replace("_", "").equalsIgnoreCase(enchant.getName().replace("_", "")) && !oneEntry.getValue().isEmpty()) {
                return oneEntry.getValue().get(0);
            }
        }
        return enchant.getName();
    }
    
    public static void initialize() {
        final ConfigReader locale = CMILib.getInstance().getConfigManager().getLocaleConfig();
        final PotionEffectType[] values;
        final PotionEffectType[] enchants = values = PotionEffectType.values();
        for (final PotionEffectType one : values) {
            if (one != null) {
                final String name = one.getName();
                if (name != null) {
                    List<String> ls = CMIPotionEffect.potyionEffectList.get(name.toLowerCase());
                    if (ls == null) {
                        ls = new ArrayList<String>();
                    }
                    final List<String> l = locale.get("info.PotionEffectAliases." + name.toLowerCase(), Arrays.asList(CMIText.firstToUpperCase(name)));
                    for (final String oneL : l) {
                        if (!ls.contains(oneL.replace(" ", "_"))) {
                            ls.add(oneL.replace(" ", "_"));
                        }
                    }
                    CMIPotionEffect.potyionEffectList.put(name.toLowerCase(), ls);
                }
            }
        }
        saveEnchants();
    }
    
    static {
        CMIPotionEffect.potyionEffectList = new HashMap<String, List<String>>();
        byId = new HashMap<Integer, PotionEffectType>();
        byName = new HashMap<String, PotionEffectType>();
    }
}
