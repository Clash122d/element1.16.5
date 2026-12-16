// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.configuration;

import de.Keyle.MyPet.api.exceptions.InvalidSkilltreeException;

public interface Try
{
    default void tryToLoad(final String part, final Try loader) {
        try {
            loader.tryLoad();
        }
        catch (final Exception e) {
            throw new InvalidSkilltreeException(part, e);
        }
    }
    
    void tryLoad();
}
