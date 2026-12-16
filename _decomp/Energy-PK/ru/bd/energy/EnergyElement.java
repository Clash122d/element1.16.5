// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy;

import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.Element;

public class EnergyElement
{
    public static final Element ENERGY;
    
    static {
        ENERGY = new Element("Energy", (Element.ElementType)null, (Plugin)ProjectKorra.plugin);
    }
}
