// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.functional;

import me.lucko.helper.command.Command;
import java.util.Iterator;
import java.util.List;
import com.google.common.base.Splitter;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import java.util.Objects;
import javax.annotation.Nullable;
import me.lucko.helper.command.context.CommandContext;
import java.util.function.Predicate;
import com.google.common.collect.ImmutableList;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import org.bukkit.command.CommandSender;

@NonnullByDefault
class FunctionalCommandBuilderImpl<T extends CommandSender> implements FunctionalCommandBuilder<T>
{
    private final ImmutableList.Builder<Predicate<CommandContext<?>>> predicates;
    @Nullable
    private FunctionalTabHandler tabHandler;
    @Nullable
    private String permission;
    @Nullable
    private String permissionMessage;
    @Nullable
    private String description;
    
    private FunctionalCommandBuilderImpl(final ImmutableList.Builder<Predicate<CommandContext<?>>> predicates, @Nullable final FunctionalTabHandler tabHandler, @Nullable final String permission, @Nullable final String permissionMessage, @Nullable final String description) {
        this.predicates = predicates;
        this.tabHandler = tabHandler;
        this.permission = permission;
        this.permissionMessage = permissionMessage;
        this.description = description;
    }
    
    FunctionalCommandBuilderImpl() {
        this(ImmutableList.builder(), (FunctionalTabHandler)null, (String)null, (String)null, (String)null);
    }
    
    @Override
    public FunctionalCommandBuilder<T> description(final String description) {
        Objects.requireNonNull(description, "description");
        this.description = description;
        return this;
    }
    
    @Override
    public FunctionalCommandBuilder<T> assertFunction(final Predicate<? super CommandContext<? extends T>> test, @Nullable final String failureMessage) {
        this.predicates.add(context -> {
            if (test.test(context)) {
                return true;
            }
            else {
                if (failureMessage != null) {
                    context.reply(failureMessage);
                }
                return false;
            }
        });
        return this;
    }
    
    @Override
    public FunctionalCommandBuilder<T> assertPermission(final String permission, @Nullable final String failureMessage) {
        Objects.requireNonNull(permission, "permission");
        this.permission = permission;
        this.permissionMessage = failureMessage;
        return this;
    }
    
    @Override
    public FunctionalCommandBuilder<T> assertOp(final String failureMessage) {
        Objects.requireNonNull(failureMessage, "failureMessage");
        this.predicates.add(context -> {
            if (context.sender().isOp()) {
                return true;
            }
            else {
                context.reply(failureMessage);
                return false;
            }
        });
        return this;
    }
    
    @Override
    public FunctionalCommandBuilder<Player> assertPlayer(final String failureMessage) {
        Objects.requireNonNull(failureMessage, "failureMessage");
        this.predicates.add(context -> {
            if (context.sender() instanceof Player) {
                return true;
            }
            else {
                context.reply(failureMessage);
                return false;
            }
        });
        return new FunctionalCommandBuilderImpl<Player>(this.predicates, this.tabHandler, this.permission, this.permissionMessage, this.description);
    }
    
    @Override
    public FunctionalCommandBuilder<ConsoleCommandSender> assertConsole(final String failureMessage) {
        Objects.requireNonNull(failureMessage, "failureMessage");
        this.predicates.add(context -> {
            if (context.sender() instanceof ConsoleCommandSender) {
                return true;
            }
            else {
                context.reply(failureMessage);
                return false;
            }
        });
        return new FunctionalCommandBuilderImpl<ConsoleCommandSender>(this.predicates, this.tabHandler, this.permission, this.permissionMessage, this.description);
    }
    
    @Override
    public FunctionalCommandBuilder<T> assertUsage(final String usage, final String failureMessage) {
        Objects.requireNonNull(usage, "usage");
        Objects.requireNonNull(failureMessage, "failureMessage");
        final List<String> usageParts = Splitter.on(" ").splitToList((CharSequence)usage);
        int requiredArgs = 0;
        for (final String usagePart : usageParts) {
            if (!usagePart.startsWith("[") && !usagePart.endsWith("]")) {
                ++requiredArgs;
            }
        }
        final int finalRequiredArgs = requiredArgs;
        this.predicates.add(context -> {
            if (context.args().size() >= finalRequiredArgs) {
                return true;
            }
            else {
                context.reply(failureMessage.replace("{usage}", "/" + context.label() + " " + usage));
                return false;
            }
        });
        return this;
    }
    
    @Override
    public FunctionalCommandBuilder<T> assertArgument(final int index, final Predicate<String> test, final String failureMessage) {
        Objects.requireNonNull(test, "test");
        Objects.requireNonNull(failureMessage, "failureMessage");
        this.predicates.add(context -> {
            final String arg = context.rawArg(index);
            if (test.test(arg)) {
                return true;
            }
            else {
                context.reply(failureMessage.replace("{arg}", arg).replace("{index}", Integer.toString(index)));
                return false;
            }
        });
        return this;
    }
    
    @Override
    public FunctionalCommandBuilder<T> assertSender(final Predicate<T> test, final String failureMessage) {
        Objects.requireNonNull(test, "test");
        Objects.requireNonNull(failureMessage, "failureMessage");
        this.predicates.add(context -> {
            final T sender = context.sender();
            if (test.test(sender)) {
                return true;
            }
            else {
                context.reply(failureMessage);
                return false;
            }
        });
        return this;
    }
    
    @Override
    public FunctionalCommandBuilder<T> tabHandler(final FunctionalTabHandler tabHandler) {
        this.tabHandler = tabHandler;
        return this;
    }
    
    @Override
    public Command handler(final FunctionalCommandHandler handler) {
        Objects.requireNonNull(handler, "handler");
        return new FunctionalCommand((ImmutableList<Predicate<CommandContext<?>>>)this.predicates.build(), handler, this.tabHandler, this.permission, this.permissionMessage, this.description);
    }
}
