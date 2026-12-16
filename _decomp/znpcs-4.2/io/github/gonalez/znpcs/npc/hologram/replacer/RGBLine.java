// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.hologram.replacer;

import io.github.gonalez.znpcs.utility.Utils;
import net.md_5.bungee.api.ChatColor;
import java.util.concurrent.ThreadLocalRandom;
import io.github.gonalez.znpcs.configuration.ConfigurationConstants;

public class RGBLine implements LineReplacer
{
    private static final char HEX_COLOR_CHAR = '#';
    private static final int HEX_COLOR_LENGTH = 6;
    
    @Override
    public String make(final String string) {
        String rgbString = string;
        for (int i = 0; i < rgbString.length(); ++i) {
            final char charAt = rgbString.charAt(i);
            if (charAt == '#') {
                final int endIndex = i + 6 + 1;
                boolean success = true;
                final StringBuilder hexCodeStringBuilder = new StringBuilder();
                for (int i2 = i; i2 < endIndex; ++i2) {
                    if (rgbString.length() - 1 < i2) {
                        success = false;
                        break;
                    }
                    final char hexCode = rgbString.charAt(i2);
                    hexCodeStringBuilder.append((ConfigurationConstants.RGB_ANIMATION && hexCode != '#') ? Integer.toHexString(ThreadLocalRandom.current().nextInt(16)) : Character.valueOf(hexCode));
                }
                if (success) {
                    try {
                        rgbString = rgbString.substring(0, i) + ChatColor.of(hexCodeStringBuilder.toString()) + rgbString.substring(endIndex);
                    }
                    catch (final Exception ex) {}
                }
            }
        }
        return rgbString;
    }
    
    @Override
    public boolean isSupported() {
        return Utils.BUKKIT_VERSION > 15;
    }
}
