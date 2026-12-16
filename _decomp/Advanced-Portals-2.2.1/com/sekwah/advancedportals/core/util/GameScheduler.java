// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.util;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import com.sekwah.advancedportals.shadowed.inject.Singleton;

@Singleton
public final class GameScheduler
{
    private final ArrayList<DelayedGameTickEvent> newTickEvents;
    private final ArrayList<DelayedGameTickEvent> delayedTickEvents;
    
    public GameScheduler() {
        this.newTickEvents = new ArrayList<DelayedGameTickEvent>();
        this.delayedTickEvents = new ArrayList<DelayedGameTickEvent>();
    }
    
    public void tick() {
        this.delayedTickEvents.addAll(this.newTickEvents);
        this.newTickEvents.clear();
        final Iterator<DelayedGameTickEvent> tickEventIterator = this.delayedTickEvents.iterator();
        while (tickEventIterator.hasNext()) {
            final DelayedGameTickEvent event = tickEventIterator.next();
            event.tick();
            if (event.shouldRun()) {
                event.run();
                if (event instanceof DelayedGameIntervalEvent) {
                    continue;
                }
                tickEventIterator.remove();
            }
        }
    }
    
    public void delayedTickEvent(final String name, final Runnable consumer, final int tickDelay) {
        this.newTickEvents.add(new DelayedGameTickEvent(name, consumer, tickDelay));
    }
    
    public void intervalTickEvent(final String name, final Runnable consumer, final int tickDelay, final int interval) {
        this.newTickEvents.add(new DelayedGameIntervalEvent(name, consumer, tickDelay, interval));
    }
    
    public void clearAllEvents() {
        this.newTickEvents.clear();
        this.delayedTickEvents.clear();
    }
    
    public static class DelayedGameTickEvent
    {
        public final String name;
        public final Runnable consumer;
        public int ticks;
        
        public DelayedGameTickEvent(final String name, final Runnable consumer, final int ticks) {
            this.name = name;
            this.consumer = consumer;
            this.ticks = ticks;
        }
        
        public void tick() {
            --this.ticks;
        }
        
        public boolean shouldRun() {
            return this.ticks <= 0;
        }
        
        public void run() {
            this.consumer.run();
        }
    }
    
    public static class DelayedGameIntervalEvent extends DelayedGameTickEvent
    {
        public int interval;
        
        public DelayedGameIntervalEvent(final String name, final Runnable consumer, final int ticks, final int interval) {
            super(name, consumer, ticks);
            this.interval = interval;
        }
        
        @Override
        public void run() {
            this.ticks = this.interval;
            super.run();
        }
    }
}
