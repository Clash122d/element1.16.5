// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import com.google.common.base.Joiner;
import net.citizensnpcs.util.Util;
import java.util.Collection;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.entity.Player;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationContext;
import com.google.common.collect.Lists;
import org.bukkit.Location;
import net.citizensnpcs.util.PlayerAnimation;
import java.util.List;
import org.bukkit.conversations.StringPrompt;

public class AnimationTriggerPrompt extends StringPrompt implements WaypointTriggerPrompt
{
    private final List<PlayerAnimation> animations;
    private Location at;
    
    public AnimationTriggerPrompt() {
        this.animations = Lists.newArrayList();
    }
    
    public Prompt acceptInput(final ConversationContext context, final String input) {
        if (input.equalsIgnoreCase("back")) {
            return (Prompt)context.getSessionData((Object)"previous");
        }
        if (input.startsWith("at ")) {
            try {
                this.at = CommandContext.parseLocation((context.getForWhom() instanceof Player) ? ((Player)context.getForWhom()).getLocation() : null, input.replaceFirst("at ", ""));
            }
            catch (final CommandException e) {
                Messaging.send((CommandSender)context.getForWhom(), e.getMessage());
            }
            return (Prompt)this;
        }
        if (input.equalsIgnoreCase("finish")) {
            context.setSessionData((Object)"created-trigger", (Object)new AnimationTrigger(this.animations, this.at));
            return (Prompt)context.getSessionData((Object)"return-to");
        }
        final PlayerAnimation animation = Util.matchEnum(PlayerAnimation.values(), input);
        if (animation == null) {
            Messaging.sendErrorTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.animation.invalid-animation", input, this.getValidAnimations());
        }
        this.animations.add(animation);
        Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.animation.added", input);
        return (Prompt)this;
    }
    
    public WaypointTrigger createFromShortInput(final ConversationContext context, final String input) {
        return null;
    }
    
    public String getPromptText(final ConversationContext context) {
        Messaging.sendTr((CommandSender)context.getForWhom(), "citizens.editors.waypoints.triggers.animation.prompt", this.getValidAnimations());
        return "";
    }
    
    private String getValidAnimations() {
        return Joiner.on(", ").join((Object[])PlayerAnimation.values());
    }
}
