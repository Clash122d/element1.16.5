// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.command.util.annotation.Confirm;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class HistoryCommands
{
    private final WorldEdit worldEdit;
    
    public HistoryCommands(final WorldEdit worldEdit) {
        Preconditions.checkNotNull((Object)worldEdit);
        this.worldEdit = worldEdit;
    }
    
    @Command(name = "undo", aliases = { "/undo" }, desc = "Undoes the last action (from history)")
    @CommandPermissions({ "worldedit.history.undo", "worldedit.history.undo.self" })
    public void undo(final Actor actor, final LocalSession session, @Confirm(Confirm.Processor.LIMIT) @Arg(desc = "Number of undoes to perform", def = { "1" }) int times, @Arg(name = "player", desc = "Undo this player's operations", def = { "" }) final String playerName) throws WorldEditException {
        times = Math.max(1, times);
        LocalSession undoSession = session;
        if (session.hasFastMode()) {
            actor.print(Caption.of("fawe.worldedit.history.command.undo.disabled", new Object[0]));
            return;
        }
        if (playerName != null) {
            actor.checkPermission("worldedit.history.undo.other");
            undoSession = this.worldEdit.getSessionManager().findByName(playerName);
            if (undoSession == null) {
                actor.print(Caption.of("worldedit.session.cant-find-session", TextComponent.of(playerName)));
                return;
            }
        }
        int timesUndone = 0;
        for (int i = 0; i < times; ++i) {
            final BlockBag blockBag = (actor instanceof Player) ? undoSession.getBlockBag((Player)actor) : null;
            final EditSession undone = undoSession.undo(blockBag, actor);
            if (undone == null) {
                break;
            }
            ++timesUndone;
            this.worldEdit.flushBlockBag(actor, undone);
        }
        if (timesUndone > 0) {
            actor.print(Caption.of("worldedit.undo.undone", TextComponent.of(timesUndone)));
        }
        else {
            actor.print(Caption.of("worldedit.undo.none", new Object[0]));
        }
    }
    
    @Command(name = "redo", aliases = { "/redo" }, desc = "Redoes the last action (from history)")
    @CommandPermissions({ "worldedit.history.redo", "worldedit.history.redo.self" })
    public void redo(final Actor actor, final LocalSession session, @Confirm(Confirm.Processor.LIMIT) @Arg(desc = "Number of redoes to perform", def = { "1" }) int times, @Arg(name = "player", desc = "Redo this player's operations", def = { "" }) final String playerName) throws WorldEditException {
        times = Math.max(1, times);
        LocalSession redoSession = session;
        if (playerName != null) {
            actor.checkPermission("worldedit.history.redo.other");
            redoSession = this.worldEdit.getSessionManager().findByName(playerName);
            if (redoSession == null) {
                actor.print(Caption.of("worldedit.session.cant-find-session", TextComponent.of(playerName)));
                return;
            }
        }
        int timesRedone = 0;
        for (int i = 0; i < times; ++i) {
            final BlockBag blockBag = (actor instanceof Player) ? redoSession.getBlockBag((Player)actor) : null;
            final EditSession redone = redoSession.redo(blockBag, actor);
            if (redone == null) {
                break;
            }
            ++timesRedone;
            this.worldEdit.flushBlockBag(actor, redone);
        }
        if (timesRedone > 0) {
            actor.print(Caption.of("worldedit.redo.redone", TextComponent.of(timesRedone)));
        }
        else {
            actor.print(Caption.of("worldedit.redo.none", new Object[0]));
        }
    }
    
    @Command(name = "clearhistory", aliases = { "/clearhistory" }, desc = "Clear your history")
    @CommandPermissions({ "worldedit.history.clear" })
    public void clearHistory(final Actor actor, final LocalSession session) {
        session.clearHistory();
        actor.print(Caption.of("worldedit.clearhistory.cleared", new Object[0]));
    }
}
