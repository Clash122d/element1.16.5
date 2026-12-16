// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.LinkedHashMap;
import me.yic.xc_libs.redis.jedis.BuilderFactory;
import java.util.List;
import me.yic.xc_libs.redis.jedis.Builder;
import java.util.Map;

public class FunctionStats
{
    private final Map<String, Object> runningScript;
    private final Map<String, Map<String, Object>> engines;
    public static final Builder<FunctionStats> FUNCTION_STATS_BUILDER;
    
    public FunctionStats(final Map<String, Object> script, final Map<String, Map<String, Object>> engines) {
        this.runningScript = script;
        this.engines = engines;
    }
    
    public Map<String, Object> getRunningScript() {
        return this.runningScript;
    }
    
    public Map<String, Map<String, Object>> getEngines() {
        return this.engines;
    }
    
    static {
        FUNCTION_STATS_BUILDER = new Builder<FunctionStats>() {
            @Override
            public FunctionStats build(final Object data) {
                final List<Object> superMapList = (List<Object>)data;
                final Map<String, Object> runningScriptMap = (superMapList.get(1) == null) ? null : BuilderFactory.ENCODED_OBJECT_MAP.build(superMapList.get(1));
                final List<Object> enginesList = superMapList.get(3);
                final Map<String, Map<String, Object>> enginesMap = new LinkedHashMap<String, Map<String, Object>>(enginesList.size() / 2);
                for (int i = 0; i < enginesList.size(); i += 2) {
                    enginesMap.put(BuilderFactory.STRING.build(enginesList.get(i)), BuilderFactory.ENCODED_OBJECT_MAP.build(enginesList.get(i + 1)));
                }
                return new FunctionStats(runningScriptMap, enginesMap);
            }
        };
    }
}
