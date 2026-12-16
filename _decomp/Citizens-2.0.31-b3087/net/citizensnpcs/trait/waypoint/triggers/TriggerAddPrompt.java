// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import com.google.common.base.Joiner;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationContext;
import net.citizensnpcs.trait.waypoint.WaypointEditor;
import org.bukkit.conversations.StringPrompt;

public class TriggerAddPrompt extends StringPrompt
{
    private final WaypointEditor editor;
    
    public TriggerAddPrompt(final WaypointEditor editor) {
        this.editor = editor;
    }
    
    public Prompt acceptInput(final ConversationContext context, String input) {
        input = input.toLowerCase().trim();
        if (input.equalsIgnoreCase("back")) {
            context.setSessionData((Object)"said", (Object)false);
            return (Prompt)context.getSessionData((Object)"previous");
        }
        final String[] split = input.split(" ");
        input = split[0];
        split[0] = null;
        final Prompt prompt = WaypointTriggerRegistry.getTriggerPromptFrom(input);
        final String extraInput = Joiner.on(' ').skipNulls().join((Object[])split);
        if (prompt == null) {
            Messaging.sendErrorTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.add.invalid-trigger", input);
            context.setSessionData((Object)"said", (Object)false);
            return (Prompt)this;
        }
        if (extraInput.length() > 0) {
            final WaypointTrigger returned = ((WaypointTriggerPrompt)prompt).createFromShortInput(context, extraInput);
            if (returned != null) {
                context.setSessionData((Object)"created-trigger", (Object)returned);
                context.setSessionData((Object)"said", (Object)false);
                return (Prompt)context.getSessionData((Object)"previous");
            }
        }
        return prompt;
    }
    
    public String getPromptText(final ConversationContext context) {
        if (context.getSessionData((Object)"said") == Boolean.TRUE) {
            return "";
        }
        context.setSessionData((Object)"said", (Object)true);
        context.setSessionData((Object)"return-to", context.getSessionData((Object)"previous"));
        Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.add.prompt", WaypointTriggerRegistry.describeValidTriggerNames());
        return "";
    }
}
