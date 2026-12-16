// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy;

import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.entity.ArmorStand;
import java.util.List;

public class HeadsContainer
{
    private static final List<ArmorStand> heads;
    
    public static void add(final ArmorStand head) {
        HeadsContainer.heads.add(head);
    }
    
    public static void remove(final ArmorStand head) {
        HeadsContainer.heads.remove(head);
    }
    
    public static List<ArmorStand> getAll() {
        return new ArrayList<ArmorStand>(HeadsContainer.heads);
    }
    
    public static boolean contains(final ArmorStand head) {
        return HeadsContainer.heads.contains(head);
    }
    
    static {
        heads = new ArrayList<ArmorStand>();
    }
}
