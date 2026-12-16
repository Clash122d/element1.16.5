// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

public class ThreadUtil
{
    public static void sleep(final long ms) {
        try {
            Thread.sleep(ms);
        }
        catch (final InterruptedException iex) {
            Thread.currentThread().interrupt();
        }
    }
    
    public static void sleep() {
        try {
            Thread.sleep(Long.MAX_VALUE);
        }
        catch (final InterruptedException iex) {
            Thread.currentThread().interrupt();
        }
    }
    
    public static void wait(final Object obj) {
        synchronized (obj) {
            try {
                obj.wait();
            }
            catch (final InterruptedException inex) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    public static void wait(final Object obj, final long timeout) {
        synchronized (obj) {
            try {
                obj.wait(timeout);
            }
            catch (final InterruptedException inex) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    public static void notify(final Object obj) {
        synchronized (obj) {
            obj.notify();
        }
    }
    
    public static void notifyAll(final Object obj) {
        synchronized (obj) {
            obj.notifyAll();
        }
    }
    
    public static void join(final Thread thread) {
        try {
            thread.join();
        }
        catch (final InterruptedException inex) {
            Thread.currentThread().interrupt();
        }
    }
    
    public static void join(final Thread thread, final long millis) {
        try {
            thread.join(millis);
        }
        catch (final InterruptedException inex) {
            Thread.currentThread().interrupt();
        }
    }
    
    public static void join(final Thread thread, final long millis, final int nanos) {
        try {
            thread.join(millis, nanos);
        }
        catch (final InterruptedException inex) {
            Thread.currentThread().interrupt();
        }
    }
}
