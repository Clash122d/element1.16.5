// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import org.bukkit.World;
import org.bukkit.Location;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import com.google.common.collect.Iterables;
import com.google.common.base.Splitter;
import org.bukkit.entity.Player;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationContext;
import java.util.regex.Pattern;
import org.bukkit.conversations.RegexPrompt;

public class TeleportTriggerPrompt extends RegexPrompt implements WaypointTriggerPrompt
{
    private static final Pattern PATTERN;
    
    public TeleportTriggerPrompt() {
        super(TeleportTriggerPrompt.PATTERN);
    }
    
    protected Prompt acceptValidatedInput(final ConversationContext context, String input) {
        input = input.trim();
        if (input.equalsIgnoreCase("back")) {
            return (Prompt)context.getSessionData((Object)"previous");
        }
        if (input.equalsIgnoreCase("here")) {
            final Player player = (Player)context.getForWhom();
            context.setSessionData((Object)"created-trigger", (Object)new TeleportTrigger(player.getLocation()));
            return (Prompt)context.getSessionData((Object)"return-to");
        }
        final String[] parts = (String[])Iterables.toArray(Splitter.on(':').omitEmptyStrings().split((CharSequence)input), (Class)String.class);
        final String worldName = parts[0];
        final World world = Bukkit.getWorld(worldName);
        if (world == null) {
            Messaging.sendErrorTr((CommandSender)context.getForWhom(), "citizens.commands.errors.missing-world", new Object[0]);
            return (Prompt)this;
        }
        final int x = Integer.parseInt(parts[1]);
        final int y = Integer.parseInt(parts[2]);
        final int z = Integer.parseInt(parts[3]);
        context.setSessionData((Object)"created-trigger", (Object)new Location(world, (double)x, (double)y, (double)z));
        return (Prompt)context.getSessionData((Object)"return-to");
    }
    
    public WaypointTrigger createFromShortInput(final ConversationContext context, final String input) {
        return null;
    }
    
    public String getPromptText(final ConversationContext context) {
        Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.teleport.prompt", new Object[0]);
        return "";
    }
    
    static {
        PATTERN = Pattern.compile("here|back|[\\p{L}]+?:[0-9]+?:[0-9]+?:[0-9]+?", 66);
    }
}
