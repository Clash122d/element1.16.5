// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.api;

import net.skinsrestorer.api.property.SkinIdentifier;
import net.skinsrestorer.api.exception.DataRequestException;
import java.util.Optional;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.utils.SRConstants;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.api.storage.SkinStorage;
import net.skinsrestorer.api.storage.PlayerStorage;
import net.skinsrestorer.api.property.SkinApplier;

public class SharedSkinApplier<P> implements SkinApplier<P>
{
    private final Class<P> playerClass;
    private final SkinApplierAccess<P> access;
    private final PlatformWrapper<P> wrapper;
    private final PlayerStorage playerStorage;
    private final SkinStorage skinStorage;
    
    public boolean accepts(final Class<?> playerClass) {
        return this.playerClass.isAssignableFrom(playerClass);
    }
    
    @Override
    public void applySkin(final P player) throws DataRequestException {
        final SRPlayer srPlayer = this.wrapper.convert(player);
        final Optional<SkinProperty> playerSkin = this.playerStorage.getSkinForPlayer(srPlayer.getUniqueId(), srPlayer.getName());
        this.applySkin(player, playerSkin.orElse(SRConstants.EMPTY_SKIN));
    }
    
    @Override
    public void applySkin(final P player, final SkinIdentifier identifier) {
        this.skinStorage.getSkinDataByIdentifier(identifier).ifPresent(property -> this.applySkin(player, property));
    }
    
    @Override
    public void applySkin(final P player, final SkinProperty property) {
        this.access.applySkin(player, property);
    }
    
    public SharedSkinApplier(final Class<P> playerClass, final SkinApplierAccess<P> access, final PlatformWrapper<P> wrapper, final PlayerStorage playerStorage, final SkinStorage skinStorage) {
        this.playerClass = playerClass;
        this.access = access;
        this.wrapper = wrapper;
        this.playerStorage = playerStorage;
        this.skinStorage = skinStorage;
    }
}
