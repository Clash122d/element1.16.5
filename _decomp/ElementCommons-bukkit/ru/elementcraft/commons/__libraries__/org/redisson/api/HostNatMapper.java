// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.Map;

public class HostNatMapper implements NatMapper
{
    private Map<String, String> hostsMap;
    
    @Override
    public RedisURI map(final RedisURI uri) {
        final String host = this.hostsMap.get(uri.getHost());
        if (host == null) {
            return uri;
        }
        return new RedisURI(uri.getScheme(), host, uri.getPort());
    }
    
    public void setHostsMap(final Map<String, String> hostsMap) {
        this.hostsMap = hostsMap;
    }
}
