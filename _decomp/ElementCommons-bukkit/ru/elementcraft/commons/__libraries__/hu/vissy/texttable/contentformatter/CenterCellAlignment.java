// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter;

public class CenterCellAlignment extends CellAlignment
{
    public CenterCellAlignment() {
    }
    
    public CenterCellAlignment(final char paddingCharacter) {
        super(paddingCharacter);
    }
    
    @Override
    public String align(final String data, final int width) {
        if (data.length() > width) {
            return data;
        }
        final int leftPad = (width - data.length()) / 2;
        final int rightPad = width - data.length() - leftPad;
        return this.createPad(leftPad) + data + this.createPad(rightPad);
    }
}
