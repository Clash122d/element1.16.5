// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.property;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public class InputDataResult
{
    private final SkinIdentifier identifier;
    private final SkinProperty property;
    
    public SkinIdentifier getIdentifier() {
        return this.identifier;
    }
    
    public SkinProperty getProperty() {
        return this.property;
    }
    
    private InputDataResult(final SkinIdentifier identifier, final SkinProperty property) {
        this.identifier = identifier;
        this.property = property;
    }
    
    @NotNull
    public static InputDataResult of(final SkinIdentifier identifier, final SkinProperty property) {
        return new InputDataResult(identifier, property);
    }
}
