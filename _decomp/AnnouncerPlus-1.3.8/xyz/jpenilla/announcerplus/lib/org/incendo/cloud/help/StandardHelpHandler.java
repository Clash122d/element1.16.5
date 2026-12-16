// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help;

import java.util.function.Predicate;
import java.util.Iterator;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.MultipleCommandResult;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.VerboseCommandResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import java.util.List;
import java.util.Collections;
import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.CommandEntry;
import java.util.HashSet;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import java.util.LinkedList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandInputTokenizer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.IndexCommandResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.HelpQueryResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class StandardHelpHandler<C> implements HelpHandler<C>
{
    private final CommandManager<C> commandManager;
    private final CommandPredicate<C> commandFilter;
    
    public StandardHelpHandler(final CommandManager<C> commandManager, final CommandPredicate<C> commandPredicate) {
        this.commandManager = commandManager;
        this.commandFilter = commandPredicate;
    }
    
    @Override
    public HelpQueryResult<C> query(final HelpQuery<C> query) {
        final List<CommandEntry<C>> commands = this.commands(query.sender());
        if (query.query().replace(" ", "").isEmpty()) {
            return IndexCommandResult.of(query, commands);
        }
        final List<String> queryFragments = new CommandInputTokenizer(query.query()).tokenize();
        final String rootFragment = queryFragments.get(0);
        final List<Command<C>> availableCommands = new LinkedList<Command<C>>();
        final Set<String> availableCommandLabels = new HashSet<String>();
        boolean exactMatch = false;
        final Iterator<CommandEntry<C>> iterator = commands.iterator();
        CommandEntry<C> entry = null;
        Command<C> command = null;
        while (iterator.hasNext()) {
            entry = iterator.next();
            command = entry.command();
            final CommandComponent<C> component = command.rootComponent();
            for (final String alias : component.aliases()) {
                if (alias.toLowerCase(Locale.ENGLISH).startsWith(rootFragment.toLowerCase(Locale.ENGLISH))) {
                    availableCommands.add(command);
                    availableCommandLabels.add(component.name());
                    break;
                }
            }
            for (final String alias : component.aliases()) {
                if (alias.equalsIgnoreCase(rootFragment)) {
                    exactMatch = true;
                    break;
                }
            }
            if (rootFragment.equalsIgnoreCase(component.name())) {
                availableCommandLabels.clear();
                availableCommands.clear();
                availableCommandLabels.add(component.name());
                availableCommands.add(command);
                break;
            }
        }
        if (availableCommands.isEmpty()) {
            return IndexCommandResult.of(query, Collections.emptyList());
        }
        if (!exactMatch || availableCommandLabels.size() > 1) {
            return IndexCommandResult.of(query, (List<CommandEntry<C>>)availableCommands.stream().map(command -> CommandEntry.of((Command<Object>)command, this.commandManager.commandSyntaxFormatter().apply(query.sender(), command.components(), null))).sorted().filter(entry -> this.commandManager.testPermission(query.sender(), entry.command().commandPermission()).allowed()).collect((Collector<? super Object, ?, List<CommandEntry<C>>>)Collectors.toList()));
        }
        final CommandNode<C> node = this.commandManager.commandTree().getNamedNode(availableCommandLabels.iterator().next());
        final List<CommandComponent<C>> traversedNodes = new LinkedList<CommandComponent<C>>();
        CommandNode<C> head = node;
        int index = 0;
    Label_0455:
        while (head != null && this.isNodeVisible(head)) {
            ++index;
            traversedNodes.add(head.component());
            if (head.component() != null && head.command() != null && (head.isLeaf() || index == queryFragments.size()) && this.commandManager.testPermission(query.sender(), head.command().commandPermission()).allowed()) {
                return VerboseCommandResult.of(query, (CommandEntry<C>)CommandEntry.of((Command<C>)head.command(), this.commandManager.commandSyntaxFormatter().apply(query.sender(), head.command().components(), null)));
            }
            if (head.children().size() != 1) {
                if (index < queryFragments.size()) {
                    CommandNode<C> potentialVariable = null;
                    for (final CommandNode<C> child : head.children()) {
                        if (child.component() == null || child.component().type() != CommandComponent.ComponentType.LITERAL) {
                            if (child.component() == null) {
                                continue;
                            }
                            potentialVariable = child;
                        }
                        else {
                            for (final String childAlias : child.component().aliases()) {
                                if (childAlias.equalsIgnoreCase(queryFragments.get(index))) {
                                    head = child;
                                    continue Label_0455;
                                }
                            }
                        }
                    }
                    if (potentialVariable != null) {
                        head = potentialVariable;
                        continue;
                    }
                }
                final String currentDescription = this.commandManager.commandSyntaxFormatter().apply(query.sender(), traversedNodes, null);
                final List<String> childSuggestions = new LinkedList<String>();
                for (final CommandNode<C> child2 : head.children()) {
                    if (!this.isNodeVisible(child2)) {
                        continue;
                    }
                    final List<CommandComponent<C>> traversedNodesSub = new LinkedList<CommandComponent<C>>(traversedNodes);
                    if (child2.component() != null && child2.command() != null && !this.commandManager.testPermission(query.sender(), child2.command().commandPermission()).allowed()) {
                        continue;
                    }
                    traversedNodesSub.add(child2.component());
                    childSuggestions.add(this.commandManager.commandSyntaxFormatter().apply(query.sender(), traversedNodesSub, child2));
                }
                return MultipleCommandResult.of(query, currentDescription, childSuggestions);
            }
            head = head.children().get(0);
        }
        return IndexCommandResult.of(query, Collections.emptyList());
    }
    
    protected List<CommandEntry<C>> commands(final C sender) {
        return this.commandManager.commands().stream().filter(this.commandFilter).filter(command -> this.commandManager.testPermission((C)sender, command.commandPermission()).allowed()).map(command -> CommandEntry.of((Command<Object>)command, this.commandManager.commandSyntaxFormatter().apply((C)sender, command.components(), null))).sorted().collect((Collector<? super Object, ?, List<CommandEntry<C>>>)Collectors.toList());
    }
    
    protected boolean isNodeVisible(final CommandNode<C> node) {
        final CommandComponent<C> component = node.component();
        if (component != null) {
            final Command<C> owningCommand = node.command();
            if (owningCommand != null && this.commandFilter.test(owningCommand)) {
                return true;
            }
        }
        for (final CommandNode<C> childNode : node.children()) {
            if (this.isNodeVisible(childNode)) {
                return true;
            }
        }
        return false;
    }
}
