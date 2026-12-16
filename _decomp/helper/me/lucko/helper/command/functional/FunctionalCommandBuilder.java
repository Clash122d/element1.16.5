// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.functional;

import me.lucko.helper.command.Command;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import javax.annotation.Nullable;
import me.lucko.helper.command.context.CommandContext;
import java.util.function.Predicate;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import org.bukkit.command.CommandSender;

@NonnullByDefault
public interface FunctionalCommandBuilder<T extends CommandSender>
{
    public static final String DEFAULT_NOT_OP_MESSAGE = "&cOnly server operators are able to use this command.";
    public static final String DEFAULT_NOT_PLAYER_MESSAGE = "&cOnly players are able to use this command.";
    public static final String DEFAULT_NOT_CONSOLE_MESSAGE = "&cThis command is only available through the server console.";
    public static final String DEFAULT_INVALID_USAGE_MESSAGE = "&cInvalid usage. Try: {usage}.";
    public static final String DEFAULT_INVALID_ARGUMENT_MESSAGE = "&cInvalid argument '{arg}' at index {index}.";
    public static final String DEFAULT_INVALID_SENDER_MESSAGE = "&cYou are not able to use this command.";
    
    default FunctionalCommandBuilder<CommandSender> newBuilder() {
        return new FunctionalCommandBuilderImpl<CommandSender>();
    }
    
    FunctionalCommandBuilder<T> description(final String p0);
    
    default FunctionalCommandBuilder<T> assertFunction(final Predicate<? super CommandContext<? extends T>> test) {
        return this.assertFunction(test, null);
    }
    
    FunctionalCommandBuilder<T> assertFunction(final Predicate<? super CommandContext<? extends T>> p0, @Nullable final String p1);
    
    default FunctionalCommandBuilder<T> assertPermission(final String permission) {
        return this.assertPermission(permission, null);
    }
    
    FunctionalCommandBuilder<T> assertPermission(final String p0, @Nullable final String p1);
    
    default FunctionalCommandBuilder<T> assertOp() {
        return this.assertOp("&cOnly server operators are able to use this command.");
    }
    
    FunctionalCommandBuilder<T> assertOp(final String p0);
    
    default FunctionalCommandBuilder<Player> assertPlayer() {
        return this.assertPlayer("&cOnly players are able to use this command.");
    }
    
    FunctionalCommandBuilder<Player> assertPlayer(final String p0);
    
    default FunctionalCommandBuilder<ConsoleCommandSender> assertConsole() {
        return this.assertConsole("&cThis command is only available through the server console.");
    }
    
    FunctionalCommandBuilder<ConsoleCommandSender> assertConsole(final String p0);
    
    default FunctionalCommandBuilder<T> assertUsage(final String usage) {
        return this.assertUsage(usage, "&cInvalid usage. Try: {usage}.");
    }
    
    FunctionalCommandBuilder<T> assertUsage(final String p0, final String p1);
    
    default FunctionalCommandBuilder<T> assertArgument(final int index, final Predicate<String> test) {
        return this.assertArgument(index, test, "&cInvalid argument '{arg}' at index {index}.");
    }
    
    FunctionalCommandBuilder<T> assertArgument(final int p0, final Predicate<String> p1, final String p2);
    
    default FunctionalCommandBuilder<T> assertSender(final Predicate<T> test) {
        return this.assertSender(test, "&cYou are not able to use this command.");
    }
    
    FunctionalCommandBuilder<T> assertSender(final Predicate<T> p0, final String p1);
    
    FunctionalCommandBuilder<T> tabHandler(final FunctionalTabHandler<T> p0);
    
    Command handler(final FunctionalCommandHandler<T> p0);
}
