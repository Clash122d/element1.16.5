// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.utils;

import net.skinsrestorer.shared.utils.FluentList;
import net.skinsrestorer.bukkit.mappings.Mapping1_20_5;
import net.skinsrestorer.bukkit.mappings.Mapping1_20_4;
import net.skinsrestorer.bukkit.mappings.Mapping1_20_2;
import net.skinsrestorer.bukkit.mappings.Mapping1_20;
import net.skinsrestorer.bukkit.mappings.Mapping1_19_4;
import net.skinsrestorer.bukkit.mappings.Mapping1_19_3;
import net.skinsrestorer.bukkit.mappings.Mapping1_19_2;
import net.skinsrestorer.bukkit.mappings.Mapping1_19_1;
import net.skinsrestorer.bukkit.mappings.Mapping1_19;
import net.skinsrestorer.bukkit.mappings.Mapping1_18_2;
import net.skinsrestorer.bukkit.mappings.Mapping1_18;
import java.lang.reflect.Method;
import org.bukkit.UnsafeValues;
import java.util.Optional;
import org.bukkit.Server;
import net.skinsrestorer.bukkit.mappings.IMapping;
import java.util.List;

public class MappingManager
{
    private static final List<IMapping> MAPPINGS;
    
    public static Optional<IMapping> getMapping(final Server server) {
        final String version = getVersion(server);
        return MappingManager.MAPPINGS.stream().filter(mapping -> mapping.getSupportedVersions().contains(version)).findFirst();
    }
    
    public static String getVersion(final Server server) {
        final UnsafeValues craftMagicNumbers = server.getUnsafe();
        try {
            final Method method = craftMagicNumbers.getClass().getMethod("getMappingsVersion", (Class<?>[])new Class[0]);
            return (String)method.invoke(craftMagicNumbers, new Object[0]);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException("Failed to get mappings version", e);
        }
    }
    
    static {
        MAPPINGS = FluentList.of(new Mapping1_18(), new Mapping1_18_2(), new Mapping1_19(), new Mapping1_19_1(), new Mapping1_19_2(), new Mapping1_19_3(), new Mapping1_19_4(), new Mapping1_20(), new Mapping1_20_2(), new Mapping1_20_4(), new Mapping1_20_5());
    }
}
