// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.async;

import com.google.common.collect.ImmutableList;
import java.util.Objects;
import me.lucko.spark.common.sampler.SamplerMode;
import java.util.Collection;
import me.lucko.spark.common.sampler.async.jfr.JfrReader;

public interface SampleCollector<E extends JfrReader.Event>
{
    Collection<String> initArguments(final AsyncProfilerAccess p0);
    
    Class<E> eventClass();
    
    long measure(final E p0);
    
    SamplerMode getMode();
    
    public static final class Execution implements SampleCollector<JfrReader.ExecutionSample>
    {
        private final int interval;
        
        public Execution(final int interval) {
            this.interval = interval;
        }
        
        @Override
        public Collection<String> initArguments(final AsyncProfilerAccess access) {
            final AsyncProfilerAccess.ProfilingEvent event = access.getProfilingEvent();
            Objects.requireNonNull(event, "event");
            return (Collection<String>)ImmutableList.of((Object)("event=" + event), (Object)("interval=" + this.interval + "us"));
        }
        
        @Override
        public Class<JfrReader.ExecutionSample> eventClass() {
            return JfrReader.ExecutionSample.class;
        }
        
        @Override
        public long measure(final JfrReader.ExecutionSample event) {
            return event.value() * this.interval;
        }
        
        @Override
        public SamplerMode getMode() {
            return SamplerMode.EXECUTION;
        }
    }
    
    public static final class Allocation implements SampleCollector<JfrReader.AllocationSample>
    {
        private final int intervalBytes;
        private final boolean liveOnly;
        
        public Allocation(final int intervalBytes, final boolean liveOnly) {
            this.intervalBytes = intervalBytes;
            this.liveOnly = liveOnly;
        }
        
        public boolean isLiveOnly() {
            return this.liveOnly;
        }
        
        @Override
        public Collection<String> initArguments(final AsyncProfilerAccess access) {
            final AsyncProfilerAccess.ProfilingEvent event = access.getAllocationProfilingEvent();
            Objects.requireNonNull(event, "event");
            final ImmutableList.Builder<String> builder = (ImmutableList.Builder<String>)ImmutableList.builder();
            builder.add((Object)("event=" + event));
            builder.add((Object)("alloc=" + this.intervalBytes));
            if (this.liveOnly) {
                builder.add((Object)"live");
            }
            return (Collection<String>)builder.build();
        }
        
        @Override
        public Class<JfrReader.AllocationSample> eventClass() {
            return JfrReader.AllocationSample.class;
        }
        
        @Override
        public long measure(final JfrReader.AllocationSample event) {
            return event.value();
        }
        
        @Override
        public SamplerMode getMode() {
            return SamplerMode.ALLOCATION;
        }
    }
}
