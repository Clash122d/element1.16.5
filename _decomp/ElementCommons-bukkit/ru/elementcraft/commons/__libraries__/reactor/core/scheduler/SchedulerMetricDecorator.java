// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.function.Consumer;
import io.micrometer.core.instrument.search.Search;
import java.util.List;
import io.micrometer.core.instrument.binder.jvm.ExecutorServiceMetrics;
import io.micrometer.core.instrument.Tag;
import ru.elementcraft.commons.__libraries__.reactor.util.Metrics;
import java.util.HashMap;
import io.micrometer.core.instrument.MeterRegistry;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Map;
import java.util.WeakHashMap;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.BiFunction;

@Deprecated
final class SchedulerMetricDecorator implements BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>, Disposable
{
    static final String TAG_SCHEDULER_ID = "ru.elementcraft.commons.__libraries__.reactor.scheduler.id";
    static final String METRICS_DECORATOR_KEY = "ru.elementcraft.commons.__libraries__.reactor.metrics.decorator";
    final WeakHashMap<Scheduler, String> seenSchedulers;
    final Map<String, AtomicInteger> schedulerDifferentiator;
    final WeakHashMap<Scheduler, AtomicInteger> executorDifferentiator;
    final MeterRegistry registry;
    
    SchedulerMetricDecorator() {
        this.seenSchedulers = new WeakHashMap<Scheduler, String>();
        this.schedulerDifferentiator = new HashMap<String, AtomicInteger>();
        this.executorDifferentiator = new WeakHashMap<Scheduler, AtomicInteger>();
        this.registry = Metrics.MicrometerConfiguration.getRegistry();
    }
    
    @Override
    public synchronized ScheduledExecutorService apply(final Scheduler scheduler, final ScheduledExecutorService service) {
        final String schedulerName = Scannable.from(scheduler).scanOrDefault(Scannable.Attr.NAME, scheduler.getClass().getName());
        final String schedulerId = this.seenSchedulers.computeIfAbsent(scheduler, s -> {
            final int schedulerDifferentiator = this.schedulerDifferentiator.computeIfAbsent(schedulerName, k -> new AtomicInteger(0)).getAndIncrement();
            String string;
            if (schedulerDifferentiator == 0) {
                string = schedulerName;
            }
            else {
                string = schedulerName + "#" + schedulerDifferentiator;
            }
            return string;
        });
        final String executorId = schedulerId + "-" + this.executorDifferentiator.computeIfAbsent(scheduler, key -> new AtomicInteger(0)).getAndIncrement();
        final Tag[] tags = { Tag.of("ru.elementcraft.commons.__libraries__.reactor.scheduler.id", schedulerId) };
        class MetricsRemovingScheduledExecutorService extends DelegatingScheduledExecutorService
        {
            MetricsRemovingScheduledExecutorService() {
                super(ExecutorServiceMetrics.monitor(SchedulerMetricDecorator.this.registry, val$service, val$executorId, val$tags));
            }
            
            @Override
            public List<Runnable> shutdownNow() {
                this.removeMetrics();
                return super.shutdownNow();
            }
            
            @Override
            public void shutdown() {
                this.removeMetrics();
                super.shutdown();
            }
            
            void removeMetrics() {
                Search.in(SchedulerMetricDecorator.this.registry).tag("name", executorId).meters().forEach(SchedulerMetricDecorator.this.registry::remove);
            }
        }
        return new MetricsRemovingScheduledExecutorService();
    }
    
    @Override
    public void dispose() {
        Search.in(this.registry).tagKeys(new String[] { "ru.elementcraft.commons.__libraries__.reactor.scheduler.id" }).meters().forEach(this.registry::remove);
        this.seenSchedulers.clear();
        this.schedulerDifferentiator.clear();
        this.executorDifferentiator.clear();
    }
}
