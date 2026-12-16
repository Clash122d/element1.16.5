// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.Map;

public class HostPortNatMapper implements NatMapper
{
    private Map<String, String> hostsPortMap;
    
    @Override
    public RedisURI map(final RedisURI uri) {
        final String hostPort = this.hostsPortMap.get(uri.getHost() + ":" + uri.getPort());
        if (hostPort == null) {
            return uri;
        }
        final int lastColonIdx = hostPort.lastIndexOf(":");
        final String host = hostPort.substring(0, lastColonIdx);
        final String port = hostPort.substring(lastColonIdx + 1);
        return new RedisURI(uri.getScheme(), host, Integer.valueOf(port));
    }
    
    public void setHostsPortMap(final Map<String, String> hostsPortMap) {
        this.hostsPortMap = hostsPortMap;
    }
}
