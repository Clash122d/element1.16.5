// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.command.util.Logging;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import java.io.File;
import java.util.stream.Stream;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import java.util.List;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class ScriptingCommands
{
    private final WorldEdit worldEdit;
    
    public ScriptingCommands(final WorldEdit worldEdit) {
        Preconditions.checkNotNull((Object)worldEdit);
        this.worldEdit = worldEdit;
    }
    
    @Command(name = "cs", aliases = { "/cs" }, desc = "Execute a CraftScript")
    @CommandPermissions({ "worldedit.scripting.execute" })
    @Logging(Logging.LogMode.ALL)
    public void execute(final Player player, final LocalSession session, @Arg(desc = "Filename of the CraftScript to load") final String filename, @Arg(desc = "Arguments to the CraftScript", def = { "" }, variable = true) final List<String> args) throws WorldEditException {
        if (!player.hasPermission("worldedit.scripting.execute." + filename)) {
            player.print(Caption.of("worldedit.execute.script-permissions", new Object[0]));
            return;
        }
        session.setLastScript(filename);
        final File dir = this.worldEdit.getWorkingDirectoryPath(this.worldEdit.getConfiguration().scriptsDir).toFile();
        final File f = this.worldEdit.getSafeOpenFile(player, dir, filename, "js", "js");
        this.worldEdit.runScript(player, f, Stream.concat((Stream<?>)Stream.of(filename), args.stream()).toArray(String[]::new));
    }
    
    @Command(name = ".s", aliases = { "/.s" }, desc = "Execute last CraftScript")
    @CommandPermissions({ "worldedit.scripting.execute" })
    @Logging(Logging.LogMode.ALL)
    public void executeLast(final Player player, final LocalSession session, @Arg(desc = "Arguments to the CraftScript", def = { "" }, variable = true) final List<String> args) throws WorldEditException {
        final String lastScript = session.getLastScript();
        if (!player.hasPermission("worldedit.scripting.execute." + lastScript)) {
            player.print(Caption.of("worldedit.execute.script-permissions", new Object[0]));
            return;
        }
        if (lastScript == null) {
            player.print(Caption.of("worldedit.executelast.no-script", new Object[0]));
            return;
        }
        final File dir = this.worldEdit.getWorkingDirectoryPath(this.worldEdit.getConfiguration().scriptsDir).toFile();
        final File f = this.worldEdit.getSafeOpenFile(player, dir, lastScript, "js", "js");
        this.worldEdit.runScript(player, f, Stream.concat((Stream<?>)Stream.of(lastScript), args.stream()).toArray(String[]::new));
    }
}
