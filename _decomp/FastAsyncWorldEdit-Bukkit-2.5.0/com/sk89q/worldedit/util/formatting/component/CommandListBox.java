// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.common.collect.Lists;
import java.util.List;

public class CommandListBox extends PaginationBox
{
    private final List<CommandEntry> commands;
    private final String helpCommand;
    private boolean hideHelp;
    
    public CommandListBox(final String title, final String pageCommand, final String helpCommand) {
        super(title, pageCommand);
        this.commands = Lists.newArrayList();
        this.helpCommand = helpCommand;
    }
    
    @Override
    public Component getComponent(final int number) {
        return this.commands.get(number).createComponent(this.hideHelp);
    }
    
    @Override
    public int getComponentsSize() {
        return this.commands.size();
    }
    
    public void appendCommand(final String alias, final Component description) {
        this.appendCommand(alias, description, null);
    }
    
    @Deprecated
    public void appendCommand(final String alias, final String description, final String insertion) {
        this.appendCommand(alias, TextComponent.of(description), insertion);
    }
    
    public void appendCommand(final String alias, final Component description, final String insertion) {
        this.commands.add(new CommandEntry(alias, description, insertion));
    }
    
    public boolean isHidingHelp() {
        return this.hideHelp;
    }
    
    public void setHidingHelp(final boolean hideHelp) {
        this.hideHelp = hideHelp;
    }
    
    private class CommandEntry
    {
        private final String alias;
        private final Component description;
        private final String insertion;
        
        CommandEntry(final String alias, final Component description, final String insertion) {
            this.alias = alias;
            this.description = description;
            this.insertion = insertion;
        }
        
        Component createComponent(final boolean hideHelp) {
            final TextComponentProducer line = new TextComponentProducer();
            if (!hideHelp) {
                line.append(SubtleFormat.wrap("? ").clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, CommandListBox.this.helpCommand + " " + this.insertion)).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, TextComponent.of("Additional Help"))));
            }
            final TextComponent command = TextComponent.of(this.alias, TextColor.GOLD);
            if (this.insertion == null) {
                line.append(command);
            }
            else {
                line.append(command.clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, this.insertion)).hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, TextComponent.of("Click to select"))));
            }
            return line.append(TextComponent.of(": ")).append(this.description).create();
        }
    }
}
