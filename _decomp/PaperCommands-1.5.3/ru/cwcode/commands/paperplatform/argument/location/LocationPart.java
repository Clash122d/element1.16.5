// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument.location;

import java.util.Collections;
import java.util.List;
import org.bukkit.Location;

public enum LocationPart
{
    X {
        @Override
        List<String> getSuggestion(final Location loc) {
            return Collections.singletonList(String.valueOf(loc.getX()));
        }
    }, 
    Y {
        @Override
        List<String> getSuggestion(final Location loc) {
            return Collections.singletonList(String.valueOf(loc.getY()));
        }
    }, 
    Z {
        @Override
        List<String> getSuggestion(final Location loc) {
            return Collections.singletonList(String.valueOf(loc.getZ()));
        }
    }, 
    PITCH {
        @Override
        List<String> getSuggestion(final Location loc) {
            return Collections.singletonList(String.valueOf(loc.getPitch()));
        }
    }, 
    YAW {
        @Override
        List<String> getSuggestion(final Location loc) {
            return Collections.singletonList(String.valueOf(loc.getYaw()));
        }
    }, 
    WORLD {
        @Override
        List<String> getSuggestion(final Location loc) {
            return Collections.singletonList(loc.getWorld().getName());
        }
    };
    
    List<String> getSuggestion(final Location loc) {
        return Collections.emptyList();
    }
}
