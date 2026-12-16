// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import com.google.common.collect.UnmodifiableIterator;
import java.util.stream.IntStream;
import com.google.common.base.Preconditions;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.part.CommandPart;
import org.enginehub.piston.Command;
import org.enginehub.piston.part.SubCommandPart;
import com.google.common.collect.ImmutableTable;
import org.enginehub.piston.part.CommandFlag;
import com.google.common.collect.ImmutableMap;
import org.enginehub.piston.part.ArgAcceptingCommandPart;
import org.enginehub.piston.part.ArgConsumingCommandPart;
import com.google.common.collect.ImmutableList;

class CommandInfo
{
    final ImmutableList<ArgConsumingCommandPart> arguments;
    final ImmutableList<ArgAcceptingCommandPart> defaultProvided;
    final ImmutableMap<Character, CommandFlag> flags;
    final ImmutableTable<SubCommandPart, String, Command> subCommandTable;
    final int requiredParts;
    
    static CommandInfo from(final Command command) {
        final ImmutableList.Builder<ArgConsumingCommandPart> arguments = (ImmutableList.Builder<ArgConsumingCommandPart>)ImmutableList.builder();
        final ImmutableList.Builder<ArgAcceptingCommandPart> defaultProvided = (ImmutableList.Builder<ArgAcceptingCommandPart>)ImmutableList.builder();
        final ImmutableMap.Builder<Character, CommandFlag> flags = (ImmutableMap.Builder<Character, CommandFlag>)ImmutableMap.builder();
        final ImmutableTable.Builder<SubCommandPart, String, Command> subCommandTable = (ImmutableTable.Builder<SubCommandPart, String, Command>)ImmutableTable.builder();
        boolean seenRequiredSubCommand = false;
        boolean seenOptionalArg = false;
        boolean middleOptionalArg = false;
        final ImmutableList<CommandPart> parts = command.getParts();
        int requiredParts = 0;
        for (int i = 0; i < parts.size(); ++i) {
            final CommandPart part = (CommandPart)parts.get(i);
            if (part instanceof ArgAcceptingCommandFlag || part instanceof NoArgCommandFlag) {
                final CommandFlag flag = (CommandFlag)part;
                flags.put((Object)flag.getName(), (Object)flag);
            }
            else if (part instanceof CommandArgument) {
                if (part.isRequired() && seenOptionalArg) {
                    middleOptionalArg = true;
                }
                if (!part.isRequired()) {
                    seenOptionalArg = true;
                }
                arguments.add((Object)part);
            }
            else {
                if (!(part instanceof SubCommandPart)) {
                    throw new IllegalStateException("Unknown part implementation " + part);
                }
                if (part.isRequired()) {
                    Preconditions.checkState(i + 1 >= parts.size(), (Object)"Required sub-command must be last part.");
                    seenRequiredSubCommand = true;
                }
                final SubCommandPart subCommandPart = (SubCommandPart)part;
                for (final Command cmd : subCommandPart.getCommands()) {
                    subCommandTable.put((Object)subCommandPart, (Object)cmd.getName(), (Object)cmd);
                    for (final String alias : cmd.getAliases()) {
                        subCommandTable.put((Object)subCommandPart, (Object)alias, (Object)cmd);
                    }
                }
                arguments.add((Object)subCommandPart);
            }
            if (part.isRequired()) {
                ++requiredParts;
            }
            if (part instanceof ArgAcceptingCommandPart) {
                final ArgAcceptingCommandPart argPart = (ArgAcceptingCommandPart)part;
                if (argPart.getDefaults().size() > 0) {
                    defaultProvided.add((Object)argPart);
                }
            }
        }
        Preconditions.checkState(!seenRequiredSubCommand || !middleOptionalArg, (Object)"Cannot have middle-filled optionals and sub-commands");
        final ImmutableList<ArgConsumingCommandPart> commandArguments = (ImmutableList<ArgConsumingCommandPart>)arguments.build();
        final int[] indexes = IntStream.range(0, commandArguments.size()).filter(idx -> commandArguments.get(idx) instanceof CommandArgument).filter(idx -> ((CommandArgument)commandArguments.get(idx)).isVariable()).toArray();
        Preconditions.checkArgument(indexes.length <= 1, (Object)"Too many variable arguments");
        if (indexes.length > 0) {
            final int varargIndex = indexes[0];
            Preconditions.checkArgument(varargIndex == commandArguments.size() - 1, (Object)"Variable argument must be the last argument");
        }
        return new CommandInfo(commandArguments, (ImmutableList<ArgAcceptingCommandPart>)defaultProvided.build(), (ImmutableMap<Character, CommandFlag>)flags.build(), (ImmutableTable<SubCommandPart, String, Command>)subCommandTable.build(), requiredParts);
    }
    
    CommandInfo(final ImmutableList<ArgConsumingCommandPart> arguments, final ImmutableList<ArgAcceptingCommandPart> defaultProvided, final ImmutableMap<Character, CommandFlag> flags, final ImmutableTable<SubCommandPart, String, Command> subCommandTable, final int requiredParts) {
        this.arguments = arguments;
        this.defaultProvided = defaultProvided;
        this.flags = flags;
        this.subCommandTable = subCommandTable;
        this.requiredParts = requiredParts;
    }
}
