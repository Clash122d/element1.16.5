// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.Collection;
import java.util.ArrayList;
import net.skinsrestorer.shared.config.AdvancedConfig;
import com.velocitypowered.api.util.GameProfile;
import java.util.List;
import net.skinsrestorer.api.event.SkinsRestorerEvent;
import net.skinsrestorer.shared.api.event.SkinApplyEventImpl;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.api.event.EventBusImpl;
import net.skinsrestorer.velocity.wrapper.WrapperVelocity;
import net.skinsrestorer.shadow.configme.SettingsManager;
import com.velocitypowered.api.proxy.Player;
import net.skinsrestorer.shared.api.SkinApplierAccess;

public class SkinApplierVelocity implements SkinApplierAccess<Player>
{
    private final SettingsManager settings;
    private final WrapperVelocity wrapper;
    private final EventBusImpl eventBus;
    
    @Override
    public void applySkin(final Player player, final SkinProperty property) {
        final SkinApplyEventImpl applyEvent = new SkinApplyEventImpl(player, property);
        this.eventBus.callEvent(applyEvent);
        if (applyEvent.isCancelled()) {
            return;
        }
        final SkinProperty appliedProperty = applyEvent.getProperty();
        player.setGameProfileProperties((List)this.updatePropertiesSkin(player.getGameProfileProperties(), appliedProperty));
        this.wrapper.player(player).sendUpdateRequest(((boolean)this.settings.getProperty(AdvancedConfig.FORWARD_TEXTURES)) ? appliedProperty : null);
    }
    
    public GameProfile updateProfileSkin(final GameProfile profile, final SkinProperty property) {
        return new GameProfile(profile.getId(), profile.getName(), (List)this.updatePropertiesSkin(profile.getProperties(), property));
    }
    
    private List<GameProfile.Property> updatePropertiesSkin(final List<GameProfile.Property> original, final SkinProperty property) {
        final List<GameProfile.Property> properties = new ArrayList<GameProfile.Property>(original);
        properties.removeIf(property1 -> property1.getName().equals("textures"));
        properties.add(new GameProfile.Property("textures", property.getValue(), property.getSignature()));
        return properties;
    }
    
    @Inject
    public SkinApplierVelocity(final SettingsManager settings, final WrapperVelocity wrapper, final EventBusImpl eventBus) {
        this.settings = settings;
        this.wrapper = wrapper;
        this.eventBus = eventBus;
    }
}
