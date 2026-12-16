// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.core.base.EditableHologramLine;
import me.filoghost.holographicdisplays.api.hologram.line.HologramLine;

interface APIHologramLine extends HologramLine, EditableHologramLine
{
    void setChanged();
    
    Plugin getCreatorPlugin();
}
