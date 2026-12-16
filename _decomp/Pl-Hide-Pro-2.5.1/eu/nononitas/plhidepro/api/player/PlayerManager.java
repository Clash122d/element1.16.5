// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.api.player;

import org.jetbrains.annotations.NotNull;
import eu.nononitas.plhidepro.api.exceptions.PlHidePlayerNotFoundException;
import java.util.UUID;

public interface PlayerManager
{
     <P> boolean isRegistered(final P p0);
    
    boolean isRegistered(final UUID p0);
    
    PlHidePlayer getPlHidePlayer(final UUID p0) throws PlHidePlayerNotFoundException;
    
     <P> PlHidePlayer getPlHidePlayer(@NotNull final P p0) throws PlHidePlayerNotFoundException;
}
