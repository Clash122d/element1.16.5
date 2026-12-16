// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import io.micrometer.core.instrument.Timer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import io.micrometer.core.instrument.Clock;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.Metrics;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tags;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

@Deprecated
final class MonoMetricsFuseable<T> extends InternalMonoOperator<T, T> implements Fuseable
{
    final String name;
    final Tags tags;
    final MeterRegistry registryCandidate;
    
    MonoMetricsFuseable(final Mono<? extends T> mono) {
        super(mono);
        this.name = FluxMetrics.resolveName(mono);
        this.tags = FluxMetrics.resolveTags(mono, FluxMetrics.DEFAULT_TAGS_MONO);
        this.registryCandidate = Metrics.MicrometerConfiguration.getRegistry();
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new MetricsFuseableSubscriber<Object>(actual, this.registryCandidate, Clock.SYSTEM, this.name, this.tags);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MetricsFuseableSubscriber<T> extends MonoMetrics.MetricsSubscriber<T> implements Fuseable, QueueSubscription<T>
    {
        int mode;
        @Nullable
        QueueSubscription<T> qs;
        
        MetricsFuseableSubscriber(final CoreSubscriber<? super T> actual, final MeterRegistry registry, final Clock clock, final String sequenceName, final Tags sequenceTags) {
            super(actual, registry, clock, sequenceName, sequenceTags);
        }
        
        @Override
        public void clear() {
            if (this.qs != null) {
                this.qs.clear();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.mode == 2) {
                if (!this.done) {
                    FluxMetrics.recordOnCompleteEmpty(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample);
                }
                this.actual.onComplete();
            }
            else {
                if (this.done) {
                    return;
                }
                this.done = true;
                FluxMetrics.recordOnCompleteEmpty(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample);
                this.actual.onComplete();
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.mode == 2) {
                this.actual.onNext(null);
            }
            else {
                if (this.done) {
                    FluxMetrics.recordMalformed(this.sequenceName, this.commonTags, this.registry);
                    Operators.onNextDropped(t, this.actual.currentContext());
                    return;
                }
                this.done = true;
                FluxMetrics.recordOnComplete(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample);
                this.actual.onNext(t);
                this.actual.onComplete();
            }
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs == null || this.qs.isEmpty();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                FluxMetrics.recordOnSubscribe(this.sequenceName, this.commonTags, this.registry);
                this.subscribeToTerminateSample = Timer.start(this.clock);
                this.qs = Operators.as(s);
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.qs == null) {
                return null;
            }
            try {
                final T v = this.qs.poll();
                if (!this.done) {
                    if (v == null && this.mode == 1) {
                        FluxMetrics.recordOnCompleteEmpty(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample);
                    }
                    else if (v != null) {
                        FluxMetrics.recordOnComplete(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample);
                    }
                }
                this.done = true;
                return v;
            }
            catch (final Throwable e) {
                FluxMetrics.recordOnError(this.sequenceName, this.commonTags, this.registry, this.subscribeToTerminateSample, e);
                throw e;
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            if (this.qs != null) {
                return this.mode = this.qs.requestFusion(mode);
            }
            return 0;
        }
        
        @Override
        public int size() {
            return (this.qs == null) ? 0 : this.qs.size();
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
