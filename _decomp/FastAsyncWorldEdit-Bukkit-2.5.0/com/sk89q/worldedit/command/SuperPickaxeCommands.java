// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.command.tool.RecursivePickaxe;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.command.tool.AreaPickaxe;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.command.tool.BlockTool;
import com.sk89q.worldedit.command.tool.SinglePickaxe;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class SuperPickaxeCommands
{
    private final WorldEdit we;
    
    public SuperPickaxeCommands(final WorldEdit we) {
        this.we = we;
    }
    
    @Command(name = "single", desc = "Enable the single block super pickaxe mode")
    @CommandPermissions({ "worldedit.superpickaxe" })
    public void single(final Player player, final LocalSession session) throws WorldEditException {
        session.setSuperPickaxe(new SinglePickaxe());
        session.enableSuperPickAxe();
        player.print(Caption.of("worldedit.tool.superpickaxe.mode.single", new Object[0]));
    }
    
    @Command(name = "area", desc = "Enable the area super pickaxe pickaxe mode")
    @CommandPermissions({ "worldedit.superpickaxe.area" })
    public void area(final Player player, final LocalSession session, @Arg(desc = "The range of the area pickaxe") final int range) throws WorldEditException {
        final LocalConfiguration config = this.we.getConfiguration();
        if (range > config.maxSuperPickaxeSize) {
            player.print(Caption.of("worldedit.tool.superpickaxe.max-range", TextComponent.of(config.maxSuperPickaxeSize)));
            return;
        }
        session.setSuperPickaxe(new AreaPickaxe(range));
        session.enableSuperPickAxe();
        player.print(Caption.of("worldedit.tool.superpickaxe.mode.area", new Object[0]));
    }
    
    @Command(name = "recursive", aliases = { "recur" }, desc = "Enable the recursive super pickaxe pickaxe mode")
    @CommandPermissions({ "worldedit.superpickaxe.recursive" })
    public void recursive(final Player player, final LocalSession session, @Arg(desc = "The range of the recursive pickaxe") final double range) throws WorldEditException {
        final LocalConfiguration config = this.we.getConfiguration();
        if (range > config.maxSuperPickaxeSize) {
            player.print(Caption.of("worldedit.tool.superpickaxe.max-range", TextComponent.of(config.maxSuperPickaxeSize)));
            return;
        }
        session.setSuperPickaxe(new RecursivePickaxe(range));
        session.enableSuperPickAxe();
        player.print(Caption.of("worldedit.tool.superpickaxe.mode.recursive", new Object[0]));
    }
}
