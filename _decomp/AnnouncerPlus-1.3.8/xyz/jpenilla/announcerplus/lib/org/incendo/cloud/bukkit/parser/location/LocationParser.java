// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.location;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.IntegerParser;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.World;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.command.BlockCommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCommandContextKeys;
import org.bukkit.command.CommandSender;
import java.util.function.Supplier;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.Range;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import org.bukkit.Location;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class LocationParser<C> implements ArgumentParser<C, Location>, BlockingSuggestionProvider.Strings<C>
{
    private static final Range<Integer> SUGGESTION_RANGE;
    private final LocationCoordinateParser<C> locationCoordinateParser;
    
    public LocationParser() {
        this.locationCoordinateParser = new LocationCoordinateParser<C>();
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, Location> locationParser() {
        return ParserDescriptor.of((ArgumentParser<C, Location>)new LocationParser<C>(), Location.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, Location> locationComponent() {
        return CommandComponent.builder().parser(locationParser());
    }
    
    @Override
    public ArgumentParseResult<Location> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        if (commandInput.remainingTokens() < 3) {
            return ArgumentParseResult.failure(new LocationParseException(commandContext, LocationParseException.FailureReason.WRONG_FORMAT, commandInput.remainingInput()));
        }
        final LocationCoordinate[] coordinates = new LocationCoordinate[3];
        for (int i = 0; i < 3; ++i) {
            if (commandInput.peekString().isEmpty()) {
                return ArgumentParseResult.failure(new LocationParseException(commandContext, LocationParseException.FailureReason.WRONG_FORMAT, commandInput.remainingInput()));
            }
            final ArgumentParseResult<LocationCoordinate> coordinate = this.locationCoordinateParser.parse(commandContext, commandInput);
            if (coordinate.failure().isPresent()) {
                return ArgumentParseResult.failure(coordinate.failure().get());
            }
            coordinates[i] = coordinate.parsedValue().orElseThrow((Supplier<? extends Throwable>)NullPointerException::new);
        }
        final CommandSender bukkitSender = commandContext.get(BukkitCommandContextKeys.BUKKIT_COMMAND_SENDER);
        Location originalLocation;
        if (bukkitSender instanceof BlockCommandSender) {
            originalLocation = ((BlockCommandSender)bukkitSender).getBlock().getLocation();
        }
        else if (bukkitSender instanceof Entity) {
            originalLocation = ((Entity)bukkitSender).getLocation();
        }
        else if (Bukkit.getWorlds().isEmpty()) {
            originalLocation = new Location((World)null, 0.0, 0.0, 0.0);
        }
        else {
            originalLocation = new Location((World)Bukkit.getWorlds().get(0), 0.0, 0.0, 0.0);
        }
        if (coordinates[0].type() == LocationCoordinateType.LOCAL != (coordinates[1].type() == LocationCoordinateType.LOCAL) || coordinates[0].type() == LocationCoordinateType.LOCAL != (coordinates[2].type() == LocationCoordinateType.LOCAL)) {
            return ArgumentParseResult.failure(new LocationParseException(commandContext, LocationParseException.FailureReason.MIXED_LOCAL_ABSOLUTE, ""));
        }
        if (coordinates[0].type() == LocationCoordinateType.ABSOLUTE) {
            originalLocation.setX(coordinates[0].coordinate());
        }
        else if (coordinates[0].type() == LocationCoordinateType.RELATIVE) {
            originalLocation.add(coordinates[0].coordinate(), 0.0, 0.0);
        }
        if (coordinates[1].type() == LocationCoordinateType.ABSOLUTE) {
            originalLocation.setY(coordinates[1].coordinate());
        }
        else if (coordinates[1].type() == LocationCoordinateType.RELATIVE) {
            originalLocation.add(0.0, coordinates[1].coordinate(), 0.0);
        }
        if (coordinates[2].type() == LocationCoordinateType.ABSOLUTE) {
            originalLocation.setZ(coordinates[2].coordinate());
        }
        else {
            if (coordinates[2].type() != LocationCoordinateType.RELATIVE) {
                final Vector declaredPos = new Vector(coordinates[0].coordinate(), coordinates[1].coordinate(), coordinates[2].coordinate());
                return ArgumentParseResult.success(toLocalSpace(originalLocation, declaredPos));
            }
            originalLocation.add(0.0, 0.0, coordinates[2].coordinate());
        }
        return ArgumentParseResult.success(originalLocation);
    }
    
    static Location toLocalSpace(final Location originalLocation, final Vector declaredPos) {
        final double cosYaw = Math.cos(toRadians(originalLocation.getYaw() + 90.0f));
        final double sinYaw = Math.sin(toRadians(originalLocation.getYaw() + 90.0f));
        final double cosPitch = Math.cos(toRadians(-originalLocation.getPitch()));
        final double sinPitch = Math.sin(toRadians(-originalLocation.getPitch()));
        final double cosNegYaw = Math.cos(toRadians(-originalLocation.getPitch() + 90.0f));
        final double sinNegYaw = Math.sin(toRadians(-originalLocation.getPitch() + 90.0f));
        final Vector zModifier = new Vector(cosYaw * cosPitch, sinPitch, sinYaw * cosPitch);
        final Vector yModifier = new Vector(cosYaw * cosNegYaw, sinNegYaw, sinYaw * cosNegYaw);
        final Vector xModifier = zModifier.crossProduct(yModifier).multiply(-1);
        final double xOffset = dotProduct(declaredPos, xModifier.getX(), yModifier.getX(), zModifier.getX());
        final double yOffset = dotProduct(declaredPos, xModifier.getY(), yModifier.getY(), zModifier.getY());
        final double zOffset = dotProduct(declaredPos, xModifier.getZ(), yModifier.getZ(), zModifier.getZ());
        return originalLocation.add(xOffset, yOffset, zOffset);
    }
    
    private static double dotProduct(final Vector location, final double x, final double y, final double z) {
        return location.getX() * x + location.getY() * y + location.getZ() * z;
    }
    
    private static float toRadians(final float degrees) {
        return degrees * 3.1415927f / 180.0f;
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        return getSuggestions(3, commandContext, input);
    }
    
    static <C> List<String> getSuggestions(final int components, final CommandContext<C> commandContext, final CommandInput input) {
        final CommandInput inputCopy = input.copy();
        int idx = input.cursor();
        for (int i = 0; i < components; ++i) {
            idx = input.cursor();
            if (!input.hasRemainingInput(true)) {
                break;
            }
            final ArgumentParseResult<LocationCoordinate> coordinateResult = new LocationCoordinateParser<C>().parse(commandContext, input);
            if (coordinateResult.failure().isPresent()) {
                break;
            }
        }
        input.cursor(idx);
        if (input.hasRemainingInput() && (input.peek() == '~' || input.peek() == '^')) {
            input.read();
        }
        final String prefix = inputCopy.difference(input, true);
        return IntegerParser.getSuggestions(LocationParser.SUGGESTION_RANGE, input).stream().map(string -> prefix + string).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    static {
        SUGGESTION_RANGE = Range.intRange(Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    
    static class LocationParseException extends ParserException
    {
        protected LocationParseException(final CommandContext<?> context, final FailureReason reason, final String input) {
            super(LocationParser.class, context, reason.caption(), new CaptionVariable[] { CaptionVariable.of("input", input) });
        }
        
        public enum FailureReason
        {
            WRONG_FORMAT(BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_LOCATION_INVALID_FORMAT), 
            MIXED_LOCAL_ABSOLUTE(BukkitCaptionKeys.ARGUMENT_PARSE_FAILURE_LOCATION_MIXED_LOCAL_ABSOLUTE);
            
            private final Caption caption;
            
            private FailureReason(final Caption caption) {
                this.caption = caption;
            }
            
            public Caption caption() {
                return this.caption;
            }
        }
    }
}
