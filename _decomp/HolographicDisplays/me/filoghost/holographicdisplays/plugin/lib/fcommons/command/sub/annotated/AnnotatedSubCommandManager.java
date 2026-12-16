// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.annotated;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommand;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.util.Iterator;
import java.lang.reflect.Method;
import java.lang.annotation.Annotation;
import java.util.TreeSet;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandProperties;
import java.util.function.Function;
import java.util.Comparator;
import java.util.SortedSet;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandManager;

public class AnnotatedSubCommandManager extends SubCommandManager
{
    private final SortedSet<AnnotatedSubCommand> subCommands;
    
    public AnnotatedSubCommandManager() {
        this.subCommands = new TreeSet<AnnotatedSubCommand>(Comparator.comparing((Function<? super Object, ? extends Comparable>)AnnotatedSubCommand::getDisplayPriority).reversed().thenComparing((Function<? super Object, ?>)CommandProperties::getName, (Comparator<? super Object>)String.CASE_INSENSITIVE_ORDER));
        this.scanMethodsSubCommands(this.getClass());
    }
    
    private void scanMethodsSubCommands(final Class<?> classToScan) {
        for (final Method method : classToScan.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Name.class)) {
                final AnnotatedSubCommand subCommand = new AnnotatedMethodSubCommand(this, method);
                this.registerSubCommand(subCommand);
            }
        }
    }
    
    @Override
    protected final AnnotatedSubCommand getSubCommandByName(final String name) {
        for (final AnnotatedSubCommand subCommand : this.subCommands) {
            if (subCommand.getName().equalsIgnoreCase(name)) {
                return subCommand;
            }
        }
        return null;
    }
    
    @Override
    protected final Iterable<AnnotatedSubCommand> getSubCommands() {
        return this.subCommands;
    }
    
    protected final void registerSubCommand(final AnnotatedSubCommand subCommand) {
        Preconditions.notNull(subCommand, "subCommand");
        subCommand.validate();
        Preconditions.checkState(this.getSubCommandByName(subCommand.getName()) == null, "subCommand with same name already registered");
        if (subCommand.getPermission() == null) {
            subCommand.setPermission(this.getDefaultSubCommandPermission(subCommand));
        }
        this.subCommands.add(subCommand);
    }
    
    protected String getDefaultSubCommandPermission(final AnnotatedSubCommand subCommand) {
        return null;
    }
}
