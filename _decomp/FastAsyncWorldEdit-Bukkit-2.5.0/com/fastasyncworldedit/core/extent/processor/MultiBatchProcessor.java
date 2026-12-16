// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.fastasyncworldedit.core.util.StringMan;
import java.util.function.Predicate;
import java.util.Objects;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.MultiFuture;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.Fawe;
import java.util.concurrent.Future;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Collections;
import java.util.Set;
import java.util.HashMap;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import java.util.concurrent.ConcurrentHashMap;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.queue.Filter;
import java.util.Map;
import com.google.common.cache.LoadingCache;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public class MultiBatchProcessor implements IBatchProcessor
{
    private static final Logger LOGGER;
    private final LoadingCache<Class<?>, Map<Long, Filter>> classToThreadIdToFilter;
    private boolean[] faweExceptionReasonsUsed;
    private IBatchProcessor[] processors;
    private int lastException;
    private int exceptionCount;
    
    public MultiBatchProcessor(final IBatchProcessor... processors) {
        this.classToThreadIdToFilter = (LoadingCache<Class<?>, Map<Long, Filter>>)FaweCache.INSTANCE.createCache(ConcurrentHashMap::new);
        this.faweExceptionReasonsUsed = new boolean[FaweException.Type.values().length];
        this.lastException = Integer.MIN_VALUE;
        this.exceptionCount = 0;
        this.processors = processors;
    }
    
    public static IBatchProcessor of(final IBatchProcessor... processors) {
        final ArrayList<IBatchProcessor> list = new ArrayList<IBatchProcessor>();
        for (final IBatchProcessor processor : processors) {
            if (processor instanceof final MultiBatchProcessor multiBatchProcessor) {
                list.addAll(Arrays.asList(multiBatchProcessor.processors));
            }
            else if (!(processor instanceof EmptyBatchProcessor)) {
                list.add(processor);
            }
        }
        return switch (list.size()) {
            case 0 -> EmptyBatchProcessor.getInstance();
            case 1 -> list.get(0);
            default -> new MultiBatchProcessor((IBatchProcessor[])list.toArray(new IBatchProcessor[0]));
        };
    }
    
    public void addBatchProcessor(final IBatchProcessor processor) {
        final List<IBatchProcessor> processors = new ArrayList<IBatchProcessor>(Arrays.asList(this.processors));
        processors.add(processor);
        this.processors = processors.toArray(new IBatchProcessor[0]);
    }
    
    public List<IBatchProcessor> getBatchProcessors() {
        return Arrays.asList(this.processors);
    }
    
    public void removeBatchProcessor(final IBatchProcessor processor) {
        final List<IBatchProcessor> processors = new ArrayList<IBatchProcessor>(Arrays.asList(this.processors));
        processors.remove(processor);
        this.processors = processors.toArray(new IBatchProcessor[0]);
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final Map<Integer, Set<IBatchProcessor>> ordered = new HashMap<Integer, Set<IBatchProcessor>>();
        IChunkSet chunkSet = set;
        for (final IBatchProcessor processor : this.processors) {
            if (processor.getScope() != ProcessorScope.ADDING_BLOCKS) {
                ordered.merge(processor.getScope().intValue(), new HashSet<IBatchProcessor>(Collections.singleton(processor)), (existing, theNew) -> {
                    existing.add(processor);
                    return existing;
                });
            }
            else {
                chunkSet = this.processSet(processor, chunk, get, chunkSet);
            }
        }
        if (ordered.size() > 0) {
            for (int i = 1; i <= 4; ++i) {
                final Set<IBatchProcessor> processors = ordered.get(i);
                if (processors != null) {
                    for (final IBatchProcessor processor : processors) {
                        chunkSet = this.processSet(processor, chunk, get, chunkSet);
                        if (chunkSet == null) {
                            return null;
                        }
                    }
                }
            }
        }
        return chunkSet;
    }
    
    @Nullable
    private IChunkSet processSet(final IBatchProcessor processor, final IChunk chunk, final IChunkGet get, IChunkSet chunkSet) {
        if (processor instanceof final Filter filter) {
            chunkSet = ((Map)this.classToThreadIdToFilter.getUnchecked((Object)processor.getClass())).computeIfAbsent(Thread.currentThread().getId(), k -> filter.fork()).processSet(chunk, get, chunkSet);
        }
        else {
            chunkSet = processor.processSet(chunk, get, chunkSet);
        }
        return chunkSet;
    }
    
    @Override
    public Future<?> postProcessSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final List<Future<?>> futures = new ArrayList<Future<?>>();
        for (final IBatchProcessor processor : this.processors) {
            try {
                if (processor.getScope() == ProcessorScope.READING_SET_BLOCKS) {
                    futures.add(processor.postProcessSet(chunk, get, set));
                }
            }
            catch (final Throwable e) {
                if (e instanceof final FaweException ex2) {
                    Fawe.handleFaweException(this.faweExceptionReasonsUsed, ex2, MultiBatchProcessor.LOGGER);
                }
                else if (e.getCause() instanceof final FaweException ex) {
                    Fawe.handleFaweException(this.faweExceptionReasonsUsed, ex, MultiBatchProcessor.LOGGER);
                }
                else {
                    final String message = e.getMessage();
                    final int hash = (message != null) ? message.hashCode() : 0;
                    if (this.lastException != hash) {
                        this.lastException = hash;
                        this.exceptionCount = 0;
                        MultiBatchProcessor.LOGGER.catching(e);
                    }
                    else if (this.exceptionCount < Settings.settings().QUEUE.PARALLEL_THREADS) {
                        ++this.exceptionCount;
                        MultiBatchProcessor.LOGGER.warn(message);
                    }
                }
            }
        }
        return new MultiFuture(futures);
    }
    
    @Override
    public void postProcess(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        for (final IBatchProcessor processor : this.processors) {
            try {
                if (processor.getScope() == ProcessorScope.READING_SET_BLOCKS) {
                    processor.postProcess(chunk, get, set);
                }
            }
            catch (final Throwable e) {
                if (e instanceof final FaweException ex2) {
                    Fawe.handleFaweException(this.faweExceptionReasonsUsed, ex2, MultiBatchProcessor.LOGGER);
                }
                else if (e.getCause() instanceof final FaweException ex) {
                    Fawe.handleFaweException(this.faweExceptionReasonsUsed, ex, MultiBatchProcessor.LOGGER);
                }
                else {
                    final String message = e.getMessage();
                    final int hash = (message != null) ? message.hashCode() : 0;
                    if (this.lastException != hash) {
                        this.lastException = hash;
                        this.exceptionCount = 0;
                        MultiBatchProcessor.LOGGER.catching(e);
                    }
                    else if (this.exceptionCount < Settings.settings().QUEUE.PARALLEL_THREADS) {
                        ++this.exceptionCount;
                        MultiBatchProcessor.LOGGER.warn(message);
                    }
                }
            }
        }
    }
    
    @Override
    public boolean processGet(final int chunkX, final int chunkZ) {
        for (final IBatchProcessor processor : this.processors) {
            if (!processor.processGet(chunkX, chunkZ)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public Extent construct(Extent child) {
        for (final IBatchProcessor processor : this.processors) {
            child = processor.construct(child);
        }
        return child;
    }
    
    @Override
    public <T extends IBatchProcessor> IBatchProcessor remove(final Class<T> clazz) {
        final ArrayList<IBatchProcessor> list2;
        final ArrayList<IBatchProcessor> list = list2 = new ArrayList<IBatchProcessor>(Arrays.asList(this.processors));
        Objects.requireNonNull(clazz);
        list2.removeIf(clazz::isInstance);
        return of((IBatchProcessor[])list.toArray(new IBatchProcessor[0]));
    }
    
    @Override
    public IBatchProcessor join(final IBatchProcessor other) {
        if (other instanceof final MultiBatchProcessor multiBatchProcessor) {
            for (final IBatchProcessor processor : multiBatchProcessor.processors) {
                this.addBatchProcessor(processor);
            }
        }
        else {
            this.addBatchProcessor(other);
        }
        return this;
    }
    
    @Override
    public IBatchProcessor joinPost(final IBatchProcessor other) {
        if (other instanceof final MultiBatchProcessor multiBatchProcessor) {
            for (final IBatchProcessor processor : multiBatchProcessor.processors) {
                this.addBatchProcessor(processor);
            }
        }
        else {
            this.addBatchProcessor(other);
        }
        return this;
    }
    
    @Override
    public void flush() {
        for (final IBatchProcessor processor : this.processors) {
            processor.flush();
        }
    }
    
    @Override
    public String toString() {
        return super.toString() + "{" + StringMan.join(this.processors, ",");
    }
    
    @Override
    public ProcessorScope getScope() {
        int scope = 0;
        for (final IBatchProcessor processor : this.processors) {
            scope = Math.max(scope, processor.getScope().intValue());
        }
        return ProcessorScope.valueOf(0);
    }
    
    public void setFaweExceptionArray(final boolean[] faweExceptionReasonsUsed) {
        this.faweExceptionReasonsUsed = faweExceptionReasonsUsed;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
