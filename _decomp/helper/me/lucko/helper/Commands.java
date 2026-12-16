// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper;

import me.lucko.helper.time.DurationParser;
import java.time.Duration;
import org.bukkit.World;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import me.lucko.helper.function.Numbers;
import me.lucko.helper.command.argument.SimpleParserRegistry;
import me.lucko.helper.utils.Players;
import java.util.UUID;
import java.util.Optional;
import org.bukkit.command.CommandSender;
import me.lucko.helper.command.functional.FunctionalCommandBuilder;
import javax.annotation.Nonnull;
import me.lucko.helper.command.argument.ArgumentParserRegistry;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class Commands
{
    private static final ArgumentParserRegistry PARSER_REGISTRY;
    
    @Nonnull
    public static ArgumentParserRegistry parserRegistry() {
        return Commands.PARSER_REGISTRY;
    }
    
    public static FunctionalCommandBuilder<CommandSender> create() {
        return FunctionalCommandBuilder.newBuilder();
    }
    
    private Commands() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        (PARSER_REGISTRY = new SimpleParserRegistry()).register(String.class, Optional::of);
        Commands.PARSER_REGISTRY.register(Number.class, Numbers::parse);
        Commands.PARSER_REGISTRY.register(Integer.class, Numbers::parseIntegerOpt);
        Commands.PARSER_REGISTRY.register(Long.class, Numbers::parseLongOpt);
        Commands.PARSER_REGISTRY.register(Float.class, Numbers::parseFloatOpt);
        Commands.PARSER_REGISTRY.register(Double.class, Numbers::parseDoubleOpt);
        Commands.PARSER_REGISTRY.register(Byte.class, Numbers::parseByteOpt);
        Commands.PARSER_REGISTRY.register(Boolean.class, s -> s.equalsIgnoreCase("true") ? Optional.of(true) : (s.equalsIgnoreCase("false") ? Optional.of(false) : Optional.empty()));
        Commands.PARSER_REGISTRY.register(UUID.class, s -> {
            try {
                return Optional.of(UUID.fromString(s));
            }
            catch (final IllegalArgumentException e) {
                return Optional.empty();
            }
        });
        Commands.PARSER_REGISTRY.register(Player.class, s -> {
            try {
                return Players.get(UUID.fromString(s));
            }
            catch (final IllegalArgumentException e2) {
                return Players.get(s);
            }
        });
        Commands.PARSER_REGISTRY.register(OfflinePlayer.class, s -> {
            try {
                return Players.getOffline(UUID.fromString(s));
            }
            catch (final IllegalArgumentException e3) {
                return Players.getOffline(s);
            }
        });
        Commands.PARSER_REGISTRY.register(World.class, Helper::world);
        Commands.PARSER_REGISTRY.register(Duration.class, DurationParser::parseSafely);
    }
}
