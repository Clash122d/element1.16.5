// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.InvalidSyntaxException;
import java.lang.reflect.Type;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.TypeUtils;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.InvalidCommandSenderException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.NoPermissionException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.NoSuchCommandException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.ArgumentParseException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.CommandExecutionException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling.ExceptionContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling.ExceptionController;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Triplet;
import java.util.function.Consumer;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
final class DefaultExceptionHandlers<C>
{
    private final Consumer<Triplet<CommandContext<C>, Caption, List<CaptionVariable>>> messageSender;
    private final Consumer<Pair<String, Throwable>> logger;
    private final ExceptionController<C> exceptionController;
    
    DefaultExceptionHandlers(final Consumer<Triplet<CommandContext<C>, Caption, List<CaptionVariable>>> messageSender, final Consumer<Pair<String, Throwable>> logger, final ExceptionController<C> exceptionController) {
        this.messageSender = Objects.requireNonNull(messageSender, "messageSender");
        this.logger = Objects.requireNonNull(logger, "logger");
        this.exceptionController = Objects.requireNonNull(exceptionController, "exceptionController");
    }
    
    void register() {
        this.exceptionController.registerHandler(Throwable.class, context -> {
            this.sendMessage(context, StandardCaptionKeys.EXCEPTION_UNEXPECTED, new CaptionVariable[0]);
            this.log("An unhandled exception was thrown during command execution", context.exception());
            return;
        });
        this.exceptionController.registerHandler(CommandExecutionException.class, context -> {
            this.sendMessage(context, StandardCaptionKeys.EXCEPTION_UNEXPECTED, new CaptionVariable[0]);
            this.log("Exception executing command handler", context.exception().getCause());
            return;
        });
        this.exceptionController.registerHandler(ArgumentParseException.class, context -> this.sendMessage(context, StandardCaptionKeys.EXCEPTION_INVALID_ARGUMENT, CaptionVariable.of("cause", context.exception().getCause().getMessage())));
        this.exceptionController.registerHandler(NoSuchCommandException.class, context -> this.sendMessage(context, StandardCaptionKeys.EXCEPTION_NO_SUCH_COMMAND, CaptionVariable.of("command", context.exception().suppliedCommand())));
        this.exceptionController.registerHandler(NoPermissionException.class, context -> this.sendMessage(context, StandardCaptionKeys.EXCEPTION_NO_PERMISSION, CaptionVariable.of("permission", context.exception().permissionResult().permission().permissionString())));
        this.exceptionController.registerHandler(InvalidCommandSenderException.class, context -> {
            final boolean multiple = context.exception().requiredSenderTypes().size() != 1;
            final String expected = multiple ? context.exception().requiredSenderTypes().stream().map((Function<? super Object, ?>)TypeUtils::simpleName).collect((Collector<? super Object, ?, String>)Collectors.joining(", ")) : TypeUtils.simpleName(context.exception().requiredSenderTypes().iterator().next());
            this.sendMessage(context, multiple ? StandardCaptionKeys.EXCEPTION_INVALID_SENDER_LIST : StandardCaptionKeys.EXCEPTION_INVALID_SENDER, CaptionVariable.of("actual", context.context().sender().getClass().getSimpleName()), CaptionVariable.of("expected", expected));
            return;
        });
        this.exceptionController.registerHandler(InvalidSyntaxException.class, context -> this.sendMessage(context, StandardCaptionKeys.EXCEPTION_INVALID_SYNTAX, CaptionVariable.of("syntax", context.exception().correctSyntax())));
    }
    
    private void sendMessage(final ExceptionContext<C, ?> context, final Caption caption, final CaptionVariable... variables) {
        this.sendMessage(context.context(), caption, variables);
    }
    
    private void sendMessage(final CommandContext<C> context, final Caption caption, final CaptionVariable... variables) {
        this.messageSender.accept(Triplet.of(context, caption, Arrays.asList(variables)));
    }
    
    private void log(final String message, final Throwable exception) {
        this.logger.accept(Pair.of(message, exception));
    }
}
