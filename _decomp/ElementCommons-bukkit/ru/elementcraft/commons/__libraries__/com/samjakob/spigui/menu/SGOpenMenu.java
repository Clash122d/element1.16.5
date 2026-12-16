// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.samjakob.spigui.menu;

import org.bukkit.entity.Player;

public class SGOpenMenu
{
    private final SGMenu gui;
    private final Player player;
    
    public SGOpenMenu(final SGMenu gui, final Player player) {
        this.gui = gui;
        this.player = player;
    }
    
    public SGMenu getMenu() {
        return this.gui;
    }
    
    public Player getPlayer() {
        return this.player;
    }
}
