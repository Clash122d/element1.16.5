// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display.attribute;

import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import com.google.common.collect.Lists;
import me.jasperjh.animatedscoreboard.enums.LineType;
import java.util.List;

public class TagAttributes
{
    private List<ConfigAttribute> values;
    
    public TagAttributes(final LineType type) {
        if (type.hasAttributes()) {
            Collections.addAll(this.values = Lists.newArrayList(), type.getAttributes());
        }
    }
    
    public void applyValue(final String attribute, final String value) {
        this.applyValue(this.getAttribute(attribute), value);
    }
    
    public void applyValue(final ConfigAttribute attribute, final String value) {
        if (value == null || !this.values.contains(attribute)) {
            return;
        }
        attribute.setValue(value);
    }
    
    public ConfigAttribute getAttribute(final String name) {
        for (final ConfigAttribute attribute : this.values) {
            if (attribute.getName().equalsIgnoreCase(name)) {
                return attribute;
            }
        }
        return null;
    }
    
    public String getValue(final String name) {
        final ConfigAttribute attribute = this.getAttribute(name);
        if (attribute != null) {
            return attribute.getValue();
        }
        return null;
    }
    
    public <T> T getParsedValue(final Player player, final String name) {
        final ConfigAttribute attribute = this.getAttribute(name);
        return attribute.getType().parse(player, attribute.getValue(player));
    }
}
