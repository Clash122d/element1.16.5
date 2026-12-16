// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import net.skinsrestorer.api.property.SkinProperty;

public class SRConstants
{
    public static final SkinProperty EMPTY_SKIN;
    public static final String MESSAGE_CHANNEL = "sr:messagechannel";
    public static final String DATE_FORMAT = "dd MMMM yyyy HH:mm:ss";
    
    static {
        EMPTY_SKIN = SkinProperty.of("", "");
    }
}
