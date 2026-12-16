// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper.parser.KeyedWorldParser;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import org.bukkit.World;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitBrigadierMapper;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
final class PaperBrigadierMappings
{
    private PaperBrigadierMappings() {
    }
    
    static <C> void register(final BukkitBrigadierMapper<C> mapper) {
        final Class<?> keyed = CraftBukkitReflection.findClass("org.bukkit.Keyed");
        if (keyed != null && keyed.isAssignableFrom(World.class)) {
            mapper.mapSimpleNMS((TypeToken<ArgumentParser>)new TypeToken<KeyedWorldParser<C>>() {}, "resource_location", true);
        }
    }
}
