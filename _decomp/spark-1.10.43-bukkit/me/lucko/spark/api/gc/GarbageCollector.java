// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.api.gc;

public interface GarbageCollector
{
    String name();
    
    long totalCollections();
    
    long totalTime();
    
    double avgTime();
    
    long avgFrequency();
}
