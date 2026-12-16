// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.cpu;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import me.neznamy.tab.shared.ErrorManager;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.Map;

public class CPUManager
{
    private final int bufferSizeMillis = 10000;
    private Map<TabFeature, Map<UsageType, Long>> featureUsageCurrent;
    private Map<String, Long> placeholderUsageCurrent;
    private Map<String, Long> bridgePlaceholderUsageCurrent;
    private Map<TabFeature, Integer> packetsCurrent;
    private Map<TabFeature, Map<UsageType, Long>> featureUsagePrevious;
    private Map<String, Long> placeholderUsagePrevious;
    private Map<String, Long> bridgePlaceholderUsagePrevious;
    private Map<TabFeature, Integer> packetsPrevious;
    private ThreadPoolExecutor exe;
    private ErrorManager errorManager;
    
    public CPUManager(final ErrorManager errorManager) {
        this.featureUsageCurrent = new ConcurrentHashMap<TabFeature, Map<UsageType, Long>>();
        this.placeholderUsageCurrent = new ConcurrentHashMap<String, Long>();
        this.bridgePlaceholderUsageCurrent = new ConcurrentHashMap<String, Long>();
        this.packetsCurrent = new ConcurrentHashMap<TabFeature, Integer>();
        this.featureUsagePrevious = new HashMap<TabFeature, Map<UsageType, Long>>();
        this.placeholderUsagePrevious = new HashMap<String, Long>();
        this.bridgePlaceholderUsagePrevious = new HashMap<String, Long>();
        this.packetsPrevious = new ConcurrentHashMap<TabFeature, Integer>();
        this.exe = (ThreadPoolExecutor)Executors.newCachedThreadPool();
        this.errorManager = errorManager;
        this.exe.submit(new Runnable() {
            @Override
            public void run() {
                try {
                    while (true) {
                        Thread.sleep(10000L);
                        CPUManager.this.featureUsagePrevious = CPUManager.this.featureUsageCurrent;
                        CPUManager.this.placeholderUsagePrevious = CPUManager.this.placeholderUsageCurrent;
                        CPUManager.this.bridgePlaceholderUsagePrevious = CPUManager.this.bridgePlaceholderUsageCurrent;
                        CPUManager.this.packetsPrevious = CPUManager.this.packetsCurrent;
                        CPUManager.this.featureUsageCurrent = (Map<TabFeature, Map<UsageType, Long>>)new ConcurrentHashMap();
                        CPUManager.this.placeholderUsageCurrent = (Map<String, Long>)new ConcurrentHashMap();
                        CPUManager.this.bridgePlaceholderUsageCurrent = (Map<String, Long>)new ConcurrentHashMap();
                        CPUManager.this.packetsCurrent = (Map<TabFeature, Integer>)new ConcurrentHashMap();
                    }
                }
                catch (final InterruptedException ex) {}
            }
        });
    }
    
    public String getThreadCount() {
        return this.exe.getActiveCount() + "/" + this.exe.getPoolSize();
    }
    
    public void cancelAllTasks() {
        final ExecutorService old = this.exe;
        this.exe = (ThreadPoolExecutor)Executors.newCachedThreadPool();
        old.shutdownNow();
    }
    
    public void runMeasuredTask(final String errorDescription, final TabFeature feature, final UsageType type, final Runnable task) {
        this.exe.submit(new Runnable() {
            @Override
            public void run() {
                try {
                    final long time = System.nanoTime();
                    task.run();
                    CPUManager.this.addTime(feature, type, System.nanoTime() - time);
                }
                catch (final Throwable t) {
                    CPUManager.this.errorManager.printError("An error occurred when " + errorDescription, t);
                }
            }
        });
    }
    
    public void runTask(final String errorDescription, final Runnable task) {
        this.exe.submit(new Runnable() {
            @Override
            public void run() {
                try {
                    task.run();
                }
                catch (final Throwable t) {
                    CPUManager.this.errorManager.printError("An error occurred when " + errorDescription, t);
                }
            }
        });
    }
    
    public void startRepeatingMeasuredTask(final int intervalMilliseconds, final String errorDescription, final TabFeature feature, final UsageType type, final Runnable task) {
        if (intervalMilliseconds <= 0) {
            return;
        }
        this.exe.submit(new Runnable() {
            @Override
            public void run() {
                long lastLoop = System.currentTimeMillis() - intervalMilliseconds;
                while (true) {
                    try {
                        while (true) {
                            long sleep = intervalMilliseconds - (System.currentTimeMillis() - lastLoop);
                            if (sleep < 0L) {
                                sleep = 0L;
                            }
                            Thread.sleep(sleep);
                            lastLoop = System.currentTimeMillis();
                            final long time = System.nanoTime();
                            task.run();
                            CPUManager.this.addTime(feature, type, System.nanoTime() - time);
                        }
                    }
                    catch (final InterruptedException pluginDisabled) {}
                    catch (final Throwable t) {
                        CPUManager.this.errorManager.printError("An error occurred when " + errorDescription, t);
                        continue;
                    }
                    break;
                }
            }
        });
    }
    
