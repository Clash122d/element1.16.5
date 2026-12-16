// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import it.emmerrei.mycommand.utilities.enums.DefaultFontInfo;
import org.bukkit.entity.Player;

public class CenteredMessage
{
    private static final int CENTER_PX = 154;
    
    public static String returnCenteredMessage(final Player player, final String message) {
        if (message == null || message.equals("")) {
            player.sendMessage("");
        }
        int messagePxSize = 0;
        boolean previousCode = false;
        boolean isBold = false;
        char[] charArray;
        for (int length = (charArray = message.toCharArray()).length, i = 0; i < length; ++i) {
            final char c = charArray[i];
            if (c == '§') {
                previousCode = true;
            }
            else if (previousCode) {
                previousCode = false;
                isBold = (c == 'l' || c == 'L');
            }
            else {
                final DefaultFontInfo dFI = DefaultFontInfo.getDefaultFontInfo(c);
                messagePxSize += (isBold ? dFI.getBoldLength() : dFI.getLength());
                ++messagePxSize;
            }
        }
        final int halvedMessageSize = messagePxSize / 2;
        final int toCompensate = 154 - halvedMessageSize;
        final int spaceLength = DefaultFontInfo.SPACE.getLength() + 1;
        int compensated = 0;
        final StringBuilder sb = new StringBuilder();
        while (compensated < toCompensate) {
            sb.append(" ");
            compensated += spaceLength;
        }
        return String.valueOf(sb.toString()) + message;
    }
}
