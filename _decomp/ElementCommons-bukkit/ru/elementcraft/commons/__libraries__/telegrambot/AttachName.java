// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot;

import java.util.concurrent.atomic.AtomicInteger;

public class AttachName
{
    private static final AtomicInteger counter;
    
    private AttachName() {
    }
    
    public static String next() {
        return "attach" + AttachName.counter.incrementAndGet();
    }
    
    public static void reset() {
        AttachName.counter.set(0);
    }
    
    static {
        counter = new AtomicInteger();
    }
}
