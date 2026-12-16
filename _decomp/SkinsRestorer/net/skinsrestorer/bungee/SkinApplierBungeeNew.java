// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee;

import java.util.Arrays;
import java.util.Optional;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import java.lang.reflect.Field;
import net.md_5.bungee.connection.LoginResult;
import net.md_5.bungee.protocol.Property;
import net.skinsrestorer.api.property.SkinProperty;
import net.md_5.bungee.connection.InitialHandler;

public class SkinApplierBungeeNew implements SkinApplyBungeeAdapter
{
    @Override
    public void applyToHandler(final InitialHandler handler, final SkinProperty textures) {
        final LoginResult profile = handler.getLoginProfile();
        final Property[] newProps = { new Property("textures", textures.getValue(), textures.getSignature()) };
        if (profile == null) {
            try {
                final Field field = InitialHandler.class.getDeclaredField("loginProfile");
                field.setAccessible(true);
                field.set(handler, new LoginResult((String)null, (String)null, newProps));
            }
            catch (final NoSuchFieldException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        else {
            profile.setProperties(newProps);
        }
    }
    
    @Override
    public Optional<SkinProperty> getSkinProperty(final ProxiedPlayer player) {
        final Property[] props = ((InitialHandler)player.getPendingConnection()).getLoginProfile().getProperties();
        if (props == null) {
            return Optional.empty();
        }
        return Arrays.stream(props).filter(property -> property.getName().equals("textures")).map(property -> SkinProperty.of(property.getValue(), property.getSignature())).findFirst();
    }
}
