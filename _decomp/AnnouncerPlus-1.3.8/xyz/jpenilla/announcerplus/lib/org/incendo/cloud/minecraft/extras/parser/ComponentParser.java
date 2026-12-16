// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.parser;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.MiniMessage;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.StringParser;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class ComponentParser<C> implements ArgumentParser<C, Component>
{
    private static final StringParser.StringMode DEFAULT_STRING_MODE;
    private final Function<String, ? extends Component> componentDecoder;
    private final StringParser<C> stringParser;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Component> miniMessageParser() {
        return miniMessageParser(ComponentParser.DEFAULT_STRING_MODE);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Component> miniMessageParser(final StringParser.StringMode stringMode) {
        return componentParser(MiniMessage.miniMessage(), stringMode);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Component> componentParser(final ComponentSerializer<?, ? extends Component, String> componentSerializer) {
        Objects.requireNonNull(componentSerializer);
        return componentParser(componentSerializer::deserialize);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Component> componentParser(final Function<String, ? extends Component> componentDecoder) {
        return componentParser(componentDecoder, ComponentParser.DEFAULT_STRING_MODE);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Component> componentParser(final ComponentSerializer<?, ? extends Component, String> componentSerializer, final StringParser.StringMode stringMode) {
        Objects.requireNonNull(componentSerializer);
        return componentParser(componentSerializer::deserialize, stringMode);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Component> componentParser(final Function<String, ? extends Component> componentDecoder, final StringParser.StringMode stringMode) {
        return ParserDescriptor.of((ArgumentParser<C, Component>)new ComponentParser<C>(componentDecoder, stringMode), Component.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, Component> componentComponent(final Function<String, ? extends Component> componentDecoder, final StringParser.StringMode stringMode) {
        return CommandComponent.builder().parser(componentParser(componentDecoder, stringMode));
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public ComponentParser(final Function<String, ? extends Component> componentDecoder, final StringParser.StringMode stringMode) {
        this.componentDecoder = componentDecoder;
        this.stringParser = new StringParser<C>(stringMode);
    }
    
    @Override
    public ArgumentParseResult<Component> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final ArgumentParseResult<String> result = this.stringParser.parse(commandContext, commandInput);
        if (result.failure().isPresent()) {
            return ArgumentParseResult.failure(result.failure().get());
        }
        try {
            return ArgumentParseResult.success((Component)this.componentDecoder.apply(result.parsedValue().get()));
        }
        catch (final Exception exception) {
            return ArgumentParseResult.failure(exception);
        }
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public StringParser.StringMode stringMode() {
        return this.stringParser.stringMode();
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public Function<String, ? extends Component> componentDecoder() {
        return this.componentDecoder;
    }
    
    static {
        DEFAULT_STRING_MODE = StringParser.StringMode.QUOTED;
    }
}
