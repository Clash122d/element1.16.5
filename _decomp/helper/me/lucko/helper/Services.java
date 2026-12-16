// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper;

import me.lucko.helper.internal.LoaderUtils;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import java.util.Optional;
import java.util.Objects;
import javax.annotation.Nonnull;

public final class Services
{
    @Nonnull
    public static <T> T load(@Nonnull final Class<T> clazz) {
        Objects.requireNonNull(clazz, "clazz");
        return get(clazz).orElseThrow(() -> {
            new IllegalStateException("No registration present for service '" + clazz.getName() + "'");
            return;
        });
    }
    
    @Nonnull
    public static <T> Optional<T> get(@Nonnull final Class<T> clazz) {
        Objects.requireNonNull(clazz, "clazz");
        final RegisteredServiceProvider<T> registration = (RegisteredServiceProvider<T>)Bukkit.getServicesManager().getRegistration((Class)clazz);
        if (registration == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(registration.getProvider());
    }
    
    @Nonnull
    public static <T> T provide(@Nonnull final Class<T> clazz, @Nonnull final T instance, @Nonnull final Plugin plugin, @Nonnull final ServicePriority priority) {
        Objects.requireNonNull(clazz, "clazz");
        Objects.requireNonNull(instance, "instance");
        Objects.requireNonNull(plugin, "plugin");
        Objects.requireNonNull(priority, "priority");
        Bukkit.getServicesManager().register((Class)clazz, (Object)instance, plugin, priority);
        return instance;
    }
    
    @Nonnull
    public static <T> T provide(@Nonnull final Class<T> clazz, @Nonnull final T instance, @Nonnull final ServicePriority priority) {
        return provide(clazz, instance, (Plugin)LoaderUtils.getPlugin(), priority);
    }
    
    @Nonnull
    public static <T> T provide(@Nonnull final Class<T> clazz, @Nonnull final T instance) {
        return provide(clazz, instance, ServicePriority.Normal);
    }
    
    private Services() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
