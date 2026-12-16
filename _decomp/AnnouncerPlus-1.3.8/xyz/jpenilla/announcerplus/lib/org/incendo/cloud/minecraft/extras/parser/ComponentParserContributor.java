// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.parser;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.StringParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.StandardParameters;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserParameter;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserParameters;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.MiniMessage;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.MinecraftExtrasParserParameters;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.annotation.specifier.Decoder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserRegistry;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserContributor;

@API(status = API.Status.INTERNAL)
public final class ComponentParserContributor implements ParserContributor
{
    @Override
    public <C> void contribute(final ParserRegistry<C> registry) {
        try {
            registry.registerAnnotationMapper(Decoder.MiniMessage.class, (annotation, parsedType) -> {
                final ParserParameter<Function<String, ? extends Component>> component_DECODER = MinecraftExtrasParserParameters.COMPONENT_DECODER;
                MiniMessage.miniMessage();
                final Object obj;
                Objects.requireNonNull(obj);
                return ParserParameters.single((ParserParameter<Object>)component_DECODER, obj::deserialize);
            });
            registry.registerAnnotationMapper(Decoder.Legacy.class, (annotation, parsedType) -> {
                final char character = annotation.value();
                return ParserParameters.single(MinecraftExtrasParserParameters.COMPONENT_DECODER, string -> LegacyComponentSerializer.legacy(character).deserialize(string));
            });
            registry.registerAnnotationMapper(Decoder.Json.class, (annotation, parsedType) -> {
                final boolean downsampleColors = annotation.downsampleColors();
                Object o2;
                if (downsampleColors) {
                    GsonComponentSerializer.colorDownsamplingGson();
                    final ComponentSerializer obj2;
                    Objects.requireNonNull(obj2);
                    o2 = obj2::deserialize;
                }
                else {
                    GsonComponentSerializer.gson();
                    final ComponentSerializer obj3;
                    Objects.requireNonNull(obj3);
                    o2 = obj3::deserialize;
                }
                final Function<String, ? extends Component> decoder = (Function<String, ? extends Component>)o2;
                return ParserParameters.single(MinecraftExtrasParserParameters.COMPONENT_DECODER, decoder);
            });
            registry.registerAnnotationMapper(Decoder.class, (annotation, parsedType) -> {
                Function<String, ? extends Component> decoder2;
                try {
                    decoder2 = ((Decoder.Provider)annotation.value().getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0])).decoder(parsedType);
                }
                catch (final ReflectiveOperationException exception) {
                    new IllegalArgumentException("Could not create decoder for " + annotation.value(), exception);
                    throw;
                }
                return ParserParameters.single(MinecraftExtrasParserParameters.COMPONENT_DECODER, decoder2);
            });
            registry.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)Component.class), options -> {
                final boolean greedy = options.get(StandardParameters.GREEDY, false);
                final boolean greedyFlagAware = options.get(StandardParameters.FLAG_YIELDING, false);
                final boolean quoted = options.get(StandardParameters.QUOTED, false);
                if (greedyFlagAware && quoted) {
                    throw new IllegalArgumentException("Don't know whether to create GREEDY_FLAG_YIELDING or QUOTED StringArgument.StringParser, both specified.");
                }
                else if (greedy && quoted) {
                    throw new IllegalArgumentException("Don't know whether to create GREEDY or QUOTED StringArgument.StringParser, both specified.");
                }
                else {
                    StringParser.StringMode stringMode;
                    if (greedyFlagAware) {
                        stringMode = StringParser.StringMode.GREEDY_FLAG_YIELDING;
                    }
                    else if (greedy) {
                        stringMode = StringParser.StringMode.GREEDY;
                    }
                    else if (quoted) {
                        stringMode = StringParser.StringMode.QUOTED;
                    }
                    else {
                        stringMode = StringParser.StringMode.SINGLE;
                    }
                    final ParserParameter<Function<String, ? extends Component>> component_DECODER2 = MinecraftExtrasParserParameters.COMPONENT_DECODER;
                    MiniMessage.miniMessage();
                    final ComponentSerializer obj4;
                    Objects.requireNonNull(obj4);
                    final Function<String, ? extends Component> decoder3 = options.get(component_DECODER2, (Function<String, ? extends Component>)obj4::deserialize);
                    return new ComponentParser(decoder3, stringMode);
                }
            });
        }
        catch (final Exception | LinkageError exception | LinkageError) {}
    }
}
