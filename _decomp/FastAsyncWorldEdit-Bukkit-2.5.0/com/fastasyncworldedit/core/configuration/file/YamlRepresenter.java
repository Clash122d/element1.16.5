// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.configuration.file;

import java.util.Map;
import com.fastasyncworldedit.core.configuration.serialization.ConfigurationSerialization;
import java.util.LinkedHashMap;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import com.fastasyncworldedit.core.configuration.serialization.ConfigurationSerializable;
import com.fastasyncworldedit.core.configuration.ConfigurationSection;
import org.yaml.snakeyaml.representer.Representer;

public class YamlRepresenter extends Representer
{
    public YamlRepresenter() {
        this.multiRepresenters.put(ConfigurationSection.class, new RepresentConfigurationSection());
        this.multiRepresenters.put(ConfigurationSerializable.class, new RepresentConfigurationSerializable());
    }
    
    private class RepresentConfigurationSection extends SafeRepresenter.RepresentMap
    {
        private RepresentConfigurationSection() {
            super((SafeRepresenter)YamlRepresenter.this);
        }
        
        public Node representData(final Object data) {
            return super.representData((Object)((ConfigurationSection)data).getValues(false));
        }
    }
    
    private class RepresentConfigurationSerializable extends SafeRepresenter.RepresentMap
    {
        private RepresentConfigurationSerializable() {
            super((SafeRepresenter)YamlRepresenter.this);
        }
        
        public Node representData(final Object data) {
            final ConfigurationSerializable serializable = (ConfigurationSerializable)data;
            final Map<String, Object> values = new LinkedHashMap<String, Object>();
            values.put("==", ConfigurationSerialization.getAlias(serializable.getClass()));
            values.putAll(serializable.serialize());
            return super.representData((Object)values);
        }
    }
}
