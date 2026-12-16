// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.function.BiFunction;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface ParserDescriptor<C, T>
{
    ArgumentParser<C, T> parser();
    
    TypeToken<T> valueType();
    
    default <O> ParserDescriptor<C, O> flatMap(final TypeToken<O> mappedType, final MappedArgumentParser.Mapper<C, T, O> mapper) {
        return parserDescriptor(this.parser().flatMap(mapper), mappedType);
    }
    
    default <O> ParserDescriptor<C, O> flatMap(final Class<O> mappedType, final MappedArgumentParser.Mapper<C, T, O> mapper) {
        return parserDescriptor(this.parser().flatMap(mapper), mappedType);
    }
    
    default <O> ParserDescriptor<C, O> flatMapSuccess(final TypeToken<O> mappedType, final BiFunction<CommandContext<C>, T, CompletableFuture<ArgumentParseResult<O>>> mapper) {
        return parserDescriptor(this.parser().flatMapSuccess(mapper), mappedType);
    }
    
    default <O> ParserDescriptor<C, O> flatMapSuccess(final Class<O> mappedType, final BiFunction<CommandContext<C>, T, CompletableFuture<ArgumentParseResult<O>>> mapper) {
        return parserDescriptor(this.parser().flatMapSuccess(mapper), mappedType);
    }
    
    default <O> ParserDescriptor<C, O> mapSuccess(final TypeToken<O> mappedType, final BiFunction<CommandContext<C>, T, CompletableFuture<O>> mapper) {
        return parserDescriptor(this.parser().mapSuccess(mapper), mappedType);
    }
    
    default <O> ParserDescriptor<C, O> mapSuccess(final Class<O> mappedType, final BiFunction<CommandContext<C>, T, CompletableFuture<O>> mapper) {
        return parserDescriptor(this.parser().mapSuccess(mapper), mappedType);
    }
    
    default <C, T> ParserDescriptor<C, T> of(final ArgumentParser<C, T> parser, final TypeToken<T> valueType) {
        return ParserDescriptorImpl.of(parser, valueType);
    }
    
    default <C, T> ParserDescriptor<C, T> of(final ArgumentParser<C, T> parser, final Class<T> valueType) {
        return ParserDescriptorImpl.of(parser, (TypeToken<T>)TypeToken.get((Class<T>)valueType));
    }
    
    default <C, T> ParserDescriptor<C, T> parserDescriptor(final ArgumentParser<C, T> parser, final TypeToken<T> valueType) {
        return (ParserDescriptor<C, T>)of((ArgumentParser<Object, Object>)parser, (TypeToken<Object>)valueType);
    }
    
    default <C, T> ParserDescriptor<C, T> parserDescriptor(final ArgumentParser<C, T> parser, final Class<T> valueType) {
        return of(parser, (TypeToken<T>)TypeToken.get((Class<T>)valueType));
    }
}
