// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter;

public class LeftCellAlignment extends CellAlignment
{
    public LeftCellAlignment() {
    }
    
    public LeftCellAlignment(final char paddingCharacter) {
        super(paddingCharacter);
    }
    
    @Override
    public String align(final String data, final int width) {
        if (data.length() > width) {
            return data;
        }
        final int diff = width - data.length();
        return data + this.createPad(diff);
    }
}
