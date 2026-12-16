// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import java.io.IOException;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonNodeInitializer;

public class RedissonNodeFileConfig extends Config
{
    private int mapReduceWorkers;
    private RedissonNodeInitializer redissonNodeInitializer;
    private Map<String, Integer> executorServiceWorkers;
    
    public RedissonNodeFileConfig() {
        this.mapReduceWorkers = 0;
        this.executorServiceWorkers = new HashMap<String, Integer>();
    }
    
    public RedissonNodeFileConfig(final Config oldConf) {
        super(oldConf);
        this.mapReduceWorkers = 0;
        this.executorServiceWorkers = new HashMap<String, Integer>();
    }
    
    public RedissonNodeFileConfig(final RedissonNodeFileConfig oldConf) {
        super(oldConf);
        this.mapReduceWorkers = 0;
        this.executorServiceWorkers = new HashMap<String, Integer>();
        this.executorServiceWorkers = new HashMap<String, Integer>(oldConf.executorServiceWorkers);
        this.redissonNodeInitializer = oldConf.redissonNodeInitializer;
        this.mapReduceWorkers = oldConf.mapReduceWorkers;
    }
    
    public RedissonNodeFileConfig setMapReduceWorkers(final int mapReduceWorkers) {
        this.mapReduceWorkers = mapReduceWorkers;
        return this;
    }
    
    public int getMapReduceWorkers() {
        return this.mapReduceWorkers;
    }
    
    public RedissonNodeFileConfig setExecutorServiceWorkers(final Map<String, Integer> workers) {
        this.executorServiceWorkers = workers;
        return this;
    }
    
    public Map<String, Integer> getExecutorServiceWorkers() {
        return this.executorServiceWorkers;
    }
    
    public RedissonNodeFileConfig setRedissonNodeInitializer(final RedissonNodeInitializer redissonNodeInitializer) {
        this.redissonNodeInitializer = redissonNodeInitializer;
        return this;
    }
    
    public RedissonNodeInitializer getRedissonNodeInitializer() {
        return this.redissonNodeInitializer;
    }
    
    public static RedissonNodeFileConfig fromJSON(final File file) throws IOException {
        final ConfigSupport support = new ConfigSupport();
        return support.fromJSON(file, RedissonNodeFileConfig.class);
    }
    
    public static RedissonNodeFileConfig fromYAML(final File file) throws IOException {
        final ConfigSupport support = new ConfigSupport();
        return support.fromYAML(file, RedissonNodeFileConfig.class);
    }
}
