// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.tracking;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderExpansion;

class NullActivePlaceholder extends ActivePlaceholder
{
    NullActivePlaceholder(@Nullable final PlaceholderExpansion placeholderExpansion) {
        super(placeholderExpansion);
    }
    
    @Nullable
    @Override
    String doComputeReplacement(final Player player, final long currentTick) {
        return null;
    }
    
    @Override
    boolean isIndividual() {
        return false;
    }
}
