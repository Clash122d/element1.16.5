// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import java.util.function.Supplier;

class BoundedElasticSchedulerSupplier implements Supplier<Scheduler>
{
    static final Logger logger;
    
    @Override
    public Scheduler get() {
        if (Schedulers.DEFAULT_BOUNDED_ELASTIC_ON_VIRTUAL_THREADS) {
            BoundedElasticSchedulerSupplier.logger.warn("Virtual Threads support is not available on the given JVM. Falling back to default BoundedElastic setup");
        }
        return Schedulers.newBoundedElastic(Schedulers.DEFAULT_BOUNDED_ELASTIC_SIZE, Schedulers.DEFAULT_BOUNDED_ELASTIC_QUEUESIZE, "boundedElastic", 60, true);
    }
    
    static {
        logger = Loggers.getLogger(BoundedElasticSchedulerSupplier.class);
    }
}
