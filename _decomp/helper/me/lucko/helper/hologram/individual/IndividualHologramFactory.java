// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.hologram.individual;

import java.util.List;
import javax.annotation.Nonnull;
import me.lucko.helper.serialize.Position;

public interface IndividualHologramFactory
{
    @Nonnull
    IndividualHologram newHologram(@Nonnull final Position p0, @Nonnull final List<HologramLine> p1);
}
