// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import org.bukkit.MusicInstrument;

public enum CMIMusicInstrument
{
    PONDER, 
    SING, 
    SEEK, 
    FEEL, 
    ADMIRE, 
    CALL, 
    YEARN, 
    DREAM;
    
    public MusicInstrument get() {
        return getByName(this.toString());
    }
    
    public static CMIMusicInstrument get(final String name) {
        for (final CMIMusicInstrument one : values()) {
            if (one.toString().equalsIgnoreCase(name)) {
                return one;
            }
        }
        return null;
    }
    
    public static MusicInstrument getByName(final String name) {
        final String upperCase = name.toUpperCase();
        switch (upperCase) {
            case "PONDER": {
                return MusicInstrument.PONDER;
            }
            case "SING": {
                return MusicInstrument.SING;
            }
            case "SEEK": {
                return MusicInstrument.SEEK;
            }
            case "FEEL": {
                return MusicInstrument.FEEL;
            }
            case "ADMIRE": {
                return MusicInstrument.ADMIRE;
            }
            case "CALL": {
                return MusicInstrument.CALL;
            }
            case "YEARN": {
                return MusicInstrument.YEARN;
            }
            case "DREAM": {
                return MusicInstrument.DREAM;
            }
            default: {
                return null;
            }
        }
    }
}
