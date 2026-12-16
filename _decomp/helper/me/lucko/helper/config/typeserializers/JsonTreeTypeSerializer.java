// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.typeserializers;

import me.lucko.helper.datatree.ConfigurateDataTree;
import me.lucko.helper.datatree.GsonDataTree;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.gson.JsonElement;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.datatree.DataTree;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;

public final class JsonTreeTypeSerializer implements TypeSerializer<DataTree>
{
    private static final TypeToken<JsonElement> JSON_ELEMENT_TYPE;
    public static final JsonTreeTypeSerializer INSTANCE;
    
    @Override
    public DataTree deserialize(final TypeToken<?> typeToken, final ConfigurationNode node) throws ObjectMappingException {
        return DataTree.from(node.getValue(JsonTreeTypeSerializer.JSON_ELEMENT_TYPE));
    }
    
    @Override
    public void serialize(final TypeToken<?> typeToken, final DataTree dataTree, final ConfigurationNode node) throws ObjectMappingException {
        if (dataTree instanceof GsonDataTree) {
            node.setValue(JsonTreeTypeSerializer.JSON_ELEMENT_TYPE, ((GsonDataTree)dataTree).getElement());
        }
        else {
            if (!(dataTree instanceof ConfigurateDataTree)) {
                throw new ObjectMappingException("Unknown type: " + dataTree.getClass().getName());
            }
            node.setValue(((ConfigurateDataTree)dataTree).getNode());
        }
    }
    
    static {
        JSON_ELEMENT_TYPE = TypeToken.of((Class)JsonElement.class);
        INSTANCE = new JsonTreeTypeSerializer();
    }
}
