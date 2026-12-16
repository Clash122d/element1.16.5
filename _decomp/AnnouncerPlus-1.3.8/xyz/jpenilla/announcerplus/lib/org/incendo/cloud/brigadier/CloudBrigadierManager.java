// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessingContext;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument.BrigadierMappingBuilder;
import java.util.function.Consumer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument.BrigadierMapping;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import org.apiguardian.api.API;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.parser.WrappedBrigadierParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.StringArrayParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlagParser;
import com.mojang.brigadier.arguments.StringArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.StringParser;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.BooleanParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.LongRange;
import com.mojang.brigadier.arguments.LongArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.LongParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.DoubleRange;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.DoubleParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.FloatRange;
import com.mojang.brigadier.arguments.FloatArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.FloatParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.IntRange;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.IntegerParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.ShortRange;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.ShortParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.ByteRange;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.ByteParser;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.ServiceLoader;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument.BrigadierMappingContributor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.TooltipSuggestion;
import java.util.HashMap;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.setting.Configurable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument.ArgumentTypeFactory;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.node.LiteralBrigadierNodeFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument.BrigadierMappings;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapperHolder;

public final class CloudBrigadierManager<C, S> implements SenderMapperHolder<S, C>
{
    private final BrigadierMappings<C, S> brigadierMappings;
    private final LiteralBrigadierNodeFactory<C, S> literalBrigadierNodeFactory;
    private final Map<Class<?>, ArgumentTypeFactory<?>> defaultArgumentTypeSuppliers;
    private final Configurable<BrigadierSetting> settings;
    private final SenderMapper<S, C> brigadierSourceMapper;
    
    public CloudBrigadierManager(final CommandManager<C> commandManager, final SenderMapper<S, C> brigadierSourceMapper) {
        this.brigadierMappings = BrigadierMappings.create();
        this.settings = Configurable.enumConfigurable(BrigadierSetting.class);
        this.brigadierSourceMapper = Objects.requireNonNull(brigadierSourceMapper, "brigadierSourceMapper");
        this.defaultArgumentTypeSuppliers = new HashMap<Class<?>, ArgumentTypeFactory<?>>();
        this.literalBrigadierNodeFactory = new LiteralBrigadierNodeFactory<C, S>(this, commandManager, commandManager.suggestionFactory().mapped(TooltipSuggestion::tooltipSuggestion));
        this.registerInternalMappings();
        final ServiceLoader<BrigadierMappingContributor> loader = ServiceLoader.load(BrigadierMappingContributor.class, BrigadierMappingContributor.class.getClassLoader());
        loader.iterator().forEachRemaining(contributor -> contributor.contribute(commandManager, (CloudBrigadierManager<Object, Object>)this));
        commandManager.registerCommandPreProcessor(ctx -> {
            if (!ctx.commandContext().contains("_cloud_brigadier_native_sender")) {
                ctx.commandContext().store("_cloud_brigadier_native_sender", this.brigadierSourceMapper.reverse(ctx.commandContext().sender()));
            }
        });
    }
    
