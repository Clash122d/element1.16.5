// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.utils;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.function.Function;
import java.util.Optional;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.GameProfile;
import net.skinsrestorer.api.property.SkinProperty;
import org.bukkit.entity.Player;
import net.skinsrestorer.shared.log.SRLogger;

public class BukkitPropertyApplier implements SkinApplyBukkitAdapter
{
    private final SRLogger logger;
    
    @Override
    public void applyProperty(final Player player, final SkinProperty property) {
        try {
            final GameProfile profile = this.getGameProfile(player, GameProfile.class);
            profile.getProperties().removeAll((Object)"textures");
            profile.getProperties().put((Object)"textures", (Object)new Property("textures", property.getValue(), property.getSignature()));
        }
        catch (final ReflectiveOperationException e) {
            this.logger.severe("Failed to apply skin property to player " + (Object)player.getName(), e);
        }
    }
    
    @Override
    public Optional<SkinProperty> getSkinProperty(final Player player) {
        try {
            final Collection<Property> properties = this.getGameProfile(player, GameProfile.class).getProperties().values();
            return properties.stream().filter(property -> this.getPropertyName(property).equals("textures")).map((Function<? super Property, ? extends SkinProperty>)this::convertToSRProperty).findFirst();
        }
        catch (final ReflectiveOperationException e) {
            this.logger.severe("Failed to get skin property from player " + (Object)player.getName(), e);
            return Optional.empty();
        }
    }
    
    private SkinProperty convertToSRProperty(final Property property) {
        try {
            return SkinProperty.of(property.getValue(), property.getSignature());
        }
        catch (final NoSuchMethodError t) {
            try {
                final Method valueMethod = property.getClass().getMethod("value", (Class<?>[])new Class[0]);
                final Method signatureMethod = property.getClass().getMethod("signature", (Class<?>[])new Class[0]);
                return SkinProperty.of((String)valueMethod.invoke(property, new Object[0]), (String)signatureMethod.invoke(property, new Object[0]));
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    private String getPropertyName(final Property property) {
        try {
            return property.getName();
        }
        catch (final NoSuchMethodError t) {
            try {
                final Method nameMethod = property.getClass().getMethod("name", (Class<?>[])new Class[0]);
                return (String)nameMethod.invoke(property, new Object[0]);
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    @Inject
    public BukkitPropertyApplier(final SRLogger logger) {
        this.logger = logger;
    }
}
