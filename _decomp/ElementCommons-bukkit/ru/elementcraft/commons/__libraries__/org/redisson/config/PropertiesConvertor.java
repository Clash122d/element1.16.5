// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import java.util.List;
import java.util.Iterator;
import java.util.Map;
import java.util.Arrays;
import java.util.HashMap;
import java.util.function.Function;
import java.util.Set;

public class PropertiesConvertor
{
    private static final Set<String> LIST_NODES;
    private static final Set<String> CLASS_PROPERTIES;
    
    public static String toYaml(final String suffix, final Iterable<String> propertyNames, final Function<String, String> resolver, final boolean caseSensitive) {
        final Map<String, Object> map = new HashMap<String, Object>();
        for (final String propertyName : propertyNames) {
            if (!propertyName.startsWith(suffix)) {
                continue;
            }
            final List<String> pps = Arrays.asList(propertyName.replace(suffix, "").split("\\."));
            final String value = resolver.apply(propertyName);
            final String name = convertKey(pps.get(0), caseSensitive);
            if (pps.size() == 2) {
                final Map<String, Object> m = map.computeIfAbsent(name, k -> new HashMap());
                final String subName = convertKey(pps.get(1), caseSensitive);
                m.put(subName, value);
            }
            else {
                map.put(name, value);
            }
        }
        final StringBuilder yaml = new StringBuilder();
        for (final Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof Map) {
                yaml.append(entry.getKey()).append(":").append("\n");
                final Map<String, Object> i = entry.getValue();
                for (final Map.Entry<String, Object> subEntry : i.entrySet()) {
                    yaml.append("  ").append(subEntry.getKey()).append(": ");
                    addValue(yaml, subEntry);
                    yaml.append("\n");
                }
            }
            else {
                yaml.append(entry.getKey()).append(": ");
                addValue(yaml, entry);
                yaml.append("\n");
            }
        }
        return yaml.toString();
    }
    
    private static String convertKey(final String key, final boolean caseSensitive) {
        if (!caseSensitive) {
            return key.replace("-", "");
        }
        final String[] parts = key.split("-");
        final StringBuilder builder = new StringBuilder();
        builder.append(parts[0]);
        for (int i = 1; i < parts.length; ++i) {
            builder.append(parts[i].substring(0, 1).toUpperCase(Locale.ENGLISH)).append(parts[i].substring(1));
        }
        return builder.toString();
    }
    
    private static void addValue(final StringBuilder yaml, final Map.Entry<String, Object> subEntry) {
        String value = subEntry.getValue();
        if (value.contains(",") || PropertiesConvertor.LIST_NODES.contains(subEntry.getKey())) {
            for (final String part : value.split(",")) {
                yaml.append("\n  ").append("- \"").append(part.trim()).append("\"");
            }
            return;
        }
        if (PropertiesConvertor.CLASS_PROPERTIES.contains(subEntry.getKey())) {
            value = "!<" + value + "> {}";
        }
        else {
            try {
                Long.parseLong(value);
            }
            catch (final NumberFormatException e) {
                if (!Boolean.parseBoolean(value) && !"null".equals(value)) {
                    value = "\"" + value + "\"";
                }
            }
        }
        yaml.append(value);
    }
    
    static {
        LIST_NODES = new HashSet<String>(Arrays.asList("node-addresses", "nodeaddresses", "slave-addresses", "slaveaddresses", "sentinel-addresses", "sentineladdresses", "addresses"));
        CLASS_PROPERTIES = new HashSet<String>(Arrays.asList("codec", "load-balancer", "loadbalancer", "address-resolver-group-factory", "addressresolvergroupfactory", "netty-hook", "nettyhook", "nat-mapper", "natmapper", "name-mapper", "namemapper", "command-mapper", "commandmapper", "failed-slave-node-detector", "failedSlaveNodeDetector", "connection-listener", "connectionlistener", "credentials-resolver", "credentialsresolver"));
    }
}
