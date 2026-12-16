// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter;

public class RightCellAlignment extends CellAlignment
{
    public RightCellAlignment() {
    }
    
    public RightCellAlignment(final char paddingCharacter) {
        super(paddingCharacter);
    }
    
    @Override
    public String align(final String data, final int width) {
        if (data.length() > width) {
            return data;
        }
        final int diff = width - data.length();
        return this.createPad(diff) + data;
    }
}
