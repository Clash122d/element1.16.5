// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import de.Keyle.MyPet.util.sentry.event.Event;
import java.util.Random;

public class RandomEventSampler implements EventSampler
{
    private double sampleRate;
    private Random random;
    
    public RandomEventSampler(final double sampleRate) {
        this(sampleRate, new Random());
    }
    
    public RandomEventSampler(final double sampleRate, final Random random) {
        this.sampleRate = sampleRate;
        this.random = random;
    }
    
    @Override
    public boolean shouldSendEvent(final Event event) {
        final double randomDouble = this.random.nextDouble();
        return this.sampleRate >= Math.abs(randomDouble);
    }
}
