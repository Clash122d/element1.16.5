// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.v2;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.core.base.EditableHologramLine;
import com.gmail.filoghost.holographicdisplays.api.line.HologramLine;

interface V2HologramLine extends HologramLine, EditableHologramLine
{
    V2Hologram getParent();
    
    default void removeLine() {
        this.getParent().getLines().remove(this);
    }
    
    default Plugin getCreatorPlugin() {
        return this.getParent().getCreatorPlugin();
    }
}
