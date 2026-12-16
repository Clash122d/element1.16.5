// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import org.bukkit.TreeType;

public enum CMITreeType
{
    ACACIA(new String[0]), 
    AZALEA(new String[0]), 
    BIG_TREE(new String[] { "Large oak", "bigoak", "big" }), 
    BIRCH(new String[] { "white", "whitebark" }), 
    BROWN_MUSHROOM(new String[] { "browngiantmushroom" }), 
    CHORUS_PLANT(new String[] { "chorus" }), 
    COCOA_TREE(new String[] { "Cocoa" }), 
    CRIMSON_FUNGUS(new String[0]), 
    CHERRY(new String[0]), 
    DARK_OAK(new String[0]), 
    JUNGLE(new String[0]), 
    JUNGLE_BUSH(new String[] { "jungleshrub" }), 
    MEGA_REDWOOD(new String[] { "Large spruce" }), 
    RED_MUSHROOM(new String[] { "redgiantmushroom" }), 
    REDWOOD(new String[] { "Spruce", "sequoia", "sequoioideae" }), 
    SMALL_JUNGLE(new String[0]), 
    SWAMP(new String[] { "swamptree" }), 
    TALL_BIRCH(new String[0]), 
    TALL_REDWOOD(new String[] { "Tall spruce", "bigspruce", "tallsequoia", "tallsequoioideae" }), 
    TALL_MANGROVE(new String[0]), 
    TREE(new String[] { "Oak", "regular" }), 
    WARPED_FUNGUS(new String[0]), 
    MANGROVE(new String[0]);
    
    private String name;
    private String[] identifiers;
    private TreeType type;
    static HashMap<String, CMITreeType> map;
    
    private CMITreeType(final String[] identifiers) {
        this.type = null;
        this.name = CMIText.firstToUpperCase(this.toString());
        this.identifiers = identifiers;
        for (final TreeType one : TreeType.values()) {
            if (one.name().equalsIgnoreCase(this.toString())) {
                this.type = one;
                break;
            }
        }
    }
    
    public static CMITreeType getType(String name) {
        name = name.replace(" ", "").replace("_", "").toLowerCase();
        final CMITreeType got = CMITreeType.map.get(name);
        if (got != null) {
            return got;
        }
        for (final Map.Entry<String, CMITreeType> one : CMITreeType.map.entrySet()) {
            if (one.getKey().startsWith(name) || one.getKey().contains(name)) {
                return one.getValue();
            }
        }
        return null;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String[] getIdentifiers() {
        return this.identifiers;
    }
    
    public TreeType getType() {
        return this.type;
    }
    
    static {
        CMITreeType.map = new HashMap<String, CMITreeType>();
        for (final CMITreeType one : values()) {
            CMITreeType.map.put(one.getName().replace(" ", "").toLowerCase(), one);
            if (one.getIdentifiers() != null) {
                for (final String oneE : one.getIdentifiers()) {
                    CMITreeType.map.put(oneE.replace(" ", "").toLowerCase(), one);
                }
            }
        }
    }
}
