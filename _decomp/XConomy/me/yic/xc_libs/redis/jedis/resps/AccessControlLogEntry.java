// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.LinkedHashMap;
import java.util.Map;
import java.io.Serializable;

public class AccessControlLogEntry implements Serializable
{
    private static final long serialVersionUID = 1L;
    public static final String COUNT = "count";
    public static final String REASON = "reason";
    public static final String CONTEXT = "context";
    public static final String OBJECT = "object";
    public static final String USERNAME = "username";
    public static final String AGE_SECONDS = "age-seconds";
    public static final String CLIENT_INFO = "client-info";
    private long count;
    private final String reason;
    private final String context;
    private final String object;
    private final String username;
    private final String ageSeconds;
    private final Map<String, String> clientInfo;
    private final Map<String, Object> logEntry;
    
    public AccessControlLogEntry(final Map<String, Object> map) {
        this.count = map.get("count");
        this.reason = map.get("reason");
        this.context = map.get("context");
        this.object = map.get("object");
        this.username = map.get("username");
        this.ageSeconds = map.get("age-seconds");
        this.clientInfo = this.getMapFromRawClientInfo(map.get("client-info"));
        this.logEntry = map;
    }
    
    public long getCount() {
        return this.count;
    }
    
    public String getReason() {
        return this.reason;
    }
    
    public String getContext() {
        return this.context;
    }
    
    public String getObject() {
        return this.object;
    }
    
    public String getUsername() {
        return this.username;
    }
    
    public String getAgeSeconds() {
        return this.ageSeconds;
    }
    
    public Map<String, String> getClientInfo() {
        return this.clientInfo;
    }
    
    public Map<String, Object> getlogEntry() {
        return this.logEntry;
    }
    
    private Map<String, String> getMapFromRawClientInfo(final String clientInfo) {
        final String[] entries = clientInfo.split(" ");
        final Map<String, String> clientInfoMap = new LinkedHashMap<String, String>(entries.length);
        for (final String entry : entries) {
            final String[] kvArray = entry.split("=");
            clientInfoMap.put(kvArray[0], (kvArray.length == 2) ? kvArray[1] : "");
        }
        return clientInfoMap;
    }
    
    @Override
    public String toString() {
        return "AccessControlLogEntry{count=" + this.count + ", reason='" + this.reason + '\'' + ", context='" + this.context + '\'' + ", object='" + this.object + '\'' + ", username='" + this.username + '\'' + ", ageSeconds='" + this.ageSeconds + '\'' + ", clientInfo=" + this.clientInfo + '}';
    }
}
