// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.adapter.bukkit;

import net.md_5.bungee.api.chat.BaseComponent;
import com.sk89q.worldedit.util.formatting.text.Component;

public interface SpigotTextAdapter
{
    default BaseComponent[] toBungeeCord(final Component component) {
        return SpigotAdapter.toBungeeCord(component);
    }
}
