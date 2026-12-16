// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.command.tool.LongRangeBuildTool;
import com.sk89q.worldedit.command.tool.DistanceWand;
import com.sk89q.worldedit.command.tool.FloatingTreeRemover;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.command.tool.FloodFillTool;
import com.sk89q.worldedit.command.tool.BlockDataCyler;
import com.sk89q.worldedit.command.tool.BlockReplacer;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.command.tool.StackTool;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.command.tool.TreePlanter;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.util.TreeGenerator;
import com.fastasyncworldedit.core.command.tool.brush.InspectBrush;
import com.sk89q.worldedit.command.tool.QueryTool;
import com.sk89q.worldedit.command.tool.NavigationWand;
import com.sk89q.worldedit.command.tool.SelectionWand;
import com.sk89q.worldedit.command.util.CommandPermissions;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.command.tool.InvalidToolBindException;
import com.sk89q.worldedit.command.tool.Tool;
import com.sk89q.worldedit.util.HandSide;
import com.sk89q.worldedit.command.tool.BrushTool;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import java.util.function.Supplier;
import java.util.Objects;
import java.util.function.Function;
import org.enginehub.piston.CommandMetadata;
import java.util.Optional;
import org.enginehub.piston.CommandParameters;
import java.util.Iterator;
import com.sk89q.worldedit.command.util.SubCommandPermissionCondition;
import org.enginehub.piston.part.CommandPart;
import org.enginehub.piston.part.SubCommandPart;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.internal.command.CommandUtil;
import java.util.Collection;
import com.google.common.collect.Collections2;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.enginehub.piston.Command;
import java.util.Set;
import org.enginehub.piston.gen.CommandRegistration;
import org.enginehub.piston.CommandManagerService;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.internal.command.CommandRegistrationHandler;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class ToolCommands
{
    private static final Component UNBIND_COMMAND_COMPONENT;
    private final WorldEdit we;
    
    public static void register(final CommandRegistrationHandler registration, final CommandManager commandManager, final CommandManagerService commandManagerService, final WorldEdit worldEdit) {
        final CommandManager collect = commandManagerService.newCommandManager();
        registration.register(collect, ToolCommandsRegistration.builder(), new ToolCommands(worldEdit));
        final Set<Command> commands = collect.getAllCommands().collect((Collector<? super Command, ?, Set<Command>>)Collectors.toSet());
        final Iterator<Command> iterator = commands.iterator();
        Command command = null;
        while (iterator.hasNext()) {
            command = iterator.next();
            if (command.getAliases().contains((Object)"unbind")) {
                command = command.toBuilder().aliases(Collections2.filter((Collection)command.getAliases(), alias -> !"unbind".equals(alias))).build();
            }
            if (command.getName().equals("stacker")) {
                continue;
            }
            commandManager.register(CommandUtil.deprecate(command, "Global tool names cause conflicts and will be removed in WorldEdit 8", CommandUtil.ReplacementMessageGenerator.forNewCommand(ToolCommands::asNonGlobal)));
        }
        final Set<Command> nonGlobalCommands = commands.stream().map(command -> command.toBuilder().aliases(Collections2.filter((Collection)command.getAliases(), alias -> !alias.startsWith("/"))).build()).collect((Collector<? super Object, ?, Set<Command>>)Collectors.toSet());
        commandManager.register("tool", command -> {
            command.addPart(SubCommandPart.builder(Caption.of("tool", new Object[0]), TextComponent.of("The tool to bind")).withCommands(nonGlobalCommands).required().build());
            command.description(TextComponent.of("Binds a tool to the item in your hand"));
            command.condition(new SubCommandPermissionCondition.Generator(nonGlobalCommands).build());
        });
    }
    
    private static String asNonGlobal(final Command oldCommand, final CommandParameters oldParameters) {
        final Optional<String> filter = Optional.ofNullable(oldParameters.getMetadata()).map((Function<? super CommandMetadata, ? extends String>)CommandMetadata::getCalledName).filter(n -> !n.startsWith("/"));
        Objects.requireNonNull(oldCommand);
        final String name = filter.orElseGet(oldCommand::getName);
        return "/tool " + name;
    }
    
    static void setToolNone(final Player player, final LocalSession session, boolean isBrush) throws InvalidToolBindException {
        isBrush = (session.getTool(player) instanceof BrushTool);
        session.setTool(player.getItemInHand(HandSide.MAIN_HAND).getType(), null);
        player.print(Caption.of(isBrush ? "worldedit.brush.none.equip" : "worldedit.tool.none.equip", new Object[0]));
    }
    
    static void sendUnbindInstruction(final Player sender, final Component commandComponent) {
        sender.print(Caption.of("worldedit.tool.unbind-instruction", commandComponent));
    }
    
    private static void setTool(final Player player, final LocalSession session, final Tool tool, final String translationKey) throws InvalidToolBindException {
        final BaseItemStack itemStack = player.getItemInHand(HandSide.MAIN_HAND);
        session.setTool(itemStack.getType(), tool);
        player.print(Caption.of(translationKey, itemStack.getRichName()));
        sendUnbindInstruction(player, ToolCommands.UNBIND_COMMAND_COMPONENT);
    }
    
    public ToolCommands(final WorldEdit we) {
        this.we = we;
    }
    
    @org.enginehub.piston.annotation.Command(name = "none", aliases = { "unbind" }, desc = "Unbind a bound tool from your current item")
    @CommandPermissions({ "worldedit.tool.none" })
    public void none(final Player player, final LocalSession session) throws WorldEditException {
        setToolNone(player, session, false);
    }
    
    @org.enginehub.piston.annotation.Command(name = "selwand", aliases = { "/selwand" }, desc = "Selection wand tool")
    @CommandPermissions({ "worldedit.setwand" })
    public void selwand(final Player player, final LocalSession session) throws WorldEditException {
        setTool(player, session, SelectionWand.INSTANCE, "worldedit.tool.selwand.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "navwand", aliases = { "/navwand" }, desc = "Navigation wand tool")
    @CommandPermissions({ "worldedit.setwand" })
    public void navwand(final Player player, final LocalSession session) throws WorldEditException {
        setTool(player, session, NavigationWand.INSTANCE, "worldedit.tool.navwand.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "info", aliases = { "/info" }, desc = "Block information tool")
    @CommandPermissions({ "worldedit.tool.info" })
    public void info(final Player player, final LocalSession session) throws WorldEditException {
        setTool(player, session, new QueryTool(), "worldedit.tool.info.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "inspect", aliases = { "/inspect" }, desc = "Inspect edits within a radius")
    @CommandPermissions({ "worldedit.tool.inspect" })
    public void inspectBrush(final Player player, final LocalSession session) throws WorldEditException {
        setTool(player, session, new InspectBrush(), "worldedit.tool.inspect.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "tree", aliases = { "/tree" }, desc = "Tree generator tool")
    @CommandPermissions({ "worldedit.tool.tree" })
    public void tree(final Player player, final LocalSession session, @Arg(desc = "Type of tree to generate", def = { "tree" }) final TreeGenerator.TreeType type) throws WorldEditException {
        setTool(player, session, new TreePlanter(type), "worldedit.tool.tree.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "stacker", desc = "Block stacker tool")
    @CommandPermissions({ "worldedit.tool.stack" })
    public void stacker(final Player player, final LocalSession session, @Arg(desc = "The max range of the stack", def = { "10" }) final int range, @Arg(desc = "The mask to stack until", def = { "!#existing" }) final Mask mask) throws WorldEditException {
        setTool(player, session, new StackTool(range, mask), "worldedit.tool.stack.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "repl", aliases = { "/repl" }, desc = "Block replacer tool")
    @CommandPermissions({ "worldedit.tool.replacer" })
    public void repl(final Player player, final LocalSession session, @Arg(desc = "The pattern of blocks to place") final Pattern pattern) throws WorldEditException {
        setTool(player, session, new BlockReplacer(pattern), "worldedit.tool.repl.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "cycler", aliases = { "/cycler" }, desc = "Block data cycler tool")
    @CommandPermissions({ "worldedit.tool.data-cycler" })
    public void cycler(final Player player, final LocalSession session) throws WorldEditException {
        setTool(player, session, new BlockDataCyler(), "worldedit.tool.data-cycler.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "floodfill", aliases = { "flood", "/flood", "/floodfill" }, desc = "Flood fill tool")
    @CommandPermissions({ "worldedit.tool.flood-fill" })
    public void floodFill(final Player player, final LocalSession session, @Arg(desc = "The pattern to flood fill") final Pattern pattern, @Arg(desc = "The range to perform the fill") final int range) throws WorldEditException {
        final LocalConfiguration config = this.we.getConfiguration();
        if (range > config.maxSuperPickaxeSize) {
            player.print(Caption.of("worldedit.tool.superpickaxe.max-range", TextComponent.of(config.maxSuperPickaxeSize)));
            return;
        }
        setTool(player, session, new FloodFillTool(range, pattern), "worldedit.tool.floodfill.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "deltree", aliases = { "/deltree" }, desc = "Floating tree remover tool")
    @CommandPermissions({ "worldedit.tool.deltree" })
    public void deltree(final Player player, final LocalSession session) throws WorldEditException {
        setTool(player, session, new FloatingTreeRemover(), "worldedit.tool.deltree.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "farwand", aliases = { "/warwand" }, desc = "Wand at a distance tool")
    @CommandPermissions({ "worldedit.tool.farwand" })
    public void farwand(final Player player, final LocalSession session) throws WorldEditException {
        setTool(player, session, new DistanceWand(), "worldedit.tool.farwand.equip");
    }
    
    @org.enginehub.piston.annotation.Command(name = "lrbuild", aliases = { "/lrbuild" }, desc = "Long-range building tool")
    @CommandPermissions({ "worldedit.tool.lrbuild" })
    public void longrangebuildtool(final Player player, final LocalSession session, @Arg(desc = "Pattern to set on left-click") final Pattern primary, @Arg(desc = "Pattern to set on right-click") final Pattern secondary) throws WorldEditException {
        setTool(player, session, new LongRangeBuildTool(primary, secondary), "worldedit.tool.lrbuild.equip");
        Component primaryName;
        if (primary instanceof final BlockStateHolder blockStateHolder) {
            primaryName = blockStateHolder.getBlockType().getRichName();
        }
        else {
            primaryName = TextComponent.of("pattern");
        }
        Component secondaryName;
        if (secondary instanceof final BlockStateHolder blockStateHolder2) {
            secondaryName = blockStateHolder2.getBlockType().getRichName();
        }
        else {
            secondaryName = TextComponent.of("pattern");
        }
        player.print(Caption.of("worldedit.tool.lrbuild.set", primaryName, secondaryName));
    }
    
    static {
        UNBIND_COMMAND_COMPONENT = ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder("/tool unbind", TextColor.AQUA)).clickEvent(ClickEvent.suggestCommand("/tool unbind"))).build();
    }
}
