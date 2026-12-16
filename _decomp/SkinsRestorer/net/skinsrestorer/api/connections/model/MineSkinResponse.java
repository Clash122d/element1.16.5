// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.connections.model;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.api.property.SkinProperty;

public class MineSkinResponse
{
    private final SkinProperty property;
    private final String mineSkinId;
    private final SkinVariant requestedVariant;
    private final SkinVariant generatedVariant;
    
    public SkinProperty getProperty() {
        return this.property;
    }
    
    public String getMineSkinId() {
        return this.mineSkinId;
    }
    
    public SkinVariant getRequestedVariant() {
        return this.requestedVariant;
    }
    
    public SkinVariant getGeneratedVariant() {
        return this.generatedVariant;
    }
    
    private MineSkinResponse(final SkinProperty property, final String mineSkinId, final SkinVariant requestedVariant, final SkinVariant generatedVariant) {
        this.property = property;
        this.mineSkinId = mineSkinId;
        this.requestedVariant = requestedVariant;
        this.generatedVariant = generatedVariant;
    }
    
    @NotNull
    public static MineSkinResponse of(final SkinProperty property, final String mineSkinId, final SkinVariant requestedVariant, final SkinVariant generatedVariant) {
        return new MineSkinResponse(property, mineSkinId, requestedVariant, generatedVariant);
    }
}
