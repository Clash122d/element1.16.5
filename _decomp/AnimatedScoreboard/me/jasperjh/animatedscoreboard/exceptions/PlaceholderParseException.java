// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.exceptions;

import java.text.MessageFormat;
import org.bukkit.entity.Player;

public class PlaceholderParseException extends Exception
{
    public PlaceholderParseException(final String plugin, final String line, final Player player, final Throwable cause) {
        super(MessageFormat.format("{0} caused an error while parsing line \"{1}\" for {2}. This is not an issue with AnimatedScoreboard and should instead be fixed by the maintainer of the placeholder pack you are trying to use.", plugin, line.replace('§', '&'), player.getName()), cause);
    }
}
