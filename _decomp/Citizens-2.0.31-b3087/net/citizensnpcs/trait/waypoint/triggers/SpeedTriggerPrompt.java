// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.NumericPrompt;

public class SpeedTriggerPrompt extends NumericPrompt implements WaypointTriggerPrompt
{
    protected Prompt acceptValidatedInput(final ConversationContext context, final Number input) {
        final float speed = (float)Math.max(input.doubleValue(), 0.0);
        context.setSessionData((Object)"created-trigger", (Object)new SpeedTrigger(speed));
        return (Prompt)context.getSessionData((Object)"return-to");
    }
    
    public WaypointTrigger createFromShortInput(final ConversationContext context, final String input) {
        try {
            final float speed = (float)Math.max(Double.parseDouble(input), 0.0);
            return new SpeedTrigger(speed);
        }
        catch (final NumberFormatException ex) {
            return null;
        }
    }
    
    public String getPromptText(final ConversationContext context) {
        Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.speed.prompt", new Object[0]);
        return "";
    }
}
