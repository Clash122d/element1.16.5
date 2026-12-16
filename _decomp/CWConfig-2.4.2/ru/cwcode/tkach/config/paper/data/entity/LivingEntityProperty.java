// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.data.entity;

import org.bukkit.entity.Entity;
import java.util.HashMap;
import ru.cwcode.cwutils.collections.CollectionUtils;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.logging.Logger;
import java.util.Map;
import org.bukkit.entity.LivingEntity;
import ru.cwcode.tkach.config.paper.data.AbstractProperty;

public class LivingEntityProperty<V> extends AbstractProperty<LivingEntity, V>
{
    static Map<String, LivingEntityProperty<?>> properties;
    static Logger logger;
    
    protected LivingEntityProperty(final Class<V> type, final BiConsumer<LivingEntity, V> propertySetter) {
        super(type, propertySetter);
    }
    
    public static LivingEntityProperty<?> get(final String key) {
        return LivingEntityProperty.properties.get(key);
    }
    
    public static Map<String, LivingEntityProperty<?>> getProperties() {
        return LivingEntityProperty.properties;
    }
    
    public static void apply(final LivingEntity entity, final Map<String, ?> properties) {
        properties.forEach((key, value) -> {
            final LivingEntityProperty<?> prop = get(key);
            if (prop != null) {
                prop.apply(entity, value);
            }
            else {
                LivingEntityProperty.logger.warning("No such living entity property: %s, available properties: %s".formatted(key, CollectionUtils.toString((List)List.of(properties.keySet()))));
            }
        });
    }
    
    static {
        LivingEntityProperty.properties = new HashMap<String, LivingEntityProperty<?>>();
        LivingEntityProperty.logger = Logger.getLogger(LivingEntityProperty.class.getSimpleName());
        LivingEntityProperty.properties.put("remove_when_far_away", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, LivingEntity::setRemoveWhenFarAway));
        LivingEntityProperty.properties.put("ai", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, LivingEntity::setAI));
        LivingEntityProperty.properties.put("collidable", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, LivingEntity::setCollidable));
        LivingEntityProperty.properties.put("custom_name_visible", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, Entity::setCustomNameVisible));
        LivingEntityProperty.properties.put("can_pickup_items", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, LivingEntity::setCanPickupItems));
        LivingEntityProperty.properties.put("invisible", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, LivingEntity::setInvisible));
        LivingEntityProperty.properties.put("invulnerable", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, Entity::setInvulnerable));
        LivingEntityProperty.properties.put("glowing", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, Entity::setGlowing));
        LivingEntityProperty.properties.put("gravity", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, Entity::setGravity));
        LivingEntityProperty.properties.put("persistent", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, Entity::setPersistent));
        LivingEntityProperty.properties.put("silent", new LivingEntityProperty<Object>((Class<Object>)Boolean.TYPE, Entity::setSilent));
    }
}
