// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.location;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.DoubleParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class LocationCoordinateParser<C> implements ArgumentParser<C, LocationCoordinate>
{
    @Override
    public ArgumentParseResult<LocationCoordinate> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.skipWhitespace().peekString();
        LocationCoordinateType locationCoordinateType;
        if (commandInput.peek() == '^') {
            locationCoordinateType = LocationCoordinateType.LOCAL;
            commandInput.moveCursor(1);
        }
        else if (commandInput.peek() == '~') {
            locationCoordinateType = LocationCoordinateType.RELATIVE;
            commandInput.moveCursor(1);
        }
        else {
            locationCoordinateType = LocationCoordinateType.ABSOLUTE;
        }
        double coordinate;
        try {
            final boolean empty = commandInput.peekString().isEmpty() || commandInput.peek() == ' ';
            coordinate = (empty ? 0.0 : commandInput.readDouble());
            if (commandInput.hasRemainingInput()) {
                commandInput.skipWhitespace();
            }
        }
        catch (final Exception e) {
            return ArgumentParseResult.failure(new DoubleParser.DoubleParseException(input, new DoubleParser<Object>(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY), commandContext));
        }
        return ArgumentParseResult.success(LocationCoordinate.of(locationCoordinateType, coordinate));
    }
}
