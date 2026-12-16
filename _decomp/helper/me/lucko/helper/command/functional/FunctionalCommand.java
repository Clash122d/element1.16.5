// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.functional;

import java.util.List;
import me.lucko.helper.command.CommandInterruptException;
import com.google.common.collect.UnmodifiableIterator;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import me.lucko.helper.command.context.CommandContext;
import java.util.function.Predicate;
import com.google.common.collect.ImmutableList;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import me.lucko.helper.command.AbstractCommand;

@NonnullByDefault
class FunctionalCommand extends AbstractCommand
{
    private final ImmutableList<Predicate<CommandContext<?>>> predicates;
    private final FunctionalCommandHandler handler;
    @Nullable
    private final FunctionalTabHandler tabHandler;
    
    FunctionalCommand(final ImmutableList<Predicate<CommandContext<?>>> predicates, final FunctionalCommandHandler handler, @Nullable final FunctionalTabHandler tabHandler, @Nullable final String permission, @Nullable final String permissionMessage, @Nullable final String description) {
        this.predicates = predicates;
        this.handler = handler;
        this.tabHandler = tabHandler;
        this.permission = permission;
        this.permissionMessage = permissionMessage;
        this.description = description;
    }
    
    @Override
    public void call(@Nonnull final CommandContext<?> context) throws CommandInterruptException {
        for (final Predicate<CommandContext<?>> predicate : this.predicates) {
            if (!predicate.test(context)) {
                return;
            }
        }
        this.handler.handle(context);
    }
    
    @Nullable
    @Override
    public List<String> callTabCompleter(@Nonnull final CommandContext<?> context) throws CommandInterruptException {
        if (this.tabHandler == null) {
            return null;
        }
        for (final Predicate<CommandContext<?>> predicate : this.predicates) {
            if (!predicate.test(context)) {
                return null;
            }
        }
        return this.tabHandler.handle(context);
    }
}
