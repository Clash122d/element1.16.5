// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import org.bukkit.conversations.ConversationAbandonedEvent;
import org.bukkit.conversations.Conversable;
import org.bukkit.conversations.ConversationFactory;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.conversations.Conversation;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import java.util.List;
import net.citizensnpcs.trait.waypoint.Waypoint;
import com.google.common.primitives.Ints;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationContext;
import net.citizensnpcs.trait.waypoint.WaypointEditor;
import org.bukkit.conversations.StringPrompt;

public class TriggerEditPrompt extends StringPrompt
{
    private final WaypointEditor editor;
    
    public TriggerEditPrompt(final WaypointEditor editor) {
        this.editor = editor;
    }
    
    public Prompt acceptInput(final ConversationContext context, String input) {
        input = input.toLowerCase().trim();
        if (input.startsWith("remove_trigger")) {
            final Waypoint waypoint = this.editor.getCurrentWaypoint();
            final List<WaypointTrigger> triggers = waypoint.getTriggers();
            final int idx = Ints.tryParse(input.replaceFirst("remove_trigger\\s*", ""));
            if (idx < triggers.size()) {
                triggers.remove(idx);
            }
            return (Prompt)this;
        }
        if (input.contains("add")) {
            context.setSessionData((Object)"said", (Object)false);
            return (Prompt)new TriggerAddPrompt(this.editor);
        }
        return (Prompt)this;
    }
    
    public String getPromptText(final ConversationContext context) {
        final WaypointTrigger returned = (WaypointTrigger)context.getSessionData((Object)"created-trigger");
        if (returned != null) {
            if (this.editor.getCurrentWaypoint() != null) {
                this.editor.getCurrentWaypoint().addTrigger(returned);
                Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.add.added", returned.description());
            }
            else {
                Messaging.sendErrorTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.main.missing-waypoint", new Object[0]);
            }
            context.setSessionData((Object)"created-trigger", (Object)null);
        }
        context.setSessionData((Object)"said", (Object)false);
        context.setSessionData((Object)"previous", (Object)this);
        Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.main.prompt", new Object[0]);
        if (this.editor.getCurrentWaypoint() != null) {
            this.editor.getCurrentWaypoint().describeTriggers((CommandSender)context.getForWhom());
        }
        return "";
    }
    
    public static Conversation start(final Player player, final WaypointEditor editor) {
        final Conversation conversation = new ConversationFactory(CitizensAPI.getPlugin()).withLocalEcho(false).addConversationAbandonedListener(event -> Messaging.sendTr((CommandSender)event.getContext().getForWhom(), "citizens.editors.waypoints.triggers.main.exit", new Object[0])).withEscapeSequence("exit").withEscapeSequence("triggers").withEscapeSequence("/npc path").withModality(false).withFirstPrompt((Prompt)new TriggerEditPrompt(editor)).buildConversation((Conversable)player);
        conversation.begin();
        return conversation;
    }
}
