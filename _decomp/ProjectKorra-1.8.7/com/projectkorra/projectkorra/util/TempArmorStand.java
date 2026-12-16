// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.HashSet;
import java.util.Iterator;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import java.util.Set;

public class TempArmorStand
{
    public static Set<TempArmorStand> tempStands;
    public ArmorStand stand;
    
    public TempArmorStand(final Location loc) {
        (this.stand = (ArmorStand)loc.getWorld().spawn(loc, (Class)ArmorStand.class)).setMetadata("temparmorstand", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)0));
    }
    
    public static void removeAll() {
        for (final TempArmorStand temp : TempArmorStand.tempStands) {
            temp.getArmorStand().remove();
        }
        TempArmorStand.tempStands.clear();
    }
    
    public ArmorStand getArmorStand() {
        return this.stand;
    }
    
    static {
        TempArmorStand.tempStands = new HashSet<TempArmorStand>();
    }
}
