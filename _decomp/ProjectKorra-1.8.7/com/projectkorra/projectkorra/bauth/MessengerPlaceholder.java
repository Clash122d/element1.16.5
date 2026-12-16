// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.bauth;

import data.BAuthMessengers;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class MessengerPlaceholder extends PlaceholderExpansion
{
    @NotNull
    public String getIdentifier() {
        return "messenger";
    }
    
    @NotNull
    public String getAuthor() {
        return "Soul_KRT";
    }
    
    @NotNull
    public String getVersion() {
        return "1.0";
    }
    
    public String onPlaceholderRequest(final Player player, @NotNull String identifier) {
        if (player == null) {
            return String.valueOf(0);
        }
        identifier = identifier.toUpperCase();
        final BAuthMessengers bAuthMessengers = ProjectKorra.getMessengersService().getBAuthMessengers(player);
        return String.valueOf(bAuthMessengers.getMessengerId(identifier));
    }
}
