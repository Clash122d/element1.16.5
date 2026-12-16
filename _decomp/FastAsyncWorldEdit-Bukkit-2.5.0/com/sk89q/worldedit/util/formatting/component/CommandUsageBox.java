// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import org.enginehub.piston.config.ColorConfig;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.internal.command.CommandUtil;
import com.google.common.collect.Iterables;
import org.enginehub.piston.util.HelpGenerator;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.Command;
import java.util.List;

public class CommandUsageBox extends TextComponentProducer
{
    public CommandUsageBox(final List<Command> commands, final String commandString, final String helpRootCommand) throws InvalidComponentException {
        this(commands, commandString, helpRootCommand, null);
    }
    
    public CommandUsageBox(final List<Command> commands, final String commandString, final String helpRootCommand, @Nullable final CommandParameters parameters) throws InvalidComponentException {
        Preconditions.checkNotNull((Object)commands);
        Preconditions.checkNotNull((Object)commandString);
        Preconditions.checkNotNull((Object)helpRootCommand);
        this.attachCommandUsage(commands, commandString, helpRootCommand);
    }
    
    private void attachCommandUsage(final List<Command> commands, final String commandString, final String helpRootCommand) {
        final TextComponentProducer boxContent = new TextComponentProducer().append(HelpGenerator.create(commands).getFullHelp());
        if (CommandUtil.getSubCommands((Command)Iterables.getLast((Iterable)commands)).size() > 0) {
            boxContent.append(TextComponent.newline()).append(ColorConfig.helpText().wrap(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder("> ")).append(ColorConfig.mainText().wrap(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder("List Subcommands")).decoration(TextDecoration.ITALIC, true)).clickEvent(ClickEvent.runCommand(helpRootCommand + " -s " + commandString))).hoverEvent(HoverEvent.showText(TextComponent.of("List all subcommands of this command")))).build()))).build()));
        }
        final MessageBox box = new MessageBox("Help for " + commandString, boxContent);
        this.append(box.create());
    }
}
