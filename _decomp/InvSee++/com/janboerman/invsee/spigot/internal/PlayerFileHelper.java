// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

public class PlayerFileHelper
{
    private PlayerFileHelper() {
    }
    
    public static boolean isPlayerSaveFile(final String fileName) {
        return fileName.length() == 40 && fileName.endsWith(".dat");
    }
}
