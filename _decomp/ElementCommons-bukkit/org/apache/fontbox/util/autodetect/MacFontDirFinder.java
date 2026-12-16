// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.util.autodetect;

public class MacFontDirFinder extends NativeFontDirFinder
{
    @Override
    protected String[] getSearchableDirectories() {
        return new String[] { System.getProperty("user.home") + "/Library/Fonts/", "/Library/Fonts/", "/System/Library/Fonts/", "/Network/Library/Fonts/" };
    }
}
