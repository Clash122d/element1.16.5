// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.elements;

import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.Element;

public class SpiritElement
{
    public static final Element SPIRIT;
    public static final Element LIGHT_SPIRIT;
    public static final Element DARK_SPIRIT;
    
    static {
        SPIRIT = new Element("Spirit", (Element.ElementType)null, (Plugin)ProjectKorra.plugin);
        LIGHT_SPIRIT = new Element("LightSpirit", (Element.ElementType)null, (Plugin)ProjectKorra.plugin);
        DARK_SPIRIT = new Element("DarkSpirit", (Element.ElementType)null, (Plugin)ProjectKorra.plugin);
    }
}
