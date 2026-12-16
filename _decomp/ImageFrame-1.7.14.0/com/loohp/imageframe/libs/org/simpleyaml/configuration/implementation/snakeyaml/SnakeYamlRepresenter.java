// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.snakeyaml;

import com.loohp.imageframe.libs.org.yaml.snakeyaml.representer.Represent;
import java.util.Map;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.serialization.ConfigurationSerialization;
import java.util.LinkedHashMap;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.Node;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.DumperOptions;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.nodes.Tag;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api.QuoteValue;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.serialization.ConfigurationSerializable;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationSection;
import com.loohp.imageframe.libs.org.yaml.snakeyaml.representer.Representer;

public class SnakeYamlRepresenter extends Representer
{
    public SnakeYamlRepresenter() {
        this.multiRepresenters.put(ConfigurationSection.class, new RepresentConfigurationSection());
        this.multiRepresenters.put(ConfigurationSerializable.class, new RepresentConfigurationSerializable());
        this.multiRepresenters.put(QuoteValue.class, new RepresentQuoteValue());
    }
    
    private final class RepresentConfigurationSection extends RepresentMap
    {
        @Override
        public Node representData(final Object data) {
            return super.representData(((ConfigurationSection)data).getValues(false));
        }
    }
    
    private final class RepresentConfigurationSerializable extends RepresentMap
    {
        @Override
        public Node representData(final Object data) {
            final ConfigurationSerializable serializable = (ConfigurationSerializable)data;
            final Map<String, Object> values = new LinkedHashMap<String, Object>();
            values.put("==", ConfigurationSerialization.getAlias(serializable.getClass()));
            values.putAll(serializable.serialize());
            return super.representData(values);
        }
    }
    
    private final class RepresentQuoteValue implements Represent
    {
        @Override
        public Node representData(final Object data) {
            final QuoteValue<?> quoteValue = (QuoteValue<?>)data;
            final DumperOptions.ScalarStyle quoteScalarStyle = SnakeYamlQuoteValue.getQuoteScalarStyle(quoteValue.getQuoteStyle());
            final Object value = quoteValue.getValue();
            if (value == null) {
                return BaseRepresenter.this.representScalar(Tag.NULL, "", quoteScalarStyle);
            }
            final DumperOptions.ScalarStyle defaultScalarStyle = SnakeYamlRepresenter.this.getDefaultScalarStyle();
            SnakeYamlRepresenter.this.setDefaultScalarStyle(quoteScalarStyle);
            final Node node = BaseRepresenter.this.representData(value);
            SnakeYamlRepresenter.this.setDefaultScalarStyle(defaultScalarStyle);
            return node;
        }
    }
}
