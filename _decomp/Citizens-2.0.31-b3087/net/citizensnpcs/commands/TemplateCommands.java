// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands;

import net.citizensnpcs.api.CitizensAPI;
import java.io.IOException;
import net.citizensnpcs.api.command.Command;
import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.exception.CommandException;
import net.citizensnpcs.npc.Template;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.Citizens;
import net.citizensnpcs.api.command.Requirements;

@Requirements(selected = true, ownership = true)
public class TemplateCommands
{
    public TemplateCommands(final Citizens plugin) {
    }
    
    @Command(aliases = { "template", "tpl" }, usage = "apply [template name] (id id2...)", desc = "Applies a template to the selected NPC", modifiers = { "apply" }, min = 2, permission = "citizens.templates.apply")
    @Requirements
    public void apply(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final Template template = Template.byName(args.getString(1));
        if (template == null) {
            throw new CommandException("citizens.commands.template.missing");
        }
        int appliedCount = 0;
        if (args.argsLength() == 2) {
            if (npc == null) {
                throw new CommandException(Messaging.tr("citizens.commands.requirements.must-have-selected", new Object[0]));
            }
            template.apply(npc);
            ++appliedCount;
        }
        else {
            final String joined = args.getJoinedStrings(2, ',');
            final List<Integer> ids = Lists.newArrayList();
            for (final String id : Splitter.on(',').trimResults().split((CharSequence)joined)) {
                ids.add(Ints.tryParse(id));
            }
            final Iterable<NPC> transformed = Iterables.transform((Iterable)ids, id -> CitizensAPI.getNPCRegistry().getById(id));
            for (final NPC toApply : transformed) {
                template.apply(toApply);
                ++appliedCount;
            }
        }
        Messaging.sendTr(sender, "citizens.commands.template.applied", appliedCount);
    }
    
    @Command(aliases = { "template", "tpl" }, usage = "create [template name] (-k)", desc = "Creates a template from the selected NPC", modifiers = { "create" }, min = 2, max = 2, flags = "o", permission = "citizens.templates.create")
    public void create(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final String name = args.getString(1);
        if (Template.byName(name) != null) {
            throw new CommandException("citizens.commands.template.conflict");
        }
        try {
            Template.Builder.create(name).from(npc).override(!args.hasFlag('k')).buildAndSave();
            Messaging.sendTr(sender, "citizens.commands.template.created", new Object[0]);
        }
        catch (final IOException e) {
            Messaging.sendError(sender, "Invalid template filename");
        }
    }
    
    @Command(aliases = { "template", "tpl" }, usage = "delete [template name]", desc = "Deletes a template", modifiers = { "delete" }, min = 2, max = 2, permission = "citizens.templates.delete")
    public void delete(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final String name = args.getString(1);
        if (Template.byName(name) == null) {
            throw new CommandException("citizens.commands.template.missing");
        }
        Template.byName(name).delete();
        Messaging.sendTr(sender, "citizens.commands.template.delete.deleted", name);
    }
    
    @Command(aliases = { "template", "tpl" }, usage = "list", desc = "Lists available templates", modifiers = { "list" }, min = 1, max = 1, permission = "citizens.templates.list")
    public void list(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        Messaging.sendTr(sender, "citizens.commands.template.list.header", new Object[0]);
        for (final Template template : Template.getTemplates()) {
            Messaging.send(sender, "[[-]]    " + template.getName());
        }
    }
}
