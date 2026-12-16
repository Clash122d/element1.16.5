// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import java.util.Optional;
import java.util.Collection;
import java.lang.annotation.Annotation;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface ParserRegistry<C>
{
     <T> ParserRegistry<C> registerParserSupplier(final TypeToken<T> type, final Function<ParserParameters, ArgumentParser<C, ?>> supplier);
    
    @API(status = API.Status.STABLE)
    default <T> ParserRegistry<C> registerParser(final ParserDescriptor<C, T> descriptor) {
        return this.registerParserSupplier(descriptor.valueType(), parameters -> descriptor.parser());
    }
    
    ParserRegistry<C> registerNamedParserSupplier(final String name, final Function<ParserParameters, ArgumentParser<C, ?>> supplier);
    
    default ParserRegistry<C> registerNamedParser(final String name, final ParserDescriptor<C, ?> descriptor) {
        return this.registerNamedParserSupplier(name, parameters -> descriptor.parser());
    }
    
     <A extends Annotation> ParserRegistry<C> registerAnnotationMapper(final Class<A> annotation, final AnnotationMapper<A> mapper);
    
    ParserParameters parseAnnotations(final TypeToken<?> parsingType, final Collection<? extends Annotation> annotations);
    
     <T> Optional<ArgumentParser<C, T>> createParser(final TypeToken<T> type, final ParserParameters parserParameters);
    
     <T> Optional<ArgumentParser<C, T>> createParser(final String name, final ParserParameters parserParameters);
    
    @API(status = API.Status.STABLE)
    void registerSuggestionProvider(final String name, final SuggestionProvider<C> suggestionProvider);
    
    @API(status = API.Status.STABLE)
    Optional<SuggestionProvider<C>> getSuggestionProvider(final String name);
    
    @FunctionalInterface
    @API(status = API.Status.STABLE)
    public interface AnnotationMapper<A extends Annotation>
    {
        ParserParameters mapAnnotation(final A annotation, final TypeToken<?> parsedType);
    }
}
