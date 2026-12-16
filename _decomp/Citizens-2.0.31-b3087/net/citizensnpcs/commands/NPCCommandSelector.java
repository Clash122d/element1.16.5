// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands;

import net.citizensnpcs.util.Util;
import com.google.common.collect.Lists;
import java.util.UUID;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.conversations.Conversation;
import org.bukkit.conversations.ConversationFactory;
import org.bukkit.conversations.Conversable;
import java.util.Iterator;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.api.command.exception.WrappedCommandException;
import net.citizensnpcs.api.command.exception.UnhandledCommandException;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.api.command.exception.ServerCommandException;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationContext;
import net.citizensnpcs.api.npc.NPC;
import java.util.List;
import org.bukkit.conversations.NumericPrompt;

public class NPCCommandSelector extends NumericPrompt
{
    private final Callback callback;
    private final List<NPC> choices;
    
    public NPCCommandSelector(final Callback callback, final List<NPC> possible) {
        this.callback = callback;
        this.choices = possible;
    }
    
    protected Prompt acceptValidatedInput(final ConversationContext context, final Number input) {
        boolean found = false;
        for (final NPC npc : this.choices) {
            if (input.intValue() == npc.getId()) {
                found = true;
                break;
            }
        }
        final CommandSender sender = (CommandSender)context.getForWhom();
        if (!found) {
            Messaging.sendErrorTr(sender, "citizens.conversations.selection.invalid-choice", input);
            return (Prompt)this;
        }
        final NPC toSelect = CitizensAPI.getNPCRegistry().getById(input.intValue());
        try {
            this.callback.run(toSelect);
        }
        catch (final ServerCommandException ex) {
            Messaging.sendTr(sender, "citizens.commands.requirements.must-be-ingame", new Object[0]);
        }
        catch (final CommandUsageException ex2) {
            Messaging.sendError(sender, ex2.getMessage());
            Messaging.sendError(sender, ex2.getUsage());
        }
        catch (final UnhandledCommandException ex3) {
            ex3.printStackTrace();
        }
        catch (final WrappedCommandException ex4) {
            ex4.getCause().printStackTrace();
        }
        catch (final CommandException ex5) {
            Messaging.sendError(sender, Messaging.tryTranslate(ex5.getMessage()));
        }
        catch (final NumberFormatException ex6) {
            Messaging.sendErrorTr(sender, "citizens.commands.invalid-number", new Object[0]);
        }
        return null;
    }
    
    public String getPromptText(final ConversationContext context) {
        String text = Messaging.tr("citizens.editors.selection.start-prompt", new Object[0]);
        for (final NPC npc : this.choices) {
            text = text + "<br>    - " + npc.getId();
        }
        Messaging.send((CommandSender)context.getForWhom(), text);
        return "";
    }
    
    public static void start(final Callback callback, final Conversable player, final List<NPC> possible) {
        final Conversation conversation = new ConversationFactory(CitizensAPI.getPlugin()).withLocalEcho(false).withEscapeSequence("exit").withModality(false).withFirstPrompt((Prompt)new NPCCommandSelector(callback, possible)).buildConversation(player);
        conversation.begin();
    }
    
    public static void startWithCallback(final Callback callback, final NPCRegistry npcRegistry, final CommandSender sender, final CommandContext args, final String raw) throws CommandException {
        try {
            final UUID uuid = UUID.fromString(raw);
            callback.run(npcRegistry.getByUniqueIdGlobal(uuid));
        }
        catch (final IllegalArgumentException ex2) {
            try {
                final int id = Integer.parseInt(raw);
                callback.run(npcRegistry.getById(id));
            }
            catch (final NumberFormatException ex) {
                final String name = args.getString(1);
                final List<NPC> possible = Lists.newArrayList();
                double range = -1.0;
                if (args.hasValueFlag("range")) {
                    range = Math.abs(args.getFlagDouble("range"));
                }
                for (final NPC test : npcRegistry) {
                    if (test.getName().equalsIgnoreCase(name)) {
                        if (range > 0.0 && test.isSpawned() && !Util.locationWithinRange(args.getSenderLocation(), test.getEntity().getLocation(), range)) {
                            continue;
                        }
                        possible.add(test);
                    }
                }
                if (possible.size() == 1) {
                    callback.run(possible.get(0));
                }
                else if (possible.size() > 1) {
                    start(callback, (Conversable)sender, possible);
                }
            }
        }
    }
    
    public interface Callback
    {
        void run(final NPC p0) throws CommandException;
    }
}
