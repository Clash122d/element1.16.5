// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.text;

import org.bukkit.entity.Player;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.util.Messaging;
import java.util.Arrays;
import com.google.common.base.Joiner;
import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.StringPrompt;

public class TextBasePrompt extends StringPrompt
{
    private final Text text;
    
    public TextBasePrompt(final Text text) {
        this.text = text;
    }
    
    public Prompt acceptInput(final ConversationContext context, final String original) {
        final String[] parts = ChatColor.stripColor(original.trim()).split(" ");
        final String input = parts[0];
        final CommandSender sender = (CommandSender)context.getForWhom();
        if (input.equalsIgnoreCase("add")) {
            this.text.add(Joiner.on(' ').join((Object[])Arrays.copyOfRange(parts, 1, parts.length)));
            return (Prompt)this;
        }
        if (input.equalsIgnoreCase("edit")) {
            if (parts.length < 2) {
                Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-index", "missing index");
            }
            else {
                final int index = Integer.parseInt(parts[1]);
                if (!this.text.hasIndex(index)) {
                    Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-index", index);
                }
                else {
                    this.text.edit(index, Joiner.on(' ').join((Object[])Arrays.copyOfRange(parts, 2, parts.length)));
                }
            }
        }
        else if (input.equalsIgnoreCase("remove")) {
            final int index = Integer.parseInt(parts[1]);
            if (!this.text.hasIndex(index)) {
                Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-index", new Object[0]);
            }
            else {
                this.text.remove(index);
            }
        }
        else if (input.equalsIgnoreCase("page")) {
            try {
                final int page = Integer.parseInt(parts[1]);
                if (!this.text.hasPage(page)) {
                    Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-page", new Object[0]);
                }
                context.setSessionData((Object)"page", (Object)page);
            }
            catch (final NumberFormatException e) {
                Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-page", new Object[0]);
            }
        }
        Messaging.send(sender, this.getPromptText(context));
        if (input.equalsIgnoreCase("delay")) {
            try {
                final int delay = Integer.parseInt(parts[1]);
                this.text.setDelay(delay);
                Messaging.sendTr(sender, "citizens.editors.text.delay-set", delay);
            }
            catch (final NumberFormatException e) {
                Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-delay", new Object[0]);
            }
            catch (final ArrayIndexOutOfBoundsException e2) {
                Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-delay", new Object[0]);
            }
        }
        else if (input.equalsIgnoreCase("random")) {
            this.text.toggleRandomTalker();
        }
        else if (original.trim().equalsIgnoreCase("realistic looking")) {
            this.text.toggleRealisticLooking();
        }
        else if (original.trim().equalsIgnoreCase("speech bubbles")) {
            this.text.toggleSpeechBubbles();
        }
        else if (input.equalsIgnoreCase("close") || original.trim().equalsIgnoreCase("talk close")) {
            this.text.toggleTalkClose();
        }
        else if (input.equalsIgnoreCase("range")) {
            try {
                final double range = Math.min(Math.max(0.0, Double.parseDouble(parts[1])), Settings.Setting.MAX_TEXT_RANGE.asDouble());
                this.text.setRange(range);
                Messaging.sendTr(sender, "citizens.editors.text.range-set", range);
            }
            catch (final NumberFormatException e) {
                Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-range", new Object[0]);
            }
            catch (final ArrayIndexOutOfBoundsException e2) {
                Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-range", new Object[0]);
            }
        }
        else {
            if (!input.equalsIgnoreCase("item")) {
                Messaging.sendErrorTr(sender, "citizens.editors.text.invalid-edit-type", new Object[0]);
                return (Prompt)this;
            }
            if (parts.length > 1) {
                this.text.setItemInHandPattern(parts[1]);
                Messaging.sendTr(sender, "citizens.editors.text.talk-item-set", parts[1]);
            }
            else {
                Messaging.sendErrorTr(sender, "citizens.editors.text.missing-item-set-pattern", new Object[0]);
            }
        }
        return (Prompt)this;
    }
    
    private String colorToggleableText(final boolean enabled) {
        return (enabled ? "<green>" : "<red>").toString();
    }
    
    public String getPromptText(final ConversationContext context) {
        Messaging.send((CommandSender)context.getForWhom(), Messaging.tr("citizens.editors.text.start-prompt", this.colorToggleableText(this.text.shouldTalkClose()), this.colorToggleableText(this.text.isRandomTalker()), this.colorToggleableText(this.text.useSpeechBubbles()), this.colorToggleableText(this.text.useRealisticLooking())));
        final int page = (int)((context.getSessionData((Object)"page") == null) ? 1 : context.getSessionData((Object)"page"));
        this.text.sendPage((CommandSender)context.getForWhom(), page);
        return "";
    }
}
