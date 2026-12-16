// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

import java.util.Iterator;
import java.util.concurrent.Executor;

class ProcessorImpl<V> extends AbstractProcessor<V, RegistrationImpl<V>> implements Processor.Iso<V>
{
    ProcessorImpl(final Executor exec) {
        super(exec);
    }
    
    @Override
    public void submit(final V value) {
        if (this.subscriberCount.get() >= 0) {
            boolean handled = false;
            final Iterator<RegistrationImpl<V>> it = (Iterator<RegistrationImpl<V>>)this.registrations.iterator();
            while (it.hasNext()) {
                final RegistrationImpl<V> reg = it.next();
                try {
                    handled = true;
                    reg.submit(value);
                }
                catch (final Exception t) {
                    it.remove();
                    this.subscriberCount.getAndDecrement();
                    reg.subscriber.onError(t);
                }
            }
            if (!handled) {
                final Subscriber<V> fallback = (Subscriber<V>)this.fallbackHandler;
                if (fallback != null) {
                    fallback.submit(value);
                }
            }
        }
    }
    
    @Override
    protected RegistrationImpl<V> createRegistration(final Subscriber<? super V> sub) {
        return new RegistrationImpl<V>(this, sub);
    }
}