    public void runTaskLater(final int delayMilliseconds, final String errorDescription, final TabFeature feature, final UsageType type, final Runnable task) {
        this.exe.submit(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(delayMilliseconds);
                    final long time = System.nanoTime();
                    task.run();
                    CPUManager.this.addTime(feature, type, System.nanoTime() - time);
                }
                catch (final InterruptedException ex) {}
                catch (final Throwable t) {
                    CPUManager.this.errorManager.printError("An error occurred when " + errorDescription, t);
                }
            }
        });
    }
    
    public Map<String, Float> getPlaceholderUsage() {
        return this.getUsage(this.placeholderUsagePrevious);
    }
    
    public Map<String, Float> getBridgeUsage() {
        return this.getUsage(this.bridgePlaceholderUsagePrevious);
    }
    
    public Map<TabFeature, Integer> getSentPackets() {
        return this.sortByValue(this.packetsPrevious);
    }
    
    private Map<String, Float> getUsage(final Map<String, Long> map) {
        final Map<String, Long> nanoMap = new HashMap<String, Long>();
        for (final Map.Entry<String, Long> nanos : map.entrySet()) {
            final String key = nanos.getKey();
            if (!nanoMap.containsKey(key)) {
                nanoMap.put(key, 0L);
            }
            nanoMap.put(key, nanoMap.get(key) + nanos.getValue());
        }
        final Map<String, Float> percentMap = new HashMap<String, Float>();
        for (final Map.Entry<String, Long> entry : nanoMap.entrySet()) {
            percentMap.put(entry.getKey(), this.nanosToPercent(entry.getValue()));
        }
        return this.sortByValue(percentMap);
    }
    
    public Map<TabFeature, Map<UsageType, Float>> getFeatureUsage() {
        final Map<TabFeature, Map<UsageType, Long>> total = new HashMap<TabFeature, Map<UsageType, Long>>();
        for (final Map.Entry<TabFeature, Map<UsageType, Long>> nanos : this.featureUsagePrevious.entrySet()) {
            final TabFeature key = nanos.getKey();
            if (!total.containsKey(key)) {
                total.put(key, new HashMap<UsageType, Long>());
            }
            final Map<UsageType, Long> usage = total.get(key);
            for (final Map.Entry<UsageType, Long> entry : nanos.getValue().entrySet()) {
                if (!usage.containsKey(entry.getKey())) {
                    usage.put(entry.getKey(), 0L);
                }
                usage.put(entry.getKey(), usage.get(entry.getKey()) + entry.getValue());
            }
        }
        final Map<TabFeature, Map<UsageType, Float>> sorted = new LinkedHashMap<TabFeature, Map<UsageType, Float>>();
        final Iterator<TabFeature> iterator3 = this.sortKeys(total).iterator();
        while (iterator3.hasNext()) {
            final TabFeature key = iterator3.next();
            final Map<UsageType, Long> local = this.sortByValue(total.get(key));
            final Map<UsageType, Float> percent = new LinkedHashMap<UsageType, Float>();
            for (final Map.Entry<UsageType, Long> entry2 : local.entrySet()) {
                percent.put(entry2.getKey(), this.nanosToPercent(entry2.getValue()));
            }
            sorted.put(key, percent);
        }
        return sorted;
    }
    
    private float nanosToPercent(final long nanos) {
        float percent = nanos / 10000.0f / 1000000.0f;
        percent *= 100.0f;
        return percent;
    }
    
    private <K, V extends Comparable<V>> Map<K, V> sortByValue(final Map<K, V> map) {
        final Comparator<K> valueComparator = new Comparator<K>() {
            @Override
            public int compare(final K k1, final K k2) {
                final int compare = map.get(k2).compareTo(map.get(k1));
                if (compare == 0) {
                    return 1;
                }
                return compare;
            }
        };
        final Map<K, V> sortedByValues = new TreeMap<K, V>(valueComparator);
        sortedByValues.putAll((Map<? extends K, ? extends V>)map);
        return sortedByValues;
    }
    
    private <K, L> List<K> sortKeys(final Map<K, Map<L, Long>> map) {
        Map<K, Long> simplified = new LinkedHashMap<K, Long>();
        for (final Map.Entry<K, Map<L, Long>> entry : map.entrySet()) {
            simplified.put(entry.getKey(), this.sumValues((Map<Object, Long>)entry.getValue()));
        }
        simplified = this.sortByValue(simplified);
        final List<K> sortedKeys = new ArrayList<K>();
        for (final K key : simplified.keySet()) {
            sortedKeys.add(key);
        }
        return sortedKeys;
    }
    
    private <K, V> long sumValues(final Map<K, Long> map) {
        long total = 0L;
        for (final Long value : map.values()) {
            total += value;
        }
        return total;
    }
    
    public void addTime(final TabFeature feature, final UsageType type, final long nanoseconds) {
        Map<UsageType, Long> usage = this.featureUsageCurrent.get(feature);
        if (usage == null) {
            usage = new ConcurrentHashMap<UsageType, Long>();
            this.featureUsageCurrent.put(feature, usage);
        }
        if (!usage.containsKey(type)) {
            usage.put(type, 0L);
        }
        final Long current = usage.get(type);
        if (current == null) {
            usage.put(type, nanoseconds);
        }
        else {
            usage.put(type, current + nanoseconds);
        }
    }
    
    public void addPlaceholderTime(final String placeholder, final long nanoseconds) {
        final Long current = this.placeholderUsageCurrent.get(placeholder);
        if (current == null) {
            this.placeholderUsageCurrent.put(placeholder, nanoseconds);
        }
        else {
            this.placeholderUsageCurrent.put(placeholder, current + nanoseconds);
        }
    }
    
    public void addBridgePlaceholderTime(final String placeholder, final long nanoseconds) {
        final Long current = this.bridgePlaceholderUsageCurrent.get(placeholder);
        if (current == null) {
            this.bridgePlaceholderUsageCurrent.put(placeholder, nanoseconds);
        }
        else {
            this.bridgePlaceholderUsageCurrent.put(placeholder, current + nanoseconds);
        }
    }
    
    public void packetSent(final TabFeature feature) {
        final Integer current = this.packetsCurrent.get(feature);
        if (current == null) {
            this.packetsCurrent.put(feature, 1);
        }
        else {
            this.packetsCurrent.put(feature, current + 1);
        }
    }
}
