// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import io.micrometer.core.instrument.DistributionSummary;
import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import java.util.Map;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Timer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import io.micrometer.core.instrument.Clock;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.Metrics;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tags;

@Deprecated
final class FluxMetrics<T> extends InternalFluxOperator<T, T>
{
    final String name;
    final Tags tags;
    final MeterRegistry registryCandidate;
    static final String REACTOR_DEFAULT_NAME = "ru.elementcraft.commons.__libraries__.reactor";
    static final String METER_MALFORMED = ".malformed.source";
    static final String METER_SUBSCRIBED = ".subscribed";
    static final String METER_FLOW_DURATION = ".flow.duration";
    static final String METER_ON_NEXT_DELAY = ".onNext.delay";
    static final String METER_REQUESTED = ".requested";
    static final String TAG_KEY_EXCEPTION = "exception";
    static final Tags DEFAULT_TAGS_FLUX;
    static final Tags DEFAULT_TAGS_MONO;
    static final Tag TAG_ON_ERROR;
    static final Tags TAG_ON_COMPLETE;
    static final Tags TAG_ON_COMPLETE_EMPTY;
    static final Tags TAG_CANCEL;
    static final Logger log;
    
    FluxMetrics(final Flux<? extends T> flux) {
        super(flux);
        this.name = resolveName(flux);
        this.tags = resolveTags(flux, FluxMetrics.DEFAULT_TAGS_FLUX);
        this.registryCandidate = Metrics.MicrometerConfiguration.getRegistry();
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new MetricsSubscriber<Object>(actual, this.registryCandidate, Clock.SYSTEM, this.name, this.tags);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static String resolveName(final Publisher<?> source) {
        final Scannable scannable = Scannable.from(source);
        if (!scannable.isScanAvailable()) {
            FluxMetrics.log.warn("Attempting to activate metrics but the upstream is not Scannable. You might want to use `name()` (and optionally `tags()`) right before `metrics()`");
            return "ru.elementcraft.commons.__libraries__.reactor";
        }
        final String nameOrDefault = scannable.name();
        if (scannable.stepName().equals(nameOrDefault)) {
            return "ru.elementcraft.commons.__libraries__.reactor";
        }
        return nameOrDefault;
    }
    
    static Tags resolveTags(final Publisher<?> source, final Tags tags) {
        final Scannable scannable = Scannable.from(source);
        if (scannable.isScanAvailable()) {
            final List<Tag> discoveredTags = scannable.tagsDeduplicated().entrySet().stream().map(e -> Tag.of((String)e.getKey(), (String)e.getValue())).collect((Collector<? super Object, ?, List<Tag>>)Collectors.toList());
            return tags.and((Iterable)discoveredTags);
        }
        return tags;
    }
    
    static void recordCancel(final String name, final Tags commonTags, final MeterRegistry registry, final Timer.Sample flowDuration) {
        final Timer timer = Timer.builder(name + ".flow.duration").tags((Iterable)commonTags.and((Iterable)FluxMetrics.TAG_CANCEL)).description("Times the duration elapsed between a subscription and the cancellation of the sequence").register(registry);
        flowDuration.stop(timer);
    }
    
    static void recordMalformed(final String name, final Tags commonTags, final MeterRegistry registry) {
        registry.counter(name + ".malformed.source", (Iterable)commonTags).increment();
    }
    
    static void recordOnError(final String name, final Tags commonTags, final MeterRegistry registry, final Timer.Sample flowDuration, final Throwable e) {
        final Timer timer = Timer.builder(name + ".flow.duration").tags((Iterable)commonTags.and(new Tag[] { FluxMetrics.TAG_ON_ERROR })).tag("exception", e.getClass().getName()).description("Times the duration elapsed between a subscription and the onError termination of the sequence, with the exception name as a tag.").register(registry);
        flowDuration.stop(timer);
    }
    
    static void recordOnComplete(final String name, final Tags commonTags, final MeterRegistry registry, final Timer.Sample flowDuration) {
        final Timer timer = Timer.builder(name + ".flow.duration").tags((Iterable)commonTags.and((Iterable)FluxMetrics.TAG_ON_COMPLETE)).description("Times the duration elapsed between a subscription and the onComplete termination of a sequence that did emit some elements").register(registry);
        flowDuration.stop(timer);
    }
    
    static void recordOnCompleteEmpty(final String name, final Tags commonTags, final MeterRegistry registry, final Timer.Sample flowDuration) {
        final Timer timer = Timer.builder(name + ".flow.duration").tags((Iterable)commonTags.and((Iterable)FluxMetrics.TAG_ON_COMPLETE_EMPTY)).description("Times the duration elapsed between a subscription and the onComplete termination of a sequence that didn't emit any element").register(registry);
        flowDuration.stop(timer);
    }
    
    static void recordOnSubscribe(final String name, final Tags commonTags, final MeterRegistry registry) {
        Counter.builder(name + ".subscribed").tags((Iterable)commonTags).description("Counts how many Reactor sequences have been subscribed to").register(registry).increment();
    }
    
    static {
        DEFAULT_TAGS_FLUX = Tags.of("type", "Flux");
        DEFAULT_TAGS_MONO = Tags.of("type", "Mono");
        TAG_ON_ERROR = Tag.of("status", "error");
        TAG_ON_COMPLETE = Tags.of(new String[] { "status", "completed", "exception", "" });
        TAG_ON_COMPLETE_EMPTY = Tags.of(new String[] { "status", "completedEmpty", "exception", "" });
        TAG_CANCEL = Tags.of(new String[] { "status", "cancelled", "exception", "" });
        log = Loggers.getLogger(FluxMetrics.class);
    }
    
    static class MetricsSubscriber<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Clock clock;
        final String sequenceName;
        final Tags commonTags;
        final MeterRegistry registry;
        final DistributionSummary requestedCounter;
        final Timer onNextIntervalTimer;
        Timer.Sample subscribeToTerminateSample;
        long lastNextEventNanos;
        boolean done;
        Subscription s;
        
        MetricsSubscriber(final CoreSubscriber<? super T> actual, final MeterRegistry registry, final Clock clock, final String sequenceName, final Tags commonTags) {
            this.lastNextEventNanos = -1L;
            this.actual = actual;
            this.clock = clock;
            this.sequenceName = sequenceName;
            this.commonTags = commonTags;
            this.registry = registry;
            this.onNextIntervalTimer = Timer.builder(sequenceName + ".onNext.delay").tags((Iterable)commonTags).description("Measures delays between onNext signals (or between onSubscribe and first onNext)").register(registry);
            if (!"ru.elementcraft.commons.__libraries__.reactor".equals(sequenceName)) {
                this.requestedCounter = DistributionSummary.builder(sequenceName + ".requested").tags((Iterable)commonTags).description("Counts the amount requested to a named Flux by all subscribers, until at least one requests an unbounded amount").register(registry);
            }
            else {
                this.requestedCounter = null;
            }
        }
        
        @Override
        public final CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public final void cancel() {
            FluxMetrics.recordCancel(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample);
            this.s.cancel();
        }
        
        @Override
        public final void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            if (this.onNextIntervalTimer.count() == 0L) {
                FluxMetrics.recordOnCompleteEmpty(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample);
            }
            else {
                FluxMetrics.recordOnComplete(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample);
            }
            this.actual.onComplete();
        }
        
        @Override
        public final void onError(final Throwable e) {
            if (this.done) {
                FluxMetrics.recordMalformed(this.sequenceName, this.commonTags, this.registry);
                Operators.onErrorDropped(e, this.actual.currentContext());
                return;
            }
            this.done = true;
            FluxMetrics.recordOnError(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample, e);
            this.actual.onError(e);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                FluxMetrics.recordMalformed(this.sequenceName, this.commonTags, this.registry);
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final long last = this.lastNextEventNanos;
            this.lastNextEventNanos = this.clock.monotonicTime();
            this.onNextIntervalTimer.record(this.lastNextEventNanos - last, TimeUnit.NANOSECONDS);
            this.actual.onNext(t);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                FluxMetrics.recordOnSubscribe(this.sequenceName, this.commonTags, this.registry);
                this.subscribeToTerminateSample = Timer.start(this.clock);
                this.lastNextEventNanos = this.clock.monotonicTime();
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public final void request(final long l) {
            if (Operators.validate(l)) {
                if (this.requestedCounter != null) {
                    this.requestedCounter.record((double)l);
                }
                this.s.request(l);
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
}
