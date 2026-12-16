// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentBuilder;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.ComponentMessageThrowable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEventSource;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.ClickEvent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEvent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextDecoration;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.CommandExecutionException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling.ExceptionContext;
import java.util.function.Consumer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.ArgumentParseException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.NoPermissionException;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.TypeUtils;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.JoinConfiguration;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.InvalidCommandSenderException;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionFormatter;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption.RichVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.InvalidSyntaxException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption.ComponentCaptionFormatter;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;

public final class MinecraftExceptionHandler<C>
{
    private static final Component NULL;
    private final Map<Class<? extends Throwable>, MessageFactory<C, ?>> componentBuilders;
    private final AudienceProvider<C> audienceProvider;
    private Decorator<C> decorator;
    private ComponentCaptionFormatter<C> captionFormatter;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> MessageFactory<C, InvalidSyntaxException> createDefaultInvalidSyntaxHandler() {
        return (formatter, ctx) -> ((ComponentBuilder<C, ComponentLike>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).color((TextColor)NamedTextColor.RED)).append(ctx.context().formatCaption((CaptionFormatter<Object, Component>)formatter, StandardCaptionKeys.EXCEPTION_INVALID_SYNTAX, RichVariable.of("syntax", ComponentHelper.highlight(Component.text(String.format("/%s", ctx.exception().correctSyntax()), NamedTextColor.GRAY), NamedTextColor.WHITE))));
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> MessageFactory<C, InvalidCommandSenderException> createDefaultInvalidSenderHandler() {
        return (formatter, ctx) -> {
            final boolean multiple = ctx.exception().requiredSenderTypes().size() > 1;
            final Component expected = multiple ? Component.join(JoinConfiguration.commas(true), (Iterable<? extends ComponentLike>)ctx.exception().requiredSenderTypes().stream().map((Function<? super Object, ?>)TypeUtils::simpleName).map(name -> Component.text(name, NamedTextColor.GRAY)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())) : Component.text(TypeUtils.simpleName(ctx.exception().requiredSenderTypes().iterator().next()), NamedTextColor.GRAY);
            return ((ComponentBuilder<C, TextComponent.Builder>)Component.text()).color((TextColor)NamedTextColor.RED).append(ctx.context().formatCaption((CaptionFormatter<Object, Component>)formatter, multiple ? StandardCaptionKeys.EXCEPTION_INVALID_SENDER_LIST : StandardCaptionKeys.EXCEPTION_INVALID_SENDER, RichVariable.of("actual", Component.text(TypeUtils.simpleName(ctx.context().sender().getClass()), NamedTextColor.GRAY)), RichVariable.of("expected", expected)));
        };
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> MessageFactory<C, NoPermissionException> createDefaultNoPermissionHandler() {
        return (formatter, ctx) -> ((ComponentBuilder<C, ComponentLike>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).color((TextColor)NamedTextColor.RED)).append(ctx.context().formatCaption((CaptionFormatter<Object, Component>)formatter, StandardCaptionKeys.EXCEPTION_NO_PERMISSION, CaptionVariable.of("permission", ctx.exception().permissionResult().permission().permissionString())));
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> MessageFactory<C, ArgumentParseException> createDefaultArgumentParsingHandler() {
        return (formatter, ctx) -> ((ComponentBuilder<C, ComponentLike>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).color((TextColor)NamedTextColor.RED)).append(ctx.context().formatCaption((CaptionFormatter<Object, Component>)formatter, StandardCaptionKeys.EXCEPTION_INVALID_ARGUMENT, RichVariable.of("cause", getMessage((ComponentCaptionFormatter<Object>)formatter, ctx.exception().getCause()).colorIfAbsent((TextColor)NamedTextColor.GRAY))));
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> Consumer<ExceptionContext<C, CommandExecutionException>> createDefaultCommandExecutionLogger() {
        return ctx -> ctx.exception().getCause().printStackTrace();
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> MessageFactory<C, CommandExecutionException> createDefaultCommandExecutionHandler() {
        return createDefaultCommandExecutionHandler(createDefaultCommandExecutionLogger());
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> MessageFactory<C, CommandExecutionException> createDefaultCommandExecutionHandler(final Consumer<ExceptionContext<C, CommandExecutionException>> logger) {
        return (formatter, ctx) -> {
            logger.accept(ctx);
            final Throwable cause = ctx.exception().getCause();
            final StringWriter writer = new StringWriter();
            cause.printStackTrace(new PrintWriter(writer));
            final String stackTrace = writer.toString().replaceAll("\t", "    ");
            final HoverEvent<Component> hover = HoverEvent.showText(((ComponentBuilder<C, ComponentLike>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(getMessage((ComponentCaptionFormatter<Object>)formatter, cause))).append(Component.newline())).append(Component.text(stackTrace))).append(Component.newline())).append(Component.text("    Click to copy", NamedTextColor.GRAY, TextDecoration.ITALIC)));
            final ClickEvent click = ClickEvent.copyToClipboard(stackTrace);
            return ((ComponentBuilder<C, ComponentLike>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(ctx.context().formatCaption((CaptionFormatter<Object, Component>)formatter, StandardCaptionKeys.EXCEPTION_UNEXPECTED, new CaptionVariable[0]))).color((TextColor)NamedTextColor.RED)).hoverEvent((HoverEventSource<?>)hover)).clickEvent(click);
        };
    }
    
    private MinecraftExceptionHandler(final AudienceProvider<C> audienceProvider) {
        this.componentBuilders = new HashMap<Class<? extends Throwable>, MessageFactory<C, ?>>();
        this.decorator = ((formatter, ctx, msg) -> msg);
        this.captionFormatter = ComponentCaptionFormatter.placeholderReplacing();
        this.audienceProvider = audienceProvider;
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> MinecraftExceptionHandler<C> create(final AudienceProvider<C> audienceProvider) {
        return new MinecraftExceptionHandler<C>(audienceProvider);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C extends Audience> MinecraftExceptionHandler<C> createNative() {
        return create(AudienceProvider.nativeAudience());
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public MinecraftExceptionHandler<C> defaultInvalidSyntaxHandler() {
        return this.handler(InvalidSyntaxException.class, createDefaultInvalidSyntaxHandler());
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public MinecraftExceptionHandler<C> defaultInvalidSenderHandler() {
        return this.handler(InvalidCommandSenderException.class, createDefaultInvalidSenderHandler());
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public MinecraftExceptionHandler<C> defaultNoPermissionHandler() {
        return this.handler(NoPermissionException.class, createDefaultNoPermissionHandler());
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public MinecraftExceptionHandler<C> defaultArgumentParsingHandler() {
        return this.handler(ArgumentParseException.class, createDefaultArgumentParsingHandler());
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public MinecraftExceptionHandler<C> defaultCommandExecutionHandler() {
        return this.defaultCommandExecutionHandler(createDefaultCommandExecutionLogger());
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public MinecraftExceptionHandler<C> defaultCommandExecutionHandler(final Consumer<ExceptionContext<C, CommandExecutionException>> logger) {
        return this.handler(CommandExecutionException.class, createDefaultCommandExecutionHandler(logger));
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public MinecraftExceptionHandler<C> defaultHandlers() {
        return this.defaultArgumentParsingHandler().defaultInvalidSenderHandler().defaultInvalidSyntaxHandler().defaultNoPermissionHandler().defaultCommandExecutionHandler();
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public <T extends Throwable> MinecraftExceptionHandler<C> handler(final Class<T> type, final MessageFactory<C, T> componentFactory) {
        this.componentBuilders.put(type, componentFactory);
        return this;
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public MinecraftExceptionHandler<C> decorator(final Decorator<C> decorator) {
        this.decorator = decorator;
        return this;
    }
    
    public MinecraftExceptionHandler<C> captionFormatter(final ComponentCaptionFormatter<C> captionFormatter) {
        this.captionFormatter = Objects.requireNonNull(captionFormatter, "captionFormatter");
        return this;
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public MinecraftExceptionHandler<C> decorator(final Function<Component, ComponentLike> decorator) {
        return this.decorator((formatter, ctx, message) -> decorator.apply(message));
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public void registerTo(final CommandManager<C> manager) {
        this.componentBuilders.forEach((type, formatter) -> manager.exceptionController().registerHandler(type, ctx -> {
            final ComponentLike message = formatter.message(this.captionFormatter, ctx);
            if (message != null) {
                this.audienceProvider.apply(ctx.context().sender()).sendMessage(this.decorator.decorate(this.captionFormatter, ctx, message.asComponent()));
            }
        }));
    }
    
    private static <C> Component getMessage(final ComponentCaptionFormatter<C> formatter, final Throwable throwable) {
        if (throwable instanceof ParserException) {
            return ((ParserException)throwable).formatCaption((CaptionFormatter<?, Component>)formatter);
        }
        final Component msg = ComponentMessageThrowable.getOrConvertMessage(throwable);
        return (msg == null) ? MinecraftExceptionHandler.NULL : msg;
    }
    
    static {
        NULL = Component.text("null");
    }
    
    @FunctionalInterface
    public interface MessageFactory<C, T extends Throwable>
    {
        ComponentLike message(final ComponentCaptionFormatter<C> formatter, final ExceptionContext<C, T> exceptionContext);
    }
    
    @FunctionalInterface
    public interface Decorator<C>
    {
        ComponentLike decorate(final ComponentCaptionFormatter<C> formatter, final ExceptionContext<C, ?> exceptionContext, final Component message);
    }
}
