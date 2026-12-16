// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.source;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.proto.SparkSamplerProtos;
import java.util.Iterator;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.function.Function;
import java.util.Collection;

public class SourceMetadata
{
    private final String name;
    private final String version;
    private final String author;
    
    public static <T> List<SourceMetadata> gather(final Collection<T> sources, final Function<? super T, String> nameFunction, final Function<? super T, String> versionFunction, final Function<? super T, String> authorFunction) {
        final ImmutableList.Builder<SourceMetadata> builder = (ImmutableList.Builder<SourceMetadata>)ImmutableList.builder();
        for (final T source : sources) {
            final String name = nameFunction.apply(source);
            final String version = versionFunction.apply(source);
            final String author = authorFunction.apply(source);
            final SourceMetadata metadata = new SourceMetadata(name, version, author);
            builder.add((Object)metadata);
        }
        return (List<SourceMetadata>)builder.build();
    }
    
    public SourceMetadata(final String name, final String version, final String author) {
        this.name = name;
        this.version = version;
        this.author = author;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public String getAuthor() {
        return this.author;
    }
    
    public SparkSamplerProtos.SamplerMetadata.SourceMetadata toProto() {
        return ((GeneratedMessageLite.Builder<SparkSamplerProtos.SamplerMetadata.SourceMetadata, BuilderType>)SparkSamplerProtos.SamplerMetadata.SourceMetadata.newBuilder().setName(this.name).setVersion(this.version)).build();
    }
}
