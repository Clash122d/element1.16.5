// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder;

import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderExpansion;

public class PlaceholderException extends Exception
{
    private final PlaceholderExpansion placeholderExpansion;
    
    public PlaceholderException(final Throwable cause, final PlaceholderExpansion placeholderExpansion) {
        super(cause);
        this.placeholderExpansion = placeholderExpansion;
    }
    
    public PlaceholderExpansion getPlaceholderExpansion() {
        return this.placeholderExpansion;
    }
}
