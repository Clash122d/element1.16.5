// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import java.util.stream.Stream;
import com.google.common.collect.ImmutableSet;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.util.Set;
import org.enginehub.piston.Command;

public final class SubCommandPermissionCondition extends PermissionCondition
{
    private final Command.Condition aggregate;
    
    private SubCommandPermissionCondition(final Set<String> perms, final Command.Condition aggregate) {
        super(perms);
        this.aggregate = aggregate;
    }
    
    @Override
    public boolean satisfied(final InjectedValueAccess context) {
        return this.aggregate.satisfied(context);
    }
    
    public static class Generator
    {
        private final List<Command> subCommands;
        
        public Generator(final Collection<? extends Command> subCommands) {
            this.subCommands = (List<Command>)ImmutableList.copyOf((Collection)subCommands);
        }
        
        public Command.Condition build() {
            final List<Command.Condition> conditions = this.subCommands.stream().map((Function<? super Object, ?>)Command::getCondition).collect((Collector<? super Object, ?, List<Command.Condition>>)Collectors.toList());
            final List<Optional<PermissionCondition>> permConds = conditions.stream().map(c -> c.as(PermissionCondition.class)).collect((Collector<? super Object, ?, List<Optional<PermissionCondition>>>)Collectors.toList());
            if (permConds.stream().anyMatch(o -> !o.isPresent())) {
                return new PermissionCondition((Set<String>)ImmutableSet.of());
            }
            final Set<String> perms = permConds.stream().map((Function<? super Object, ?>)Optional::get).flatMap(cond -> cond.getPermissions().stream()).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
            final Command.Condition aggregate = permConds.stream().map((Function<? super Object, ?>)Optional::get).map(c -> c).reduce(Command.Condition::or).orElse(Command.Condition.TRUE);
            return new SubCommandPermissionCondition(perms, aggregate);
        }
    }
}
