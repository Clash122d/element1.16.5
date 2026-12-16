// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.org.fusesource.jansi;

public enum AnsiType
{
    Native("Supports ansi sequences natively"), 
    Unsupported("Ansi sequences are stripped out"), 
    VirtualTerminal("Supported through windows virtual terminal"), 
    Emulation("Emulated through using windows API console commands"), 
    Redirected("The stream is redirected to a file or a pipe");
    
    private final String description;
    
    private AnsiType(final String description) {
        this.description = description;
    }
    
    String getDescription() {
        return this.description;
    }
}
