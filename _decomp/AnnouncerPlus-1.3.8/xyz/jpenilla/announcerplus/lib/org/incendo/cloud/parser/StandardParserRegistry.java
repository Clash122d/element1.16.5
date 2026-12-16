// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.EnumParser;
import java.lang.reflect.Type;
import java.util.Optional;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import java.util.ServiceLoader;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.DurationParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.UUIDParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.BooleanParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.StringParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.StringArrayParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.CharacterParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.DoubleParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.FloatParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.LongParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.IntegerParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.ShortParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.ByteParser;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.annotation.specifier.FlagYielding;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.annotation.specifier.Liberal;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.annotation.specifier.Quoted;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.annotation.specifier.Greedy;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.annotation.specifier.Range;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.AnnotatedTypeMap;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedType;
import java.util.function.Function;
import java.util.Map;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class StandardParserRegistry<C> implements ParserRegistry<C>
{
    private static final Map<Class<?>, Class<?>> PRIMITIVE_MAPPINGS;
    private final Map<String, Function<ParserParameters, ArgumentParser<C, ?>>> namedParsers;
    private final Map<AnnotatedType, Function<ParserParameters, ArgumentParser<C, ?>>> parserSuppliers;
    private final Map<Class<? extends Annotation>, AnnotationMapper<?>> annotationMappers;
    private final Map<String, SuggestionProvider<C>> namedSuggestionProviders;
    
    public StandardParserRegistry() {
        this.namedParsers = new HashMap<String, Function<ParserParameters, ArgumentParser<C, ?>>>();
        this.parserSuppliers = new AnnotatedTypeMap<AnnotatedType, Function<ParserParameters, ArgumentParser<C, ?>>>();
        this.annotationMappers = new HashMap<Class<? extends Annotation>, AnnotationMapper<?>>();
        this.namedSuggestionProviders = new HashMap<String, SuggestionProvider<C>>();
        this.registerAnnotationMapper(Range.class, (AnnotationMapper<Range>)new RangeMapper());
        this.registerAnnotationMapper(Greedy.class, (AnnotationMapper<Greedy>)new GreedyMapper());
        this.registerAnnotationMapper(Quoted.class, (quoted, typeToken) -> ParserParameters.single(StandardParameters.QUOTED, true));
        this.registerAnnotationMapper(Liberal.class, (liberal, typeToken) -> ParserParameters.single(StandardParameters.LIBERAL, true));
        this.registerAnnotationMapper(FlagYielding.class, (flagYielding, typeToken) -> ParserParameters.single(StandardParameters.FLAG_YIELDING, true));
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)Byte.class), options -> new ByteParser((byte)options.get(StandardParameters.RANGE_MIN, -128), (byte)options.get(StandardParameters.RANGE_MAX, 127)));
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)Short.class), options -> new ShortParser((short)options.get(StandardParameters.RANGE_MIN, -32768), (short)options.get(StandardParameters.RANGE_MAX, 32767)));
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)Integer.class), options -> new IntegerParser((int)options.get(StandardParameters.RANGE_MIN, Integer.MIN_VALUE), (int)options.get(StandardParameters.RANGE_MAX, Integer.MAX_VALUE)));
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)Long.class), options -> new LongParser((long)options.get(StandardParameters.RANGE_MIN, Long.MIN_VALUE), (long)options.get(StandardParameters.RANGE_MAX, Long.MAX_VALUE)));
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)Float.class), options -> new FloatParser((float)options.get(StandardParameters.RANGE_MIN, Float.NEGATIVE_INFINITY), (float)options.get(StandardParameters.RANGE_MAX, Float.POSITIVE_INFINITY)));
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)Double.class), options -> new DoubleParser((double)options.get(StandardParameters.RANGE_MIN, Double.NEGATIVE_INFINITY), (double)options.get(StandardParameters.RANGE_MAX, Double.POSITIVE_INFINITY)));
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)Character.class), options -> new CharacterParser());
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)String[].class), options -> new StringArrayParser(options.get(StandardParameters.FLAG_YIELDING, false)));
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)String.class), options -> {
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
                return new StringParser(stringMode);
            }
        });
        this.registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)Boolean.class), options -> {
            final boolean liberal = options.get(StandardParameters.LIBERAL, false);
            return new BooleanParser(liberal);
        });
        this.registerParser(UUIDParser.uuidParser());
        this.registerParser(DurationParser.durationParser());
        final ServiceLoader<ParserContributor> loader = ServiceLoader.load(ParserContributor.class, ParserContributor.class.getClassLoader());
        loader.iterator().forEachRemaining(contributor -> contributor.contribute((ParserRegistry<Object>)this));
    }
    
    private static boolean isPrimitive(final TypeToken<?> type) {
        return GenericTypeReflector.erase(type.getType()).isPrimitive();
    }
    
    @Override
    public <T> StandardParserRegistry<C> registerParserSupplier(final TypeToken<T> type, final Function<ParserParameters, ArgumentParser<C, ?>> supplier) {
        this.parserSuppliers.put(type.getAnnotatedType(), supplier);
        return this;
    }
    
    @Override
    public StandardParserRegistry<C> registerNamedParserSupplier(final String name, final Function<ParserParameters, ArgumentParser<C, ?>> supplier) {
        this.namedParsers.put(name, supplier);
        return this;
    }
    
    @Override
    public <A extends Annotation> StandardParserRegistry<C> registerAnnotationMapper(final Class<A> annotation, final AnnotationMapper<A> mapper) {
        this.annotationMappers.put(annotation, mapper);
        return this;
    }
    
    @Override
    public ParserParameters parseAnnotations(final TypeToken<?> parsingType, final Collection<? extends Annotation> annotations) {
        final ParserParameters parserParameters = new ParserParameters();
        annotations.forEach(annotation -> {
            final AnnotationMapper mapper = this.annotationMappers.get(annotation.annotationType());
            if (mapper == null) {
                return;
            }
            else {
                final ParserParameters parserParametersCasted = mapper.mapAnnotation(annotation, parsingType);
                parserParameters.merge(parserParametersCasted);
                return;
            }
        });
        return parserParameters;
    }
    
    @Override
    public <T> Optional<ArgumentParser<C, T>> createParser(final TypeToken<T> type, final ParserParameters parserParameters) {
        TypeToken<?> actualType;
        if (GenericTypeReflector.erase(type.getType()).isPrimitive()) {
            actualType = TypeToken.get(StandardParserRegistry.PRIMITIVE_MAPPINGS.get(GenericTypeReflector.erase(type.getType())));
        }
        else {
            actualType = type;
        }
        final Function<ParserParameters, ArgumentParser<C, ?>> producer = this.parserSuppliers.get(actualType.getAnnotatedType());
        if (producer != null) {
            final ArgumentParser<C, T> parser = (ArgumentParser<C, T>)producer.apply(parserParameters);
            return Optional.of(parser);
        }
        if (GenericTypeReflector.isSuperType(Enum.class, actualType.getType())) {
            final EnumParser enumArgument = new EnumParser((Class<E>)GenericTypeReflector.erase(actualType.getType()));
            return (Optional<ArgumentParser<C, T>>)Optional.of(enumArgument);
        }
        return Optional.empty();
    }
    
    @Override
    public <T> Optional<ArgumentParser<C, T>> createParser(final String name, final ParserParameters parserParameters) {
        final Function<ParserParameters, ArgumentParser<C, ?>> producer = this.namedParsers.get(name);
        if (producer == null) {
            return Optional.empty();
        }
        final ArgumentParser<C, T> parser = (ArgumentParser<C, T>)producer.apply(parserParameters);
        return Optional.of(parser);
    }
    
    @Override
    public void registerSuggestionProvider(final String name, final SuggestionProvider<C> suggestionProvider) {
        this.namedSuggestionProviders.put(name.toLowerCase(Locale.ENGLISH), suggestionProvider);
    }
    
    @Override
    public Optional<SuggestionProvider<C>> getSuggestionProvider(final String name) {
        final SuggestionProvider<C> suggestionProvider = this.namedSuggestionProviders.get(name.toLowerCase(Locale.ENGLISH));
        return Optional.ofNullable(suggestionProvider);
    }
    
    static {
        PRIMITIVE_MAPPINGS = new HashMap<Class<?>, Class<?>>() {
            {
                ((HashMap<Class<Character>, Class<Character>>)this).put(Character.TYPE, Character.class);
                ((HashMap<Class<Integer>, Class<Integer>>)this).put(Integer.TYPE, Integer.class);
                ((HashMap<Class<Short>, Class<Short>>)this).put(Short.TYPE, Short.class);
                ((HashMap<Class<Byte>, Class<Byte>>)this).put(Byte.TYPE, Byte.class);
                ((HashMap<Class<Float>, Class<Float>>)this).put(Float.TYPE, Float.class);
                ((HashMap<Class<Double>, Class<Double>>)this).put(Double.TYPE, Double.class);
                ((HashMap<Class<Long>, Class<Long>>)this).put(Long.TYPE, Long.class);
                ((HashMap<Class<Boolean>, Class<Boolean>>)this).put(Boolean.TYPE, Boolean.class);
            }
        };
    }
    
    private static final class RangeMapper implements AnnotationMapper<Range>
    {
        @Override
        public ParserParameters mapAnnotation(final Range range, final TypeToken<?> type) {
            Class<?> clazz;
            if (isPrimitive(type)) {
                clazz = StandardParserRegistry.PRIMITIVE_MAPPINGS.get(GenericTypeReflector.erase(type.getType()));
            }
            else {
                clazz = GenericTypeReflector.erase(type.getType());
            }
            if (!Number.class.isAssignableFrom(clazz)) {
                return ParserParameters.empty();
            }
            Number min = null;
            Number max = null;
            if (clazz.equals(Byte.class)) {
                if (!range.min().isEmpty()) {
                    min = Byte.parseByte(range.min());
                }
                if (!range.max().isEmpty()) {
                    max = Byte.parseByte(range.max());
                }
            }
            else if (clazz.equals(Short.class)) {
                if (!range.min().isEmpty()) {
                    min = Short.parseShort(range.min());
                }
                if (!range.max().isEmpty()) {
                    max = Short.parseShort(range.max());
                }
            }
            else if (clazz.equals(Integer.class)) {
                if (!range.min().isEmpty()) {
                    min = Integer.parseInt(range.min());
                }
                if (!range.max().isEmpty()) {
                    max = Integer.parseInt(range.max());
                }
            }
            else if (clazz.equals(Long.class)) {
                if (!range.min().isEmpty()) {
                    min = Long.parseLong(range.min());
                }
                if (!range.max().isEmpty()) {
                    max = Long.parseLong(range.max());
                }
            }
            else if (clazz.equals(Float.class)) {
                if (!range.min().isEmpty()) {
                    min = Float.parseFloat(range.min());
                }
                if (!range.max().isEmpty()) {
                    max = Float.parseFloat(range.max());
                }
            }
            else if (clazz.equals(Double.class)) {
                if (!range.min().isEmpty()) {
                    min = Double.parseDouble(range.min());
                }
                if (!range.max().isEmpty()) {
                    max = Double.parseDouble(range.max());
                }
            }
            final ParserParameters parserParameters = new ParserParameters();
            if (min != null) {
                parserParameters.store(StandardParameters.RANGE_MIN, min);
            }
            if (max != null) {
                parserParameters.store(StandardParameters.RANGE_MAX, max);
            }
            return parserParameters;
        }
    }
    
    private static final class GreedyMapper implements AnnotationMapper<Greedy>
    {
        @Override
        public ParserParameters mapAnnotation(final Greedy greedy, final TypeToken<?> typeToken) {
            return ParserParameters.single(StandardParameters.GREEDY, true);
        }
    }
}
