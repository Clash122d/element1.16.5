// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.velocity.platform;

import java.util.List;
import java.util.Iterator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.Collection;
import java.util.HashSet;
import java.util.HashMap;
import java.util.logging.Logger;
import java.io.File;
import java.util.Map;
import com.viaversion.viaversion.configuration.AbstractViaConfig;

public class VelocityViaConfig extends AbstractViaConfig
{
    private int velocityPingInterval;
    private boolean velocityPingSave;
    private Map<String, Integer> velocityServerProtocols;
    
    public VelocityViaConfig(final File folder, final Logger logger) {
        super(new File(folder, "config.yml"), logger);
    }
    
    @Override
    protected void loadFields() {
        super.loadFields();
        this.velocityPingInterval = this.getInt("velocity-ping-interval", 60);
        this.velocityPingSave = this.getBoolean("velocity-ping-save", true);
        this.velocityServerProtocols = this.get("velocity-servers", new HashMap());
    }
    
    @Override
    protected void handleConfig(final Map<String, Object> config) {
        final Map<String, Object> value = config.get("velocity-servers");
        Map<String, Object> servers;
        if (value instanceof Map) {
            final Map velocityServers = servers = value;
        }
        else {
            servers = new HashMap<String, Object>();
        }
        for (final Map.Entry<String, Object> entry : new HashSet(servers.entrySet())) {
            if (!(entry.getValue() instanceof Integer)) {
                final String value2 = entry.getValue();
                if (value2 instanceof String) {
                    final String protocol = value2;
                    final ProtocolVersion found = ProtocolVersion.getClosest(protocol);
                    if (found != null) {
                        servers.put(entry.getKey(), found.getVersion());
                    }
                    else {
                        servers.remove(entry.getKey());
                    }
                }
                else {
                    servers.remove(entry.getKey());
                }
            }
        }
        if (!servers.containsKey("default")) {
            try {
                servers.put("default", VelocityViaInjector.getLowestSupportedProtocolVersion());
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        config.put("velocity-servers", servers);
    }
    
    @Override
    public List<String> getUnsupportedOptions() {
        return VelocityViaConfig.BUKKIT_ONLY_OPTIONS;
    }
    
    public int getVelocityPingInterval() {
        return this.velocityPingInterval;
    }
    
    public boolean isVelocityPingSave() {
        return this.velocityPingSave;
    }
    
    public Map<String, Integer> getVelocityServerProtocols() {
        return this.velocityServerProtocols;
    }
}
