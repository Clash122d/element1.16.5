// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services;

import java.util.function.Function;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.LinkedList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.SideEffectService;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.ConsumerService;
import java.util.Comparator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;

public final class ServiceSpigot<Context, Result>
{
    private final Context context;
    private final ServicePipeline pipeline;
    private final ServiceRepository<Context, Result> repository;
    
    ServiceSpigot(final ServicePipeline pipeline, final Context context, final TypeToken<? extends Service<Context, Result>> type) {
        this.context = context;
        this.pipeline = pipeline;
        this.repository = pipeline.getRepository(type);
    }
    
    public Result complete() throws IllegalStateException, PipelineException {
        final LinkedList<? extends ServiceRepository.ServiceWrapper<? extends Service<Context, Result>>> queue = this.repository.queue();
        queue.sort(null);
        boolean consumerService = false;
        ServiceRepository.ServiceWrapper<? extends Service<Context, Result>> wrapper;
        while ((wrapper = (ServiceRepository.ServiceWrapper)queue.pollLast()) != null) {
            consumerService = (wrapper.implementation() instanceof ConsumerService);
            if (!ServiceFilterHandler.INSTANCE.passes(wrapper, this.context)) {
                continue;
            }
            Result result;
            try {
                result = ((Service<Context, Result>)wrapper.implementation()).handle(this.context);
            }
            catch (final Exception e) {
                throw new PipelineException(String.format("Failed to retrieve result from %s", wrapper), e);
            }
            if (wrapper.implementation() instanceof SideEffectService) {
                if (result == null) {
                    throw new IllegalStateException(String.format("SideEffectService '%s' returned null", wrapper));
                }
                if (result == State.ACCEPTED) {
                    return result;
                }
                continue;
            }
            else {
                if (result != null) {
                    return result;
                }
                continue;
            }
        }
        if (consumerService) {
            return (Result)State.ACCEPTED;
        }
        throw new IllegalStateException("No service consumed the context. This means that the pipeline was not constructed properly.");
    }
    
    public void complete(final BiConsumer<Result, Throwable> consumer) {
        try {
            consumer.accept(this.complete(), null);
        }
        catch (final PipelineException pipelineException) {
            consumer.accept(null, pipelineException.getCause());
        }
        catch (final Exception e) {
            consumer.accept(null, e);
        }
    }
    
    public CompletableFuture<Result> completeAsynchronously() {
        return CompletableFuture.supplyAsync(this::complete, this.pipeline.executor());
    }
    
    public ServicePump<Result> forward() {
        return this.pipeline.pump(this.complete());
    }
    
    public CompletableFuture<ServicePump<Result>> forwardAsynchronously() {
        final CompletableFuture<Result> completeAsynchronously = this.completeAsynchronously();
        final ServicePipeline pipeline = this.pipeline;
        Objects.requireNonNull(pipeline);
        return (CompletableFuture<ServicePump<Result>>)completeAsynchronously.thenApply((Function<? super Result, ?>)pipeline::pump);
    }
}
