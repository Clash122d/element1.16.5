// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementjmx;

import org.bukkit.Bukkit;

public class Online implements OnlineMBean
{
    @Override
    public int getOnline() {
        return Bukkit.getOnlinePlayers().size();
    }
}
