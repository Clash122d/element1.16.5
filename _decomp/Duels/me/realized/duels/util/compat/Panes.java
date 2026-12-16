// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.compat;

import java.util.HashMap;
import org.bukkit.Material;
import java.util.Map;

public final class Panes
{
    private static final Map<Short, String> DATA_TO_PANE;
    
    private Panes() {
    }
    
    public static Material from(final short data) {
        return Material.getMaterial((String)Panes.DATA_TO_PANE.get(data));
    }
    
    static {
        (DATA_TO_PANE = new HashMap<Short, String>()).put(0, "WHITE_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)1, "ORANGE_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)2, "MAGENTA_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)3, "LIGHT_BLUE_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)4, "YELLOW_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)5, "LIME_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)6, "PINK_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)7, "GRAY_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)8, "LIGHT_GRAY_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)9, "CYAN_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)10, "PURPLE_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)11, "BLUE_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)12, "BROWN_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)13, "GREEN_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)14, "RED_STAINED_GLASS_PANE");
        Panes.DATA_TO_PANE.put((Short)15, "BLACK_STAINED_GLASS_PANE");
    }
}
