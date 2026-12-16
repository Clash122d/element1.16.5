// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.util.Util;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.StringPrompt;

public class DelayTriggerPrompt extends StringPrompt implements WaypointTriggerPrompt
{
    public Prompt acceptInput(final ConversationContext context, final String input) {
        final int delay = Math.max(0, Util.parseTicks(input));
        context.setSessionData((Object)"created-trigger", (Object)new DelayTrigger(delay));
        return (Prompt)context.getSessionData((Object)"return-to");
    }
    
    public WaypointTrigger createFromShortInput(final ConversationContext context, final String input) {
        return new DelayTrigger(Math.max(0, Util.parseTicks(input)));
    }
    
    public String getPromptText(final ConversationContext context) {
        Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.delay.prompt", new Object[0]);
        return "";
    }
}
