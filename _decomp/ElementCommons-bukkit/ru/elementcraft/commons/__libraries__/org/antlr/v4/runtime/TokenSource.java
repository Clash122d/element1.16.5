// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime;

public interface TokenSource
{
    Token nextToken();
    
    int getLine();
    
    int getCharPositionInLine();
    
    CharStream getInputStream();
    
    String getSourceName();
    
    void setTokenFactory(final TokenFactory<?> p0);
    
    TokenFactory<?> getTokenFactory();
}
