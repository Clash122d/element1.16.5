// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.jvmti;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Set;

public final class FrameCache
{
    private static Set<String> appPackages;
    private static ThreadLocal<WeakHashMap<Throwable, Frame[]>> cache;
    
    private FrameCache() {
    }
    
    public static void add(final Throwable throwable, final Frame[] frames) {
        final Map<Throwable, Frame[]> weakMap = FrameCache.cache.get();
        weakMap.put(throwable, frames);
    }
    
    public static Frame[] get(final Throwable throwable) {
        final Map<Throwable, Frame[]> weakMap = FrameCache.cache.get();
        return weakMap.get(throwable);
    }
    
    public static boolean shouldCacheThrowable(final Throwable throwable, final int numFrames) {
        if (FrameCache.appPackages.isEmpty()) {
            return false;
        }
        final Map<Throwable, Frame[]> weakMap = FrameCache.cache.get();
        final Frame[] existing = weakMap.get(throwable);
        if (existing != null && numFrames <= existing.length) {
            return false;
        }
        for (final StackTraceElement stackTraceElement : throwable.getStackTrace()) {
            for (final String appFrame : FrameCache.appPackages) {
                if (stackTraceElement.getClassName().startsWith(appFrame)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static void addAppPackage(final String newAppPackage) {
        FrameCache.appPackages.add(newAppPackage);
    }
    
    static void reset() {
        FrameCache.cache.get().clear();
        FrameCache.appPackages.clear();
    }
    
    static {
        FrameCache.appPackages = new HashSet<String>();
        FrameCache.cache = new ThreadLocal<WeakHashMap<Throwable, Frame[]>>() {
            @Override
            protected WeakHashMap<Throwable, Frame[]> initialValue() {
                return new WeakHashMap<Throwable, Frame[]>();
            }
        };
    }
}
