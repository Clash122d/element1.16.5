// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;

public interface WaypointTriggerPrompt extends Prompt
{
    public static final String CREATED_TRIGGER_KEY = "created-trigger";
    public static final String RETURN_PROMPT_KEY = "return-to";
    
    WaypointTrigger createFromShortInput(final ConversationContext p0, final String p1);
}
