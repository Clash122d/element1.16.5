// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.entity;

import java.util.Iterator;
import com.google.common.collect.Sets;
import java.util.EnumSet;
import java.util.HashMap;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import eu.decentsoftware.holograms.api.utils.Common;
import org.bukkit.entity.EntityType;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import java.util.List;
import java.util.Set;
import eu.decentsoftware.holograms.libs.xseries.XEntityType;
import java.util.Map;

public final class DecentEntityType
{
    private static final Map<String, XEntityType> ENTITY_TYPE_ALIASES;
    private static final Set<XEntityType> ENTITY_TYPE_BLACKLIST;
    private static final Set<XEntityType> ENTITY_TYPES;
    
    public static List<String> getAllowedEntityTypeNames() {
        return DecentEntityType.ENTITY_TYPES.stream().map((Function<? super Object, ?>)DecentEntityType::getBukkitEntityTypeName).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    private static String getBukkitEntityTypeName(final XEntityType xEntityType) {
        final EntityType entityType = xEntityType.get();
        if (entityType != null) {
            return entityType.name();
        }
        return null;
    }
    
    public static boolean isAllowed(final EntityType entityType) {
        return isAllowed(XEntityType.of(entityType));
    }
    
    public static boolean isAllowed(final XEntityType entityType) {
        return !DecentEntityType.ENTITY_TYPE_BLACKLIST.contains(entityType);
    }
    
    @Nullable
    public static EntityType parseEntityType(final String string) {
        if (string == null) {
            return null;
        }
        XEntityType entityType = DecentEntityType.ENTITY_TYPE_ALIASES.get(Common.removeSpacingChars(string).toLowerCase());
        if (entityType == null) {
            entityType = XEntityType.of(string);
        }
        if (entityType != null && isAllowed(entityType)) {
            return entityType.get();
        }
        return null;
    }
    
    @Generated
    private DecentEntityType() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        ENTITY_TYPE_ALIASES = new HashMap<String, XEntityType>();
        ENTITY_TYPES = EnumSet.allOf(XEntityType.class);
        ENTITY_TYPE_BLACKLIST = Sets.newHashSet((Object[])new XEntityType[] { XEntityType.AREA_EFFECT_CLOUD, XEntityType.BLOCK_DISPLAY, XEntityType.EVOKER_FANGS, XEntityType.FALLING_BLOCK, XEntityType.FISHING_BOBBER, XEntityType.GLOW_ITEM_FRAME, XEntityType.INTERACTION, XEntityType.ITEM, XEntityType.ITEM_DISPLAY, XEntityType.ITEM_FRAME, XEntityType.LEASH_KNOT, XEntityType.LIGHTNING_BOLT, XEntityType.MARKER, XEntityType.PAINTING, XEntityType.PLAYER, XEntityType.TEXT_DISPLAY, XEntityType.TNT, XEntityType.UNKNOWN });
        final Set<XEntityType> entity_TYPES = DecentEntityType.ENTITY_TYPES;
        final Set<XEntityType> entity_TYPE_BLACKLIST = DecentEntityType.ENTITY_TYPE_BLACKLIST;
        Objects.requireNonNull(entity_TYPE_BLACKLIST);
        entity_TYPES.removeIf(entity_TYPE_BLACKLIST::contains);
        for (final XEntityType xEntityType : DecentEntityType.ENTITY_TYPES) {
            final String name = getBukkitEntityTypeName(xEntityType);
            if (name != null) {
                DecentEntityType.ENTITY_TYPE_ALIASES.put(Common.removeSpacingChars(name).toLowerCase(), xEntityType);
            }
        }
    }
}
