// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;

interface OptimizableOperator<IN, OUT> extends CorePublisher<IN>
{
    @Nullable
    CoreSubscriber<? super OUT> subscribeOrReturn(final CoreSubscriber<? super IN> p0) throws Throwable;
    
    CorePublisher<? extends OUT> source();
    
    @Nullable
    OptimizableOperator<?, ? extends OUT> nextOptimizableSource();
}
