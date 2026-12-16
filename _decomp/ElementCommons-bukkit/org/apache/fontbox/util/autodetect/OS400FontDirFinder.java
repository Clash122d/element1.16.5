// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.util.autodetect;

public class OS400FontDirFinder extends NativeFontDirFinder
{
    @Override
    protected String[] getSearchableDirectories() {
        return new String[] { System.getProperty("user.home") + "/.fonts", "/QIBM/ProdData/OS400/Fonts" };
    }
}
