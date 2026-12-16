// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MetaAttribute;
import java.util.Map;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class ToolingHintContext
{
    private final ConcurrentMap<String, ToolingHint> toolingHintMap;
    
    public ToolingHintContext(final ToolingHintContext baseline) {
        this.toolingHintMap = new ConcurrentHashMap<String, ToolingHint>();
        if (baseline == null) {
            return;
        }
        for (final ToolingHint toolingHint : baseline.toolingHintMap.values()) {
            if (toolingHint.isInheritable()) {
                this.toolingHintMap.put(toolingHint.getName(), toolingHint);
            }
        }
    }
    
    public Collection<ToolingHint> getToolingHints() {
        return this.toolingHintMap.values();
    }
    
    public Iterable<String> getKeys() {
        return (Iterable<String>)this.toolingHintMap.keySet();
    }
    
    public ToolingHint getToolingHint(final String key) {
        return this.toolingHintMap.get(key);
    }
    
    public void add(final ToolingHint toolingHint) {
        this.toolingHintMap.put(toolingHint.getName(), toolingHint);
    }
    
    public Map<String, MetaAttribute> getMetaAttributeMap() {
        final Map<String, MetaAttribute> collectedAttributeMap = new ConcurrentHashMap<String, MetaAttribute>();
        for (final ToolingHint toolingHint : this.toolingHintMap.values()) {
            collectedAttributeMap.put(toolingHint.getName(), toolingHint.asMetaAttribute());
        }
        return collectedAttributeMap;
    }
}
