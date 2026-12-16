// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.adapter.bukkit;

import net.md_5.bungee.api.chat.BaseComponent;
import me.lucko.helper.text3.Component;

public interface SpigotTextAdapter
{
    default BaseComponent[] toBungeeCord(final Component component) {
        return SpigotAdapter.toBungeeCord(component);
    }
}
