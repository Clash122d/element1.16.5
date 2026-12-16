// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.floodgate;

import java.util.Objects;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.Optional;
import org.geysermc.floodgate.api.player.FloodgatePlayer;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.storage.PlayerStorage;
import net.skinsrestorer.shared.log.SRLogger;
import org.geysermc.floodgate.api.event.skin.SkinApplyEvent;
import java.util.function.Consumer;

public class FloodgateListener implements Consumer<SkinApplyEvent>
{
    final SRLogger logger;
    final PlayerStorage playerStorage;
    
    @Override
    public void accept(final SkinApplyEvent event) {
        final FloodgatePlayer floodgatePlayer = event.player();
        this.logger.debug("Handling Floodgate skin apply for " + (Object)floodgatePlayer.getCorrectUsername() + " (" + floodgatePlayer.getCorrectUniqueId() + ")");
        try {
            final Optional<SkinProperty> optional = this.playerStorage.getSkinForPlayer(floodgatePlayer.getCorrectUniqueId(), floodgatePlayer.getCorrectUsername(), true);
            optional.ifPresent(skinProperty -> event.newSkin((SkinApplyEvent.SkinData)new SkinDataImpl(skinProperty.getValue(), skinProperty.getSignature())));
        }
        catch (final DataRequestException e) {
            this.logger.warning("Failed to get skin for " + (Object)floodgatePlayer.getCorrectUsername() + " (" + floodgatePlayer.getCorrectUniqueId() + ")", e);
        }
    }
    
    @Inject
    public FloodgateListener(final SRLogger logger, final PlayerStorage playerStorage) {
        this.logger = logger;
        this.playerStorage = playerStorage;
    }
    
    private static final class SkinDataImpl implements SkinApplyEvent.SkinData
    {
        final String value;
        final String signature;
        
        SkinDataImpl(final String value, final String signature) {
            this.value = value;
            this.signature = signature;
        }
        
        public String value() {
            return this.value;
        }
        
        public String signature() {
            return this.signature;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof SkinDataImpl)) {
                return false;
            }
            final SkinDataImpl skinDataImpl = (SkinDataImpl)o;
            return Objects.equals(this.value, skinDataImpl.value) && Objects.equals(this.signature, skinDataImpl.signature);
        }
        
        @Override
        public int hashCode() {
            return (0 * 31 + Objects.hashCode(this.value)) * 31 + Objects.hashCode(this.signature);
        }
        
        @Override
        public String toString() {
            return String.format("%s[value=%s, signature=%s]", this.getClass().getSimpleName(), Objects.toString(this.value), Objects.toString(this.signature));
        }
    }
}
