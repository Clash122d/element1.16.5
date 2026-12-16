// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import com.google.common.base.Joiner;
import java.util.Collection;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationContext;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.conversations.StringPrompt;

public class ChatTriggerPrompt extends StringPrompt implements WaypointTriggerPrompt
{
    private final List<String> lines;
    private double radius;
    
    public ChatTriggerPrompt() {
        this.lines = Lists.newArrayList();
        this.radius = -1.0;
    }
    
    public Prompt acceptInput(final ConversationContext context, final String input) {
        if (input.equalsIgnoreCase("back")) {
            return (Prompt)context.getSessionData((Object)"previous");
        }
        if (input.startsWith("radius")) {
            try {
                this.radius = Double.parseDouble(input.split(" ")[1]);
                Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.chat.radius-set", this.radius);
            }
            catch (final NumberFormatException e) {
                Messaging.sendErrorTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.chat.invalid-radius", new Object[0]);
            }
            catch (final IndexOutOfBoundsException e2) {
                Messaging.sendErrorTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.chat.missing-radius", new Object[0]);
            }
            return (Prompt)this;
        }
        if (input.equalsIgnoreCase("finish")) {
            context.setSessionData((Object)"created-trigger", (Object)new ChatTrigger(this.radius, this.lines));
            return (Prompt)context.getSessionData((Object)"return-to");
        }
        this.lines.add(input);
        Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.chat.message-added", input);
        return (Prompt)this;
    }
    
    public WaypointTrigger createFromShortInput(final ConversationContext context, final String input) {
        return null;
    }
    
    public String getPromptText(final ConversationContext context) {
        if (context.getSessionData((Object)"said") == Boolean.TRUE) {
            Messaging.send((CommandSender)context.getForWhom(), "Current lines:<br>-   " + Joiner.on("<br>-   ").join((Iterable)this.lines));
        }
        else {
            Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.chat.prompt", new Object[0]);
        }
        return "";
    }
}
