// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.progress;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.entity.Player;

public class ChatProgressTracker extends DefaultProgressTracker
{
    public ChatProgressTracker(final Player player) {
        super(player);
        this.setInterval(this.getDelay() / 50);
    }
    
    @Override
    public void sendTile(final Component title, final Component sub) {
        this.getPlayer().print(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(title)).append("\n")).append(sub)).build());
    }
}
