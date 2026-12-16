// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.ChatMessageType;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.ImageFrame;
import org.bukkit.entity.Player;

public class ImageMapProcessingActionBarTask implements Runnable
{
    private final Player player;
    private final Scheduler.ScheduledTask task;
    private final String messageTemplate;
    private int tick;
    
    public ImageMapProcessingActionBarTask(final Player player, final String imageMapName, final int imageMapWidth, final int imageMapHeight) {
        this.player = player;
        this.tick = 0;
        this.messageTemplate = ImageFrame.messageImageMapProcessingActionBar.replace("{Name}", imageMapName).replace("{Width}", imageMapWidth + "").replace("{Height}", imageMapHeight + "");
        this.task = Scheduler.runTaskTimerAsynchronously((Plugin)ImageFrame.plugin, this, 0L, 10L);
    }
    
    @Override
    public void run() {
        final int dots = this.tick++ % 4;
        final StringBuilder dotString = new StringBuilder();
        for (int i = 0; i < dots; ++i) {
            dotString.append(".");
        }
        final String message = this.messageTemplate.replace("{Dots}", dotString.toString());
        this.player.spigot().sendMessage(ChatMessageType.ACTION_BAR, (BaseComponent)new TextComponent(message));
    }
    
    public boolean isCompleted() {
        return this.task.isCancelled();
    }
    
    public void complete(final String message) {
        if (!this.isCompleted()) {
            this.task.cancel();
            this.player.spigot().sendMessage(ChatMessageType.ACTION_BAR, (BaseComponent)new TextComponent(message));
        }
    }
}
