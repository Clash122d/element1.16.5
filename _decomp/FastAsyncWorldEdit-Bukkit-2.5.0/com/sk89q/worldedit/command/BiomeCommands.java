// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.command.util.annotation.Confirm;
import com.sk89q.worldedit.command.util.annotation.Preload;
import com.sk89q.worldedit.command.util.Logging;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.visitor.RegionVisitor;
import com.sk89q.worldedit.function.RegionMaskingFilter;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.biome.BiomeReplace;
import com.sk89q.worldedit.regions.CuboidRegion;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEditException;
import java.util.Iterator;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.util.Location;
import java.util.Set;
import com.sk89q.worldedit.util.formatting.component.TextUtils;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.entity.Player;
import java.util.HashSet;
import org.enginehub.piston.annotation.param.Switch;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.world.registry.BiomeRegistry;
import com.sk89q.worldedit.command.util.WorldEditAsyncCommandBuilder;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.component.PaginationBox;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Collection;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import org.enginehub.piston.annotation.param.ArgFlag;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class BiomeCommands
{
    @Command(name = "biomelist", aliases = { "biomels", "/biomelist", "/listbiomes" }, desc = "Gets all biomes available.")
    @CommandPermissions({ "worldedit.biome.list" })
    public void biomeList(final Actor actor, @ArgFlag(name = 'p', desc = "Page number.", def = { "1" }) final int page) {
        WorldEditAsyncCommandBuilder.createAndSendMessage(actor, () -> {
            final BiomeRegistry biomeRegistry = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getRegistries().getBiomeRegistry();
            final PaginationBox paginationBox = PaginationBox.fromComponents("Available Biomes", "/biomelist -p %page%", (Collection<Component>)BiomeType.REGISTRY.values().stream().map(biomeType -> ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(biomeType.getId())).append(" (")).append(biomeRegistry.getRichName(biomeType))).append(")")).build()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            return paginationBox.create(page);
        }, (Component)null);
    }
    
    @Command(name = "biomeinfo", desc = "Get the biome of the targeted block.", descFooter = "By default, uses all blocks in your selection.")
    @CommandPermissions({ "worldedit.biome.info" })
    public void biomeInfo(final Actor actor, final World world, final LocalSession session, @Switch(name = 't', desc = "Use the block you are looking at.") final boolean useLineOfSight, @Switch(name = 'p', desc = "Use the block you are currently in.") final boolean usePosition) throws WorldEditException {
        final BiomeRegistry biomeRegistry = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getRegistries().getBiomeRegistry();
        final Set<BiomeType> biomes = new HashSet<BiomeType>();
        BiomeType biome = null;
        String messageKey;
        if (useLineOfSight) {
            if (!(actor instanceof Player)) {
                actor.print(Caption.of("worldedit.raytrace.require-player", new Object[0]));
                return;
            }
            final Location blockPosition = ((Player)actor).getBlockTrace(300);
            if (blockPosition == null) {
                actor.print(Caption.of("worldedit.raytrace.noblock", new Object[0]));
                return;
            }
            biome = world.getBiome(blockPosition.toVector().toBlockPoint());
            biomes.add(biome);
            messageKey = "worldedit.biomeinfo.lineofsight";
        }
        else if (usePosition) {
            if (!(actor instanceof Locatable)) {
                actor.print(Caption.of("worldedit.biomeinfo.not-locatable", new Object[0]));
                return;
            }
            final BiomeType biome2 = world.getBiome(((Locatable)actor).getLocation().toVector().toBlockPoint());
            biomes.add(biome2);
            messageKey = "worldedit.biomeinfo.position";
        }
        else {
            final Region region = session.getSelection(world);
            for (final BlockVector3 pt : region) {
                biomes.add(world.getBiome(pt));
            }
            messageKey = "worldedit.biomeinfo.selection";
        }
        final List<Component> components = biomes.stream().map(biome -> biomeRegistry.getRichName(biome).hoverEvent(HoverEvent.showText(TextComponent.of(biome.getId())))).collect((Collector<? super Object, ?, List<Component>>)Collectors.toList());
        actor.print(Caption.of(messageKey, TextUtils.join(components, TextComponent.of(", "))));
    }
    
    @Command(name = "/setbiome", desc = "Sets the biome of your current block or region.", descFooter = "By default, uses all the blocks in your selection")
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    @CommandPermissions({ "worldedit.biome.set" })
    public void setBiome(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Arg(desc = "Biome type.") final BiomeType target, @Switch(name = 'p', desc = "Use your current position") final boolean atPosition) throws WorldEditException {
        final Mask mask = editSession.getMask();
        Region region;
        if (atPosition) {
            if (!(actor instanceof Locatable)) {
                actor.print(Caption.of("worldedit.setbiome.not-locatable", new Object[0]));
                return;
            }
            final BlockVector3 pos = ((Locatable)actor).getLocation().toVector().toBlockPoint();
            region = new CuboidRegion(pos, pos);
        }
        else {
            region = session.getSelection(world);
        }
        RegionFunction replace = new BiomeReplace(editSession, target);
        if (mask != null) {
            replace = new RegionMaskingFilter(editSession, mask, replace);
        }
        final RegionVisitor visitor = new RegionVisitor(region, replace);
        Operations.completeLegacy(visitor);
        actor.print(Caption.of("worldedit.setbiome.changed", TextComponent.of(visitor.getAffected() / (editSession.getMaxY() - editSession.getMinY()))));
    }
}
