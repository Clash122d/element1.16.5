// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter;

public abstract class CellAlignment
{
    private char paddingCharacter;
    
    protected CellAlignment() {
        this.paddingCharacter = ' ';
    }
    
    protected CellAlignment(final char paddingCharacter) {
        this.paddingCharacter = ' ';
        this.paddingCharacter = paddingCharacter;
    }
    
    public abstract String align(final String p0, final int p1);
    
    public char getPaddingCharacter() {
        return this.paddingCharacter;
    }
    
    protected String createPad(final int size) {
        return new String(new char[size]).replace('\0', this.paddingCharacter);
    }
}
