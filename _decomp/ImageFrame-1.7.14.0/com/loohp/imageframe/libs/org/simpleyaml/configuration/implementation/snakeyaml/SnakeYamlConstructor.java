// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.snakeyaml;

import com.loohp.imageframe.libs.org.simpleyaml.configuration.serialization.ConfigurationSerialization;
import java.util.LinkedHashMap;
import java.util.Map;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.error.YAMLException;
import java.util.Iterator;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.ScalarNode;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.NodeTuple;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.Node;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.MappingNode;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.Tag;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.constructor.SafeConstructor;

public class SnakeYamlConstructor extends SafeConstructor
{
    public SnakeYamlConstructor() {
        this.yamlConstructors.put(Tag.MAP, new ConstructCustomObject());
    }
    
    public void flattenMapping(final MappingNode node) {
        super.flattenMapping(node);
    }
    
    public Object construct(final Node node) {
        return super.constructObject(node);
    }
    
    protected boolean hasSerializedTypeKey(final MappingNode node) {
        for (final NodeTuple nodeTuple : node.getValue()) {
            final Node keyNode = nodeTuple.getKeyNode();
            if (keyNode instanceof ScalarNode) {
                final String key = ((ScalarNode)keyNode).getValue();
                if (key.equals("==")) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    private final class ConstructCustomObject extends ConstructYamlMap
    {
        @Override
        public Object construct(final Node node) {
            if (node.isTwoStepsConstruction()) {
                throw new YAMLException("Unexpected referential mapping structure. Node: " + node);
            }
            final Map<?, ?> raw = (Map<?, ?>)super.construct(node);
            if (!raw.containsKey("==")) {
                return raw;
            }
            final Map<String, Object> typed = new LinkedHashMap<String, Object>(raw.size());
            for (final Map.Entry<?, ?> entry : raw.entrySet()) {
                typed.put(entry.getKey().toString(), entry.getValue());
            }
            try {
                return ConfigurationSerialization.deserializeObject(typed);
            }
            catch (final IllegalArgumentException ex) {
                throw new YAMLException("Could not deserialize object", ex);
            }
        }
        
        @Override
        public void construct2ndStep(final Node node, final Object object) {
            throw new YAMLException("Unexpected referential mapping structure. Node: " + node);
        }
    }
}
