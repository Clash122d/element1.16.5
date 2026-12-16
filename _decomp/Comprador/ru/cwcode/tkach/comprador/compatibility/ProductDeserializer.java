// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.compatibility;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import java.util.Iterator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.ObjectCodec;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.TreeNode;
import java.util.Map;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonNode;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.comprador.data.Product;
import org.bukkit.Material;
import java.util.LinkedHashMap;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;

public class ProductDeserializer extends JsonDeserializer<LinkedHashMap<Material, Product>>
{
    public LinkedHashMap<Material, Product> deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final LinkedHashMap<Material, Product> result = new LinkedHashMap<Material, Product>();
        final ObjectCodec codec = p.getCodec();
        final JsonNode node = (JsonNode)codec.readTree(p);
        final Iterator<Map.Entry<String, JsonNode>> it = node.fields();
        while (it.hasNext()) {
            final Map.Entry<String, JsonNode> entry = it.next();
            final Material material = Material.valueOf((String)entry.getKey());
            final JsonNode valueNode = entry.getValue();
            Product amount;
            if (valueNode.isNumber()) {
                amount = new Product(valueNode.doubleValue(), 1);
            }
            else {
                amount = (Product)codec.treeToValue((TreeNode)valueNode, (Class)Product.class);
            }
            result.put(material, amount);
        }
        return result;
    }
}
