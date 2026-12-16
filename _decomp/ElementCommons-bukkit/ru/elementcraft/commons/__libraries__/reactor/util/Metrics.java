// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util;

import io.micrometer.core.instrument.MeterRegistry;

@Deprecated
public class Metrics
{
    static final boolean isMicrometerAvailable;
    
    @Deprecated
    public static final boolean isInstrumentationAvailable() {
        return Metrics.isMicrometerAvailable;
    }
    
    static {
        boolean micrometer;
        try {
            io.micrometer.core.instrument.Metrics.globalRegistry.getRegistries();
            micrometer = true;
        }
        catch (final Throwable t) {
            micrometer = false;
        }
        isMicrometerAvailable = micrometer;
    }
    
    @Deprecated
    public static class MicrometerConfiguration
    {
        private static MeterRegistry registry;
        
        @Deprecated
        public static MeterRegistry useRegistry(final MeterRegistry registry) {
            final MeterRegistry previous = MicrometerConfiguration.registry;
            MicrometerConfiguration.registry = registry;
            return previous;
        }
        
        @Deprecated
        public static MeterRegistry getRegistry() {
            return MicrometerConfiguration.registry;
        }
        
        static {
            MicrometerConfiguration.registry = (MeterRegistry)io.micrometer.core.instrument.Metrics.globalRegistry;
        }
    }
}
