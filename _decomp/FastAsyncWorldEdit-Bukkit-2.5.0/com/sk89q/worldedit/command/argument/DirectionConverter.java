// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.UnknownDirectionException;
import java.util.Optional;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Player;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.Direction;

public final class DirectionConverter extends AbstractDirectionConverter<Direction>
{
    private DirectionConverter(final WorldEdit worldEdit, final boolean includeDiagonals) {
        super(worldEdit, includeDiagonals);
    }
    
    public static void register(final WorldEdit worldEdit, final CommandManager commandManager) {
        for (final boolean includeDiagonals : new boolean[] { false, true }) {
            final DirectionConverter directionConverter = new DirectionConverter(worldEdit, includeDiagonals);
            AbstractDirectionConverter.register(commandManager, directionConverter, Direction.class, includeDiagonals);
        }
    }
    
    @Override
    protected Direction convertDirection(final String argument, @Nullable final Player player, final boolean includeDiagonals) throws UnknownDirectionException {
        final BlockVector3 vec = includeDiagonals ? this.getWorldEdit().getDiagonalDirection(player, argument) : this.getWorldEdit().getDirection(player, argument);
        return Optional.ofNullable(Direction.findClosest(vec.toVector3(), Direction.Flag.ALL)).orElseThrow(() -> new UnknownDirectionException(argument));
    }
}
