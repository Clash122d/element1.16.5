// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.scanner;

import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.tokens.Token;

public interface Scanner
{
    boolean checkToken(final Token.ID... p0);
    
    default boolean checkToken(final Token.ID choice) {
        return this.checkToken(new Token.ID[] { choice });
    }
    
    Token peekToken();
    
    Token getToken();
    
    void resetDocumentIndex();
}
