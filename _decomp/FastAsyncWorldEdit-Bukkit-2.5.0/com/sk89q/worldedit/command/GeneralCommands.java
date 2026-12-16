// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.registry.Keyed;
import java.util.Map;
import com.sk89q.worldedit.util.formatting.component.PaginationBox;
import java.util.ArrayList;
import com.sk89q.worldedit.world.item.ItemType;
import java.util.TreeMap;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import java.io.FileNotFoundException;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.util.Collection;
import com.fastasyncworldedit.core.util.StringMan;
import com.fastasyncworldedit.core.util.CachedTextureUtil;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.fastasyncworldedit.core.util.RandomTextureUtil;
import com.fastasyncworldedit.core.util.CleanTextureUtil;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.util.TextureUtil;
import java.util.concurrent.Callable;
import com.sk89q.worldedit.command.util.WorldEditAsyncCommandBuilder;
import java.util.List;
import org.enginehub.piston.annotation.param.ArgFlag;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.command.util.HookMode;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.internal.cui.ServerCUIHandler;
import com.sk89q.worldedit.util.auth.AuthorizationException;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.util.formatting.component.SideEffectBox;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import org.enginehub.piston.annotation.param.Switch;
import com.sk89q.worldedit.util.SideEffect;
import com.sk89q.worldedit.command.util.CommandPermissions;
import com.sk89q.worldedit.LocalConfiguration;
import com.fastasyncworldedit.core.configuration.Caption;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.google.common.collect.ImmutableList;
import java.util.Locale;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.internal.command.CommandUtil;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.CommandParameters;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.enginehub.piston.Command;
import java.util.Set;
import org.enginehub.piston.gen.CommandRegistration;
import org.enginehub.piston.CommandManagerService;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.internal.command.CommandRegistrationHandler;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class GeneralCommands
{
    private final WorldEdit worldEdit;
    
    public GeneralCommands(final WorldEdit worldEdit) {
        Preconditions.checkNotNull((Object)worldEdit);
        this.worldEdit = worldEdit;
    }
    
    public static void register(final CommandRegistrationHandler registration, final CommandManager commandManager, final CommandManagerService commandManagerService, final WorldEdit worldEdit) {
        final CommandManager collect = commandManagerService.newCommandManager();
        registration.register(collect, GeneralCommandsRegistration.builder(), new GeneralCommands(worldEdit));
        final Set<Command> commands = collect.getAllCommands().collect((Collector<? super Command, ?, Set<Command>>)Collectors.toSet());
        for (final Command command : commands) {
            commandManager.register(command);
        }
    }
    
    private static Component replaceFastForPerf(final Command oldCmd, final CommandParameters oldParams) {
        if (oldParams.getMetadata() == null) {
            return CommandUtil.createNewCommandReplacementText("//perf");
        }
        final ImmutableList<String> args = oldParams.getMetadata().getArguments();
        if (args.isEmpty()) {
            return TextComponent.of("There is not yet a replacement for //fast with no arguments");
        }
        final String lowerCase;
        final String arg0 = lowerCase = ((String)args.get(0)).toLowerCase(Locale.ENGLISH);
        String flipped = null;
        switch (lowerCase) {
            case "on": {
                flipped = "off";
                break;
            }
            case "off": {
                flipped = "on";
                break;
            }
            default: {
                return TextComponent.of("There is no replacement for //fast " + arg0);
            }
        }
        return CommandUtil.createNewCommandReplacementText("//perf " + flipped);
    }
    
    @org.enginehub.piston.annotation.Command(name = "/limit", desc = "Modify block change limit")
    @CommandPermissions({ "worldedit.limit" })
    public void limit(final Actor actor, final LocalSession session, @Arg(desc = "The limit to set", def = { "" }) Integer limit) {
        final LocalConfiguration config = this.worldEdit.getConfiguration();
        final boolean mayDisable = actor.hasPermission("worldedit.limit.unrestricted");
        limit = ((limit == null) ? config.defaultChangeLimit : Math.max(-1, limit));
        if (!mayDisable && config.maxChangeLimit > -1 && limit > config.maxChangeLimit) {
            actor.print(Caption.of("worldedit.limit.too-high", TextComponent.of(config.maxChangeLimit)));
            return;
        }
        session.setBlockChangeLimit(limit);
        final Component component = TextComponent.empty().append(Caption.of("worldedit.limit.set", TextComponent.of(limit)));
        if (limit != config.defaultChangeLimit) {
            component.append(TextComponent.space()).append(Caption.of("worldedit.limit.return-to-default", new Object[0]));
        }
        actor.print(component);
    }
    
    @org.enginehub.piston.annotation.Command(name = "/timeout", desc = "Modify evaluation timeout time.")
    @CommandPermissions({ "worldedit.timeout" })
    public void timeout(final Actor actor, final LocalSession session, @Arg(desc = "The timeout time to set", def = { "" }) Integer limit) {
        final LocalConfiguration config = this.worldEdit.getConfiguration();
        final boolean mayDisable = actor.hasPermission("worldedit.timeout.unrestricted");
        limit = ((limit == null) ? config.calculationTimeout : Math.max(-1, limit));
        if (!mayDisable && config.maxCalculationTimeout > -1 && limit > config.maxCalculationTimeout) {
            actor.print(Caption.of("worldedit.timeout.too-high", TextComponent.of(config.maxCalculationTimeout)));
            return;
        }
        session.setTimeout(limit);
        final Component component = TextComponent.empty().append(Caption.of("worldedit.timeout.set", TextComponent.of(limit)));
        if (limit != config.calculationTimeout) {
            component.append(Caption.of("worldedit.timeout.return-to-default", new Object[0]));
        }
        actor.print(component);
    }
    
    @org.enginehub.piston.annotation.Command(name = "/perf", desc = "Toggle side effects for performance", descFooter = "Note that this command is GOING to change in the future. Do not depend on the exact format of this command yet.")
    @CommandPermissions({ "worldedit.perf" })
    void perf(final Actor actor, final LocalSession session, @Arg(desc = "The side effect", def = { "" }) final SideEffect sideEffect, @Arg(desc = "The new side effect state", def = { "" }) final SideEffect.State newState, @Switch(name = 'h', desc = "Show the info box") final boolean showInfoBox) throws WorldEditException {
        if (sideEffect != null) {
            final SideEffect.State currentState = session.getSideEffectSet().getState(sideEffect);
            if (newState != null && newState == currentState) {
                if (!showInfoBox) {
                    actor.print(Caption.of("worldedit.perf.sideeffect.already-set", TranslatableComponent.of(sideEffect.getDisplayName()), TranslatableComponent.of(newState.getDisplayName())));
                }
                return;
            }
            if (newState != null) {
                session.setSideEffectSet(session.getSideEffectSet().with(sideEffect, newState));
                if (!showInfoBox) {
                    actor.print(Caption.of("worldedit.perf.sideeffect.set", TranslatableComponent.of(sideEffect.getDisplayName()), TranslatableComponent.of(newState.getDisplayName())));
                }
            }
            else {
                actor.print(Caption.of("worldedit.perf.sideeffect.get", TranslatableComponent.of(sideEffect.getDisplayName()), TranslatableComponent.of(currentState.getDisplayName())));
            }
        }
        else if (newState != null) {
            SideEffectSet applier = session.getSideEffectSet();
            for (final SideEffect sideEffectEntry : SideEffect.values()) {
                applier = applier.with(sideEffectEntry, newState);
            }
            session.setSideEffectSet(applier);
            if (!showInfoBox) {
                actor.print(Caption.of("worldedit.perf.sideeffect.set-all", TranslatableComponent.of(newState.getDisplayName())));
            }
        }
        if (sideEffect == null || showInfoBox) {
            final SideEffectBox sideEffectBox = new SideEffectBox(session.getSideEffectSet());
            actor.print(sideEffectBox.create(1));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "/reorder", desc = "Sets the reorder mode of WorldEdit")
    @CommandPermissions({ "worldedit.reorder" })
    public void reorderMode(final Actor actor, final LocalSession session, @Arg(desc = "The reorder mode", def = { "" }) final EditSession.ReorderMode reorderMode) {
        if (reorderMode == null) {
            actor.print(Caption.of("worldedit.reorder.current", TextComponent.of(session.getReorderMode().getDisplayName())));
        }
        else {
            session.setReorderMode(reorderMode);
            actor.print(Caption.of("worldedit.reorder.set", TextComponent.of(session.getReorderMode().getDisplayName())));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "/drawsel", desc = "Toggle drawing the current selection")
    @CommandPermissions({ "worldedit.drawsel" })
    public void drawSelection(final Player player, final LocalSession session, @Arg(desc = "The new draw selection state", def = { "" }) final Boolean drawSelection) throws WorldEditException {
        if (!WorldEdit.getInstance().getConfiguration().serverSideCUI) {
            throw new AuthorizationException(Caption.of("worldedit.error.disabled", new Object[0]));
        }
        final boolean useServerCui = session.shouldUseServerCUI();
        if (drawSelection != null && drawSelection == useServerCui) {
            player.print(Caption.of("worldedit.drawsel." + (useServerCui ? "enabled" : "disabled") + ".already", new Object[0]));
            return;
        }
        if (useServerCui) {
            session.setUseServerCUI(false);
            session.updateServerCUI(player);
            player.print(Caption.of("worldedit.drawsel.disabled", new Object[0]));
        }
        else {
            session.setUseServerCUI(true);
            session.updateServerCUI(player);
            final int maxSize = ServerCUIHandler.getMaxServerCuiSize();
            player.print(Caption.of("worldedit.drawsel.enabled", TextComponent.of(maxSize), TextComponent.of(maxSize), TextComponent.of(maxSize)));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "/world", desc = "Sets the world override")
    @CommandPermissions({ "worldedit.world" })
    public void world(final Actor actor, final LocalSession session, @Arg(desc = "The world override", def = { "" }) final World world) {
        session.setWorldOverride(world);
        if (world == null) {
            actor.print(Caption.of("worldedit.world.remove", new Object[0]));
        }
        else {
            actor.print(Caption.of("worldedit.world.set", TextComponent.of(world.getId())));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "/watchdog", desc = "Changes watchdog hook state.", descFooter = "This is dependent on platform implementation. Not all platforms support watchdog hooks, or contain a watchdog.")
    @CommandPermissions({ "worldedit.watchdog" })
    public void watchdog(final Actor actor, final LocalSession session, @Arg(desc = "The mode to set the watchdog hook to", def = { "" }) final HookMode hookMode) {
        if (WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWatchdog() == null) {
            actor.print(Caption.of("worldedit.watchdog.no-hook", new Object[0]));
            return;
        }
        final boolean previousMode = session.isTickingWatchdog();
        if (hookMode != null && hookMode == HookMode.ACTIVE == previousMode) {
            actor.print(Caption.of(previousMode ? "worldedit.watchdog.active.already" : "worldedit.watchdog.inactive.already", new Object[0]));
            return;
        }
        session.setTickingWatchdog(!previousMode);
        actor.print(Caption.of(previousMode ? "worldedit.watchdog.inactive" : "worldedit.watchdog.active", new Object[0]));
    }
    
    @org.enginehub.piston.annotation.Command(name = "gmask", aliases = { "/gmask" }, desc = "Set the global mask")
    @CommandPermissions({ "worldedit.global-mask" })
    public void gmask(final Actor actor, final LocalSession session, @Arg(desc = "The mask to set", def = { "" }) final Mask mask) {
        if (mask == null) {
            session.setMask(null);
            actor.print(Caption.of("worldedit.gmask.disabled", new Object[0]));
        }
        else {
            session.setMask(mask);
            actor.print(Caption.of("worldedit.gmask.set", new Object[0]));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "toggleplace", aliases = { "/toggleplace" }, desc = "Switch between your position and pos1 for placement")
    @CommandPermissions({ "worldedit.toggleplace" })
    public void togglePlace(final Actor actor, final LocalSession session) {
        if (!(actor instanceof Locatable)) {
            actor.print(Caption.of("worldedit.toggleplace.not-locatable", new Object[0]));
            return;
        }
        if (session.togglePlacementPosition()) {
            actor.print(Caption.of("worldedit.toggleplace.pos1", new Object[0]));
        }
        else {
            actor.print(Caption.of("worldedit.toggleplace.player", new Object[0]));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "searchitem", aliases = { "/searchitem", "/l", "/search" }, desc = "Search for an item")
    @CommandPermissions({ "worldedit.searchitem" })
    public void searchItem(final Actor actor, @Switch(name = 'b', desc = "Only search for blocks") final boolean blocksOnly, @Switch(name = 'i', desc = "Only search for items") final boolean itemsOnly, @ArgFlag(name = 'p', desc = "Page of results to return", def = { "1" }) final int page, @Arg(desc = "Search query", variable = true) final List<String> query) {
        final String search = String.join(" ", query);
        if (search.length() <= 2) {
            actor.print(Caption.of("worldedit.searchitem.too-short", new Object[0]));
            return;
        }
        if (blocksOnly && itemsOnly) {
            actor.print(Caption.of("worldedit.searchitem.either-b-or-i", new Object[0]));
            return;
        }
        WorldEditAsyncCommandBuilder.createAndSendMessage(actor, new ItemSearcher(search, blocksOnly, itemsOnly, page), Caption.of("worldedit.searchitem.searching", new Object[0]));
    }
    
    @org.enginehub.piston.annotation.Command(name = "/gtexture", aliases = { "gtexture" }, descFooter = "The global destination mask applies to all edits you do and masks based on the destination blocks (i.e., the blocks in the world).", desc = "Set the global mask")
    @CommandPermissions({ "worldedit.global-texture" })
    public void gtexture(final Actor actor, final World worldArg, final LocalSession session, final EditSession editSession, @Arg(name = "context", desc = "InjectedValueAccess", def = { "" }) final List<String> arguments) throws WorldEditException, FileNotFoundException {
        if (arguments.isEmpty()) {
            session.setTextureUtil(null);
            actor.print(Caption.of("fawe.worldedit.general.texture.disabled", new Object[0]));
        }
        else {
            final String arg = arguments.get(0);
            final String argLower = arg.toLowerCase(Locale.ROOT);
            TextureUtil util = Fawe.instance().getTextureUtil();
            int randomIndex = 1;
            boolean checkRandomization = true;
            if (arguments.size() >= 2 && MathMan.isInteger(arguments.get(0)) && MathMan.isInteger(arguments.get(1))) {
                final int min = Integer.parseInt(arguments.get(0));
                final int max = Integer.parseInt(arguments.get(1));
                if (min < 0 || max > 100) {
                    throw new InputParseException(Caption.of("fawe.error.too-simple", new Object[0]));
                }
                if (min != 0 || max != 100) {
                    util = new CleanTextureUtil(util, min, max);
                }
                randomIndex = 2;
            }
            else if ((arguments.size() == 1 && argLower.equals("true")) || argLower.equals("false")) {
                if (argLower.equals("true")) {
                    util = new RandomTextureUtil(util);
                }
                checkRandomization = false;
            }
            else if (argLower.equals("#copy") || argLower.equals("#clipboard")) {
                final Clipboard clipboard = session.getClipboard().getClipboard();
                util = TextureUtil.fromClipboard(clipboard);
            }
            else if (argLower.equals("*") || argLower.equals("true")) {
                util = Fawe.instance().getTextureUtil();
            }
            else {
                final ParserContext parserContext = new ParserContext();
                parserContext.setActor(actor);
                parserContext.setWorld(worldArg);
                parserContext.setSession(session);
                parserContext.setExtent(editSession);
                final Mask mask = this.worldEdit.getMaskFactory().parseFromInput(arg, parserContext);
                util = TextureUtil.fromMask(mask);
            }
            if (checkRandomization && arguments.size() > randomIndex) {
                final boolean random = Boolean.parseBoolean(arguments.get(randomIndex));
                if (random) {
                    util = new RandomTextureUtil(util);
                }
            }
            if (!(util instanceof CachedTextureUtil)) {
                util = new CachedTextureUtil(util);
            }
            session.setTextureUtil(util);
            actor.print(Caption.of("fawe.worldedit.general.texture.set", StringMan.join(arguments, " ")));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "/gsmask", aliases = { "gsmask", "globalsourcemask", "/globalsourcemask" }, desc = "Set the global source mask", descFooter = "The global source mask applies to all edits you do and masks based on the source blocks (e.g., the blocks in your clipboard)")
    @CommandPermissions({ "worldedit.global-mask", "worldedit.mask.global" })
    public void gsmask(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The mask to set", def = { "" }) final Mask maskOpt) throws WorldEditException {
        session.setSourceMask(maskOpt);
        if (maskOpt == null) {
            actor.print(Caption.of("fawe.worldedit.general.source.mask.disabled", new Object[0]));
        }
        else {
            actor.print(Caption.of("fawe.worldedit.general.source.mask", new Object[0]));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "/gtransform", aliases = { "gtransform" }, desc = "Set the global transform")
    @CommandPermissions({ "worldedit.global-transform", "worldedit.transform.global" })
    public void gtransform(final Actor actor, final EditSession editSession, final LocalSession session, @Arg(desc = "The transform to set", def = { "" }) final ResettableExtent transform) throws WorldEditException {
        session.setTransform(transform);
        if (transform == null) {
            actor.print(Caption.of("fawe.worldedit.general.transform.disabled", new Object[0]));
        }
        else {
            actor.print(Caption.of("fawe.worldedit.general.transform", new Object[0]));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "/tips", aliases = { "tips" }, desc = "Toggle FAWE tips")
    @CommandPermissions({ "fawe.tips" })
    public void tips(final Actor actor, final LocalSession session) throws WorldEditException {
        if (actor.togglePermission("fawe.tips")) {
            actor.print(Caption.of("fawe.info.worldedit.toggle.tips.on", new Object[0]));
        }
        else {
            actor.print(Caption.of("fawe.info.worldedit.toggle.tips.off", new Object[0]));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "/fast", desc = "Toggle fast mode")
    @CommandPermissions({ "worldedit.fast" })
    @Deprecated
    void fast(final Actor actor, final LocalSession session, @Arg(desc = "The new fast mode state", def = { "" }) final Boolean fastMode) {
        final boolean hasFastMode = session.hasFastMode();
        if (fastMode != null && fastMode == hasFastMode) {
            actor.print(Caption.of(((boolean)fastMode) ? "worldedit.fast.enabled.already" : "worldedit.fast.disabled.already", new Object[0]));
            return;
        }
        if (hasFastMode) {
            session.setFastMode(false);
            actor.print(Caption.of("worldedit.fast.disabled", new Object[0]));
        }
        else {
            session.setFastMode(true);
            actor.print(Caption.of("worldedit.fast.enabled", new Object[0]));
        }
    }
    
    private static class ItemSearcher implements Callable<Component>
    {
        private final boolean blocksOnly;
        private final boolean itemsOnly;
        private final String search;
        private final int page;
        
        ItemSearcher(final String search, final boolean blocksOnly, final boolean itemsOnly, final int page) {
            this.blocksOnly = blocksOnly;
            this.itemsOnly = itemsOnly;
            this.search = search;
            this.page = page;
        }
        
        @Override
        public Component call() throws Exception {
            final String command = "/searchitem " + (this.blocksOnly ? "-b " : "") + (this.itemsOnly ? "-i " : "") + "-p %page% " + this.search;
            final Map<String, Component> results = new TreeMap<String, Component>();
            final String idMatch = this.search.replace(' ', '_');
            final String nameMatch = this.search.toLowerCase(Locale.ROOT);
            for (ItemType searchType : ItemType.REGISTRY) {
                if (this.blocksOnly && !searchType.hasBlockType()) {
                    continue;
                }
                if (this.itemsOnly && searchType.hasBlockType()) {
                    continue;
                }
                final String id = searchType.getId();
                if (!id.contains(idMatch)) {
                    continue;
                }
                final Component name = searchType.getRichName();
                results.put(id, ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(name)).append(" (" + id)).build());
            }
            final List<Component> list = new ArrayList<Component>(results.values());
            return PaginationBox.fromComponents("Search results for '" + this.search, command, (Collection<Component>)list).create(this.page);
        }
    }
}
