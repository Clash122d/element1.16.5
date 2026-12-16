// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.event;

import org.bukkit.event.HandlerList;
import io.github.gonalez.znpcs.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class NPCInteractEvent extends Event
{
    private final Player player;
    private final ClickType clickType;
    private final NPC npc;
    private static final HandlerList handlerList;
    
    public NPCInteractEvent(final Player player, final ClickType clickType, final NPC npc) {
        this.player = player;
        this.clickType = clickType;
        this.npc = npc;
    }
    
    public NPCInteractEvent(final Player player, final String clickType, final NPC npc) {
        this(player, ClickType.forName(clickType), npc);
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public NPC getNpc() {
        return this.npc;
    }
    
    public boolean isRightClick() {
        return this.clickType == ClickType.RIGHT;
    }
    
    public boolean isLeftClick() {
        return this.clickType == ClickType.LEFT;
    }
    
    public HandlerList getHandlers() {
        return NPCInteractEvent.handlerList;
    }
    
    public static HandlerList getHandlerList() {
        return NPCInteractEvent.handlerList;
    }
    
    static {
        handlerList = new HandlerList();
    }
}
