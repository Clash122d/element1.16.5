// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.profiler;

import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import java.util.List;
import org.by1337.blib.BLib;
import java.util.Comparator;
import java.util.Collection;
import java.util.ArrayList;
import net.kyori.adventure.text.Component;
import java.util.HashMap;
import java.util.Map;

public class Profiler implements IProfiler
{
    private Map<String, MethodInfo> time;
    private Map<String, Long> started;
    
    public Profiler() {
        this.time = new HashMap<String, MethodInfo>();
        this.started = new HashMap<String, Long>();
    }
    
    @Override
    public void start(final String name) {
        this.started.put(name, System.nanoTime());
    }
    
    public void reset() {
        this.time = new HashMap<String, MethodInfo>();
        this.started = new HashMap<String, Long>();
    }
    
    @Override
    public void end(final String name) {
        final long nanoTime = System.nanoTime();
        final Long startTime = this.started.get(name);
        if (startTime == null) {
            throw new IllegalStateException(name + " is not started!");
        }
        final long duration = nanoTime - startTime;
        final MethodInfo methodInfo;
        final MethodInfo info = methodInfo = this.time.computeIfAbsent(name, k -> new MethodInfo());
        methodInfo.time += duration;
        final MethodInfo methodInfo2 = info;
        ++methodInfo2.cals;
    }
    
    @Override
    public Component report() {
        final StringBuilder sb = new StringBuilder("\n");
        final List<Map.Entry<String, MethodInfo>> list = new ArrayList<Map.Entry<String, MethodInfo>>(this.time.entrySet());
        list.sort(Comparator.comparingLong(e -> e.getValue().time));
        for (final Map.Entry<String, MethodInfo> entry : list) {
            final MethodInfo methodInfo = entry.getValue();
            sb.append(entry.getKey()).append(": ").append(methodInfo.getTime()).append(" ms. ").append("cals ").append(methodInfo.getCals()).append(".\n");
        }
        return BLib.getApi().getMessage().componentBuilder(sb.toString());
    }
    
    private class MethodInfo
    {
        long time;
        int cals;
        
        public String getTime() {
            final long time = TimeUnit.NANOSECONDS.toMillis(this.time);
            if (time > 20L) {
                return "&c" + time + "&r";
            }
            if (time > 10L) {
                return "&e" + time + "&r";
            }
            return "&a" + time + "&r";
        }
        
        public String getCals() {
            if (this.cals > 1000) {
                return "&c" + this.cals + "&r";
            }
            if (this.cals > 500) {
                return "&e" + this.cals + "&r";
            }
            return "&a" + this.cals + "&r";
        }
    }
}
