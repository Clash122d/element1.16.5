// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.extension.platform.Platform;
import java.util.List;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.collect.Lists;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.HashMap;
import com.sk89q.worldedit.registry.state.Property;
import java.util.UUID;
import java.util.Map;

public class BlockDataCyler implements DoubleActionBlockTool
{
    private final Map<UUID, Property<?>> selectedProperties;
    
    public BlockDataCyler() {
        this.selectedProperties = new HashMap<UUID, Property<?>>();
    }
    
    @Override
    public boolean canUse(final Actor player) {
        return player.hasPermission("worldedit.tool.data-cycler");
    }
    
    private boolean handleCycle(final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, final boolean forward) {
        final World world = (World)clicked.getExtent();
        final BlockVector3 blockPoint = clicked.toVector().toBlockPoint();
        final BaseBlock block = world.getFullBlock(blockPoint);
        if (!config.allowedDataCycleBlocks.isEmpty() && !player.hasPermission("worldedit.override.data-cycler") && !config.allowedDataCycleBlocks.contains(block.getBlockType().getId())) {
            player.print(Caption.of("worldedit.tool.data-cycler.block-not-permitted", new Object[0]));
            return true;
        }
        if (block.getStates().keySet().isEmpty()) {
            player.print(Caption.of("worldedit.tool.data-cycler.cant-cycle", new Object[0]));
        }
        else {
            Property<?> currentProperty = this.selectedProperties.get(player.getUniqueId());
            if (currentProperty == null || (forward && block.getState(currentProperty) == null)) {
                currentProperty = block.getStates().keySet().stream().findFirst().get();
                this.selectedProperties.put(player.getUniqueId(), currentProperty);
            }
            if (forward) {
                block.getState(currentProperty);
                int index = currentProperty.getValues().indexOf(block.getState(currentProperty));
                index = (index + 1) % currentProperty.getValues().size();
                final Property<Object> objProp = (Property<Object>)currentProperty;
                final BaseBlock newBlock = block.with((Property<?>)objProp, currentProperty.getValues().get(index));
                try (final EditSession editSession = session.createEditSession(player)) {
                    try {
                        editSession.setBlock(blockPoint, newBlock);
                        player.print(Caption.of("worldedit.tool.data-cycler.new-value", TextComponent.of(currentProperty.getName()), TextComponent.of(String.valueOf(currentProperty.getValues().get(index)))));
                    }
                    catch (final MaxChangedBlocksException e) {
                        player.print(Caption.of("worldedit.tool.max-block-changes", new Object[0]));
                    }
                    finally {
                        session.remember(editSession);
                    }
                }
            }
            else {
                final List<Property<?>> properties = Lists.newArrayList((Iterable)block.getStates().keySet());
                int index2 = properties.indexOf(currentProperty);
                index2 = (index2 + 1) % properties.size();
                currentProperty = properties.get(index2);
                this.selectedProperties.put(player.getUniqueId(), currentProperty);
                player.print(Caption.of("worldedit.tool.data-cycler.cycling", TextComponent.of(currentProperty.getName())));
            }
        }
        return true;
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        return this.handleCycle(config, player, session, clicked, true);
    }
    
    @Override
    public boolean actSecondary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        return this.handleCycle(config, player, session, clicked, false);
    }
}
