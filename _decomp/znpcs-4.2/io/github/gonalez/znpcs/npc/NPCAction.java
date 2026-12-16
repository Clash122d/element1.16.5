// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import io.github.gonalez.znpcs.ServersNPC;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import com.google.common.base.MoreObjects;
import io.github.gonalez.znpcs.utility.Utils;
import io.github.gonalez.znpcs.user.ZUser;
import io.github.gonalez.znpcs.npc.event.ClickType;

public class NPCAction
{
    private final ActionType actionType;
    private final ClickType clickType;
    private final String action;
    private int delay;
    
    public NPCAction(final ActionType actionType, final ClickType clickType, final String action, final int delay) {
        this.actionType = actionType;
        this.clickType = clickType;
        this.action = action;
        this.delay = delay;
    }
    
    public NPCAction(final String actionType, final String action) {
        this(ActionType.valueOf(actionType), ClickType.DEFAULT, action, 0);
    }
    
    public ActionType getActionType() {
        return this.actionType;
    }
    
    public ClickType getClickType() {
        return this.clickType;
    }
    
    public String getAction() {
        return this.action;
    }
    
    public int getDelay() {
        return this.delay;
    }
    
    public void setDelay(final int delay) {
        this.delay = delay;
    }
    
    public long getFixedDelay() {
        return 1000000000L * this.delay;
    }
    
    public void run(final ZUser user, final String action) {
        this.actionType.run(user, Utils.PLACEHOLDER_SUPPORT ? Utils.getWithPlaceholders(action, user.toPlayer()) : action);
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("actionType", (Object)this.actionType).add("clickType", (Object)this.clickType).add("action", (Object)this.action).add("delay", this.delay).toString();
    }
    
    enum ActionType permits NPCAction$ActionType$1, NPCAction$ActionType$2, NPCAction$ActionType$3, NPCAction$ActionType$4, NPCAction$ActionType$5
    {
        CMD {
            @Override
            public void run(final ZUser user, final String actionValue) {
                user.toPlayer().performCommand(actionValue);
            }
        }, 
        CONSOLE {
            @Override
            public void run(final ZUser user, final String actionValue) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), actionValue);
            }
        }, 
        CHAT {
            @Override
            public void run(final ZUser user, final String actionValue) {
                user.toPlayer().chat(actionValue);
            }
        }, 
        MESSAGE {
            @Override
            public void run(final ZUser user, final String actionValue) {
                user.toPlayer().sendMessage(ChatColor.translateAlternateColorCodes('&', actionValue));
            }
        }, 
        SERVER {
            @Override
            public void run(final ZUser user, final String actionValue) {
                ServersNPC.BUNGEE_UTILS.sendPlayerToServer(user.toPlayer(), actionValue);
            }
        };
        
        public abstract void run(final ZUser p0, final String p1);
    }
}