    private void registerInternalMappings() {
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<ByteParser<C>>() {}, builder -> builder.to(argument -> IntegerArgumentType.integer((int)((ByteRange)argument.range()).minByte(), (int)((ByteRange)argument.range()).maxByte())).cloudSuggestions());
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<ShortParser<C>>() {}, builder -> builder.to(argument -> IntegerArgumentType.integer((int)((ShortRange)argument.range()).minShort(), (int)((ShortRange)argument.range()).maxShort())).cloudSuggestions());
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<IntegerParser<C>>() {}, builder -> builder.to(argument -> {
            if (!argument.hasMin() && !argument.hasMax()) {
                return (ArgumentType<?>)(ArgumentType<?>)IntegerArgumentType.integer();
            }
            else if (argument.hasMin() && !argument.hasMax()) {
                return (ArgumentType<?>)(ArgumentType<?>)IntegerArgumentType.integer(((IntRange)argument.range()).minInt());
            }
            else if (!argument.hasMin()) {
                return (ArgumentType<?>)(ArgumentType<?>)IntegerArgumentType.integer(Integer.MIN_VALUE, ((IntRange)argument.range()).maxInt());
            }
            else {
                return (ArgumentType<?>)(ArgumentType<?>)IntegerArgumentType.integer(((IntRange)argument.range()).minInt(), ((IntRange)argument.range()).maxInt());
            }
        }).cloudSuggestions());
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<FloatParser<C>>() {}, builder -> builder.to(argument -> {
            if (!argument.hasMin() && !argument.hasMax()) {
                return (ArgumentType<?>)(ArgumentType<?>)FloatArgumentType.floatArg();
            }
            else if (argument.hasMin() && !argument.hasMax()) {
                return (ArgumentType<?>)(ArgumentType<?>)FloatArgumentType.floatArg(((FloatRange)argument.range()).minFloat());
            }
            else if (!argument.hasMin()) {
                return (ArgumentType<?>)(ArgumentType<?>)FloatArgumentType.floatArg(-3.4028235E38f, ((FloatRange)argument.range()).maxFloat());
            }
            else {
                return (ArgumentType<?>)(ArgumentType<?>)FloatArgumentType.floatArg(((FloatRange)argument.range()).minFloat(), ((FloatRange)argument.range()).maxFloat());
            }
        }).cloudSuggestions());
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<DoubleParser<C>>() {}, builder -> builder.to(argument -> {
            if (!argument.hasMin() && !argument.hasMax()) {
                return (ArgumentType<?>)(ArgumentType<?>)DoubleArgumentType.doubleArg();
            }
            else if (argument.hasMin() && !argument.hasMax()) {
                return (ArgumentType<?>)(ArgumentType<?>)DoubleArgumentType.doubleArg(((DoubleRange)argument.range()).minDouble());
            }
            else if (!argument.hasMin()) {
                return (ArgumentType<?>)(ArgumentType<?>)DoubleArgumentType.doubleArg(-1.7976931348623157E308, ((DoubleRange)argument.range()).maxDouble());
            }
            else {
                return (ArgumentType<?>)(ArgumentType<?>)DoubleArgumentType.doubleArg(((DoubleRange)argument.range()).minDouble(), ((DoubleRange)argument.range()).maxDouble());
            }
        }).cloudSuggestions());
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<LongParser<C>>() {}, builder -> builder.to(longParser -> {
            if (!longParser.hasMin() && !longParser.hasMax()) {
                return (ArgumentType<?>)(ArgumentType<?>)LongArgumentType.longArg();
            }
            else if (longParser.hasMin() && !longParser.hasMax()) {
                return (ArgumentType<?>)(ArgumentType<?>)LongArgumentType.longArg(((LongRange)longParser.range()).minLong());
            }
            else if (!longParser.hasMin()) {
                return (ArgumentType<?>)(ArgumentType<?>)LongArgumentType.longArg(Long.MIN_VALUE, ((LongRange)longParser.range()).maxLong());
            }
            else {
                return (ArgumentType<?>)(ArgumentType<?>)LongArgumentType.longArg(((LongRange)longParser.range()).minLong(), ((LongRange)longParser.range()).maxLong());
            }
        }).cloudSuggestions());
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<BooleanParser<C>>() {}, builder -> builder.toConstant((ArgumentType)BoolArgumentType.bool()));
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<StringParser<C>>() {}, builder -> builder.cloudSuggestions().to(argument -> {
            switch (argument.stringMode()) {
                case QUOTED: {
                    return (ArgumentType<?>)(ArgumentType<?>)StringArgumentType.string();
                }
                case GREEDY:
                case GREEDY_FLAG_YIELDING: {
                    return (ArgumentType<?>)(ArgumentType<?>)StringArgumentType.greedyString();
                }
                default: {
                    return (ArgumentType<?>)(ArgumentType<?>)StringArgumentType.word();
                }
            }
        }));
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<CommandFlagParser<C>>() {}, builder -> builder.cloudSuggestions().toConstant((ArgumentType)StringArgumentType.greedyString()));
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<StringArrayParser<C>>() {}, builder -> builder.cloudSuggestions().toConstant((ArgumentType)StringArgumentType.greedyString()));
        this.registerMapping((TypeToken<ArgumentParser>)new TypeToken<WrappedBrigadierParser<C, ?>>() {}, builder -> builder.to(WrappedBrigadierParser::nativeArgumentType));
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public Configurable<BrigadierSetting> settings() {
        return this.settings;
    }
    
    @Override
    public SenderMapper<S, C> senderMapper() {
        return this.brigadierSourceMapper;
    }
    
    @API(status = API.Status.STABLE, since = "1.2.0")
    public void setNativeNumberSuggestions(final boolean nativeNumberSuggestions) {
        this.setNativeSuggestions((TypeToken<ArgumentParser>)new TypeToken<ByteParser<C>>() {}, nativeNumberSuggestions);
        this.setNativeSuggestions((TypeToken<ArgumentParser>)new TypeToken<ShortParser<C>>() {}, nativeNumberSuggestions);
        this.setNativeSuggestions((TypeToken<ArgumentParser>)new TypeToken<IntegerParser<C>>() {}, nativeNumberSuggestions);
        this.setNativeSuggestions((TypeToken<ArgumentParser>)new TypeToken<FloatParser<C>>() {}, nativeNumberSuggestions);
        this.setNativeSuggestions((TypeToken<ArgumentParser>)new TypeToken<DoubleParser<C>>() {}, nativeNumberSuggestions);
        this.setNativeSuggestions((TypeToken<ArgumentParser>)new TypeToken<LongParser<C>>() {}, nativeNumberSuggestions);
    }
    
    @API(status = API.Status.STABLE, since = "1.2.0")
    public <T, K extends ArgumentParser<C, T>> void setNativeSuggestions(final TypeToken<K> argumentType, final boolean nativeSuggestions) throws IllegalArgumentException {
        final Class<K> parserClass = (Class<K>)GenericTypeReflector.erase(argumentType.getType());
        final BrigadierMapping<C, K, S> mapping = this.brigadierMappings.mapping(parserClass);
        if (mapping == null) {
            throw new IllegalArgumentException("No mapper registered for type: " + GenericTypeReflector.erase(argumentType.getType()).toGenericString());
        }
        this.brigadierMappings.registerMapping(parserClass, mapping.withNativeSuggestions(nativeSuggestions));
    }
    
    @API(status = API.Status.STABLE, since = "1.5.0")
    public <K extends ArgumentParser<C, ?>> void registerMapping(final TypeToken<K> parserType, final Consumer<BrigadierMappingBuilder<K, S>> configurer) {
        final BrigadierMappingBuilder<K, S> builder = BrigadierMapping.builder();
        configurer.accept(builder);
        this.mappings().registerMappingUnsafe(GenericTypeReflector.erase(parserType.getType()), builder.build());
    }
    
    @API(status = API.Status.INTERNAL, since = "2.0.0")
    public BrigadierMappings<C, S> mappings() {
        return this.brigadierMappings;
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public LiteralBrigadierNodeFactory<C, S> literalBrigadierNodeFactory() {
        return this.literalBrigadierNodeFactory;
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public <T> void registerDefaultArgumentTypeSupplier(final Class<T> clazz, final ArgumentTypeFactory<T> factory) {
        this.defaultArgumentTypeSuppliers.put(clazz, factory);
    }
    
    @API(status = API.Status.INTERNAL, since = "2.0.0")
    public Map<Class<?>, ArgumentTypeFactory<?>> defaultArgumentTypeFactories() {
        return Collections.unmodifiableMap((Map<? extends Class<?>, ? extends ArgumentTypeFactory<?>>)this.defaultArgumentTypeSuppliers);
    }
}
