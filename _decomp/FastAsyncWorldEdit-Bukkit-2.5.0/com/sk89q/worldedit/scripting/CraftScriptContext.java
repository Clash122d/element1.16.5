// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.scripting;

import com.sk89q.worldedit.util.io.file.FilenameException;
import java.io.File;
import java.util.Set;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.internal.expression.invoke.ReturnException;
import com.sk89q.worldedit.command.InsufficientArgumentsException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.Collections;
import com.sk89q.worldedit.session.request.Request;
import java.util.ArrayList;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.EditSession;
import java.util.List;

public class CraftScriptContext extends CraftScriptEnvironment
{
    private final List<EditSession> editSessions;
    private final String[] args;
    
    public CraftScriptContext(final WorldEdit controller, final Platform server, final LocalConfiguration config, final LocalSession session, final Player player, final String[] args) {
        super(controller, server, config, session, player);
        this.editSessions = new ArrayList<EditSession>();
        this.args = args;
    }
    
    public EditSession remember() {
        final EditSession editSession = this.controller.newEditSessionBuilder().locatableActor(this.player).maxBlocks(this.session.getBlockChangeLimit()).blockBag(this.session.getBlockBag(this.player)).build();
        Request.request().setEditSession(editSession);
        editSession.enableStandardMode();
        this.editSessions.add(editSession);
        return editSession;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public LocalSession getSession() {
        return this.session;
    }
    
    public LocalConfiguration getConfiguration() {
        return this.config;
    }
    
    public List<EditSession> getEditSessions() {
        return Collections.unmodifiableList((List<? extends EditSession>)this.editSessions);
    }
    
    public void print(final String message) {
        this.player.printInfo(TextComponent.of(message));
    }
    
    public void error(final String message) {
        this.player.printError(TextComponent.of(message));
    }
    
    public void printRaw(final String message) {
        this.player.print(TextComponent.of(message));
    }
    
    public void checkArgs(final int min, final int max, final String usage) throws InsufficientArgumentsException {
        if (this.args.length <= min || (max != -1 && this.args.length - 1 > max)) {
            throw new InsufficientArgumentsException(Caption.of("worldedit.error.incorrect-usage", TextComponent.of(usage)));
        }
    }
    
    public void exit() {
        throw new ReturnException((Double)null);
    }
    
    public BaseBlock getBlock(final String input, final boolean allAllowed) throws WorldEditException {
        final ParserContext context = new ParserContext();
        context.setActor(this.player);
        context.setWorld(this.player.getWorld());
        context.setSession(this.session);
        context.setRestricted(!allAllowed);
        context.setPreferringWildcard(false);
        return this.controller.getBlockFactory().parseFromListInput(input, context).stream().findFirst().orElse(null);
    }
    
    public BaseBlock getBlock(final String id) throws WorldEditException {
        return this.getBlock(id, false);
    }
    
    public Pattern getBlockPattern(final String list) throws WorldEditException {
        final ParserContext context = new ParserContext();
        context.setActor(this.player);
        context.setWorld(this.player.getWorld());
        context.setSession(this.session);
        return this.controller.getPatternFactory().parseFromInput(list, context);
    }
    
    public Set<BaseBlock> getBlocks(final String list, final boolean allBlocksAllowed) throws WorldEditException {
        final ParserContext context = new ParserContext();
        context.setActor(this.player);
        context.setWorld(this.player.getWorld());
        context.setSession(this.session);
        context.setRestricted(!allBlocksAllowed);
        return this.controller.getBlockFactory().parseFromListInput(list, context);
    }
    
    public File getSafeOpenFile(final String folder, final String filename, final String defaultExt, final String... exts) throws FilenameException {
        final File dir = this.controller.getWorkingDirectoryPath(folder).toFile();
        return this.controller.getSafeOpenFile(this.player, dir, filename, defaultExt, exts);
    }
    
    public File getSafeSaveFile(final String folder, final String filename, final String defaultExt, final String... exts) throws FilenameException {
        final File dir = this.controller.getWorkingDirectoryPath(folder).toFile();
        return this.controller.getSafeSaveFile(this.player, dir, filename, defaultExt, exts);
    }
}
