// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.v1_7;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.Collection;
import java.util.Optional;
import net.minecraft.util.com.mojang.authlib.properties.Property;
import net.minecraft.util.com.mojang.authlib.GameProfile;
import net.skinsrestorer.api.property.SkinProperty;
import org.bukkit.entity.Player;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.bukkit.utils.SkinApplyBukkitAdapter;

public class BukkitLegacyPropertyApplier implements SkinApplyBukkitAdapter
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
            return properties.stream().filter(property -> property.getName().equals("textures")).map(property -> SkinProperty.of(property.getValue(), property.getSignature())).findFirst();
        }
        catch (final ReflectiveOperationException e) {
            this.logger.severe("Failed to get skin property from player " + (Object)player.getName(), e);
            return Optional.empty();
        }
    }
    
    @Inject
    public BukkitLegacyPropertyApplier(final SRLogger logger) {
        this.logger = logger;
    }
}
