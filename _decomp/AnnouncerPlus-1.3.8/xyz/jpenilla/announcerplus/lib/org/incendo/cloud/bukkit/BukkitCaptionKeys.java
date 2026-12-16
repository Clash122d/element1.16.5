// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import java.util.LinkedList;
import org.apiguardian.api.API;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import java.util.Collection;

public final class BukkitCaptionKeys
{
    private static final Collection<Caption> RECOGNIZED_CAPTIONS;
    public static final Caption ARGUMENT_PARSE_FAILURE_ENCHANTMENT;
    public static final Caption ARGUMENT_PARSE_FAILURE_MATERIAL;
    public static final Caption ARGUMENT_PARSE_FAILURE_OFFLINEPLAYER;
    public static final Caption ARGUMENT_PARSE_FAILURE_PLAYER;
    public static final Caption ARGUMENT_PARSE_FAILURE_WORLD;
    public static final Caption ARGUMENT_PARSE_FAILURE_SELECTOR_UNSUPPORTED;
    public static final Caption ARGUMENT_PARSE_FAILURE_LOCATION_INVALID_FORMAT;
    public static final Caption ARGUMENT_PARSE_FAILURE_LOCATION_MIXED_LOCAL_ABSOLUTE;
    public static final Caption ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_NAMESPACE;
    public static final Caption ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_KEY;
    public static final Caption ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_NEED_NAMESPACE;
    
    private BukkitCaptionKeys() {
    }
    
    private static Caption of(final String key) {
        final Caption caption = Caption.of(key);
        BukkitCaptionKeys.RECOGNIZED_CAPTIONS.add(caption);
        return caption;
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static Collection<Caption> bukkitCaptionKeys() {
        return Collections.unmodifiableCollection((Collection<? extends Caption>)BukkitCaptionKeys.RECOGNIZED_CAPTIONS);
    }
    
    static {
        RECOGNIZED_CAPTIONS = new LinkedList<Caption>();
        ARGUMENT_PARSE_FAILURE_ENCHANTMENT = of("argument.parse.failure.enchantment");
        ARGUMENT_PARSE_FAILURE_MATERIAL = of("argument.parse.failure.material");
        ARGUMENT_PARSE_FAILURE_OFFLINEPLAYER = of("argument.parse.failure.offlineplayer");
        ARGUMENT_PARSE_FAILURE_PLAYER = of("argument.parse.failure.player");
        ARGUMENT_PARSE_FAILURE_WORLD = of("argument.parse.failure.world");
        ARGUMENT_PARSE_FAILURE_SELECTOR_UNSUPPORTED = of("argument.parse.failure.selector.unsupported");
        ARGUMENT_PARSE_FAILURE_LOCATION_INVALID_FORMAT = of("argument.parse.failure.location.invalid_format");
        ARGUMENT_PARSE_FAILURE_LOCATION_MIXED_LOCAL_ABSOLUTE = of("argument.parse.failure.location.mixed_local_absolute");
        ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_NAMESPACE = of("argument.parse.failure.namespacedkey.namespace");
        ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_KEY = of("argument.parse.failure.namespacedkey.key");
        ARGUMENT_PARSE_FAILURE_NAMESPACED_KEY_NEED_NAMESPACE = of("argument.parse.failure.namespacedkey.need_namespace");
    }
}
