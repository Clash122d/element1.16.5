// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.parser;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import com.mojang.brigadier.StringReader;

final class CloudStringReader extends StringReader
{
    private final CommandInput commandInput;
    
    static CloudStringReader of(final CommandInput commandInput) {
        return new CloudStringReader(commandInput);
    }
    
    private CloudStringReader(final CommandInput commandInput) {
        super(commandInput.input());
        this.commandInput = commandInput;
        super.setCursor(commandInput.cursor());
    }
    
    public void setCursor(final int cursor) {
        super.setCursor(cursor);
        this.commandInput.cursor(cursor);
    }
    
    public char read() {
        super.read();
        return this.commandInput.read();
    }
    
    public void skip() {
        super.skip();
        this.commandInput.moveCursor(1);
    }
}
