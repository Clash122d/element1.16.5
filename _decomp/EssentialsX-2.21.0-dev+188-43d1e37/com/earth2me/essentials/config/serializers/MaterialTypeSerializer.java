// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config.serializers;

import java.util.function.Predicate;
import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import java.lang.reflect.Type;
import org.bukkit.Material;
import com.earth2me.essentials.libs.configurate.serialize.ScalarSerializer;

public class MaterialTypeSerializer extends ScalarSerializer<Material>
{
    public MaterialTypeSerializer() {
        super(Material.class);
    }
    
    @Override
    public Material deserialize(final Type type, final Object obj) throws SerializationException {
        if (obj instanceof String) {
            return Material.matchMaterial((String)obj);
        }
        return Material.AIR;
    }
    
    @Override
    protected Object serialize(final Material item, final Predicate<Class<?>> typeSupported) {
        if (item == null) {
            return null;
        }
        return item.name();
    }
}
