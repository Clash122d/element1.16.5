// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.yaml;

import java.util.Map;
import org.bukkit.configuration.serialization.ConfigurationSerialization;
import java.util.LinkedHashMap;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import be.dieterblancke.configuration.api.Utils;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.nodes.Node;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.representer.SafeRepresenter;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.DumperOptions;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.representer.Representer;

public class YamlRepresenter extends Representer
{
    public YamlRepresenter() {
        super(new DumperOptions());
        this.multiRepresenters.put(YamlSection.class, new SafeRepresenter.RepresentMap() {
            public Node representData(final Object object) {
                final YamlSection section = (YamlSection)object;
                return super.representData((Object)section.self);
            }
        });
        if (Utils.isBukkit()) {
            this.multiRepresenters.put(ConfigurationSerializable.class, new SafeRepresenter.RepresentMap() {
                public Node representData(final Object object) {
                    final ConfigurationSerializable serializable = (ConfigurationSerializable)object;
                    final Map<String, Object> values = new LinkedHashMap<String, Object>();
                    values.put("==", ConfigurationSerialization.getAlias((Class)serializable.getClass()));
                    values.putAll(serializable.serialize());
                    return super.representData((Object)values);
                }
            });
        }
        this.multiRepresenters.put(be.dieterblancke.configuration.serialization.ConfigurationSerializable.class, new SafeRepresenter.RepresentMap() {
            public Node representData(final Object object) {
                final be.dieterblancke.configuration.serialization.ConfigurationSerializable serializable = (be.dieterblancke.configuration.serialization.ConfigurationSerializable)object;
                final Map<String, Object> values = new LinkedHashMap<String, Object>();
                values.put("==", be.dieterblancke.configuration.serialization.ConfigurationSerialization.getAlias(serializable.getClass()));
                values.putAll(serializable.serialize());
                return super.representData((Object)values);
            }
        });
    }
}
