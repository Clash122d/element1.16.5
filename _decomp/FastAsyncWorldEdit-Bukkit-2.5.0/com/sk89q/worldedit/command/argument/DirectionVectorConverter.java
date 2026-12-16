// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import com.sk89q.worldedit.UnknownDirectionException;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Player;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.math.BlockVector3;

public final class DirectionVectorConverter extends AbstractDirectionConverter<BlockVector3>
{
    public DirectionVectorConverter(final WorldEdit worldEdit, final boolean includeDiagonals) {
        super(worldEdit, includeDiagonals);
    }
    
    public static void register(final WorldEdit worldEdit, final CommandManager commandManager) {
        for (final boolean includeDiagonals : new boolean[] { false, true }) {
            final DirectionVectorConverter directionConverter = new DirectionVectorConverter(worldEdit, includeDiagonals);
            AbstractDirectionConverter.register(commandManager, directionConverter, BlockVector3.class, includeDiagonals);
        }
    }
    
    @Override
    protected BlockVector3 convertDirection(final String argument, @Nullable final Player player, final boolean includeDiagonals) throws UnknownDirectionException {
        return includeDiagonals ? this.getWorldEdit().getDiagonalDirection(player, argument) : this.getWorldEdit().getDirection(player, argument);
    }
}
