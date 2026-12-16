// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result;

import javax.annotation.Nullable;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "CommandEntry", generator = "Immutables")
@Immutable
final class CommandEntryImpl<C> implements CommandEntry<C>
{
    private final Command<C> command;
    private final String syntax;
    
    private CommandEntryImpl(final Command<C> command, final String syntax) {
        this.command = Objects.requireNonNull(command, "command");
        this.syntax = Objects.requireNonNull(syntax, "syntax");
    }
    
    private CommandEntryImpl(final CommandEntryImpl<C> original, final Command<C> command, final String syntax) {
        this.command = command;
        this.syntax = syntax;
    }
    
    @Override
    public Command<C> command() {
        return this.command;
    }
    
    @Override
    public String syntax() {
        return this.syntax;
    }
    
    public final CommandEntryImpl<C> withCommand(final Command<C> value) {
        if (this.command == value) {
            return this;
        }
        final Command<C> newValue = Objects.requireNonNull(value, "command");
        return new CommandEntryImpl<C>(this, newValue, this.syntax);
    }
    
    public final CommandEntryImpl<C> withSyntax(final String value) {
        final String newValue = Objects.requireNonNull(value, "syntax");
        if (this.syntax.equals(newValue)) {
            return this;
        }
        return new CommandEntryImpl<C>(this, this.command, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof CommandEntryImpl && this.equalTo(0, (CommandEntryImpl<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final CommandEntryImpl<?> another) {
        return this.command.equals(another.command) && this.syntax.equals(another.syntax);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.command.hashCode();
        h += (h << 5) + this.syntax.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "CommandEntry{command=" + this.command + ", syntax=" + this.syntax + "}";
    }
    
    public static <C> CommandEntryImpl<C> of(final Command<C> command, final String syntax) {
        return new CommandEntryImpl<C>(command, syntax);
    }
    
    public static <C> CommandEntryImpl<C> copyOf(final CommandEntry<C> instance) {
        if (instance instanceof CommandEntryImpl) {
            return (CommandEntryImpl)instance;
        }
        return of(instance.command(), instance.syntax());
    }
}
