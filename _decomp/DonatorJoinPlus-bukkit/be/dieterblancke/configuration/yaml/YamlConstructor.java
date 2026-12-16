// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.yaml;

import org.bukkit.configuration.serialization.ConfigurationSerialization;
import be.dieterblancke.configuration.api.Utils;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.YAMLException;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.nodes.Node;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.nodes.Tag;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.LoaderOptions;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.constructor.SafeConstructor;

public class YamlConstructor extends SafeConstructor
{
    public YamlConstructor() {
        super(new LoaderOptions());
        this.yamlConstructors.put(Tag.MAP, new CustomObjectConstructor());
    }
    
    private class CustomObjectConstructor extends SafeConstructor.ConstructYamlMap
    {
        private CustomObjectConstructor() {
            super((SafeConstructor)YamlConstructor.this);
        }
        
        public Object construct(final Node node) {
            if (node.isTwoStepsConstruction()) {
                throw new YAMLException("Unexpected mapping structure, node: " + node);
            }
            final Map<?, ?> raw = (Map<?, ?>)super.construct(node);
            if (raw.containsKey("==")) {
                final Map<String, Object> result = new LinkedHashMap<String, Object>(raw.size());
                raw.forEach((key, value) -> result.put(key.toString(), value));
                if (Utils.isBukkit()) {
                    try {
                        return this.deserialize(result, true);
                    }
                    catch (final IllegalArgumentException e) {
                        try {
                            return this.deserialize(result, false);
                        }
                        catch (final IllegalArgumentException ex) {
                            throw new YAMLException("Could not deserialize object", (Throwable)ex);
                        }
                    }
                }
                try {
                    return this.deserialize(result, false);
                }
                catch (final IllegalArgumentException e) {
                    throw new YAMLException("Could not deserialize object", (Throwable)e);
                }
            }
            return raw;
        }
        
        private Object deserialize(final Map<String, Object> result, final boolean bukkit) {
            if (bukkit) {
                return ConfigurationSerialization.deserializeObject((Map)result);
            }
            return be.dieterblancke.configuration.serialization.ConfigurationSerialization.deserializeObject(result);
        }
        
        public void construct2ndStep(final Node node, final Object object) {
            throw new YAMLException("Unexpected mapping structure, node: " + node);
        }
    }
}
