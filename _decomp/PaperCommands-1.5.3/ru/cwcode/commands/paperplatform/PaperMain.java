// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform;

import ru.cwcode.commands.api.Sender;
import org.bukkit.command.ConsoleCommandSender;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.collections.CollectionUtils;
import java.util.List;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import ru.cwcode.commands.paperplatform.brigadier.BrigadierListener;
import org.bukkit.Bukkit;
import ru.cwcode.commands.permissions.PermissionGenerationStrategy;
import ru.cwcode.commands.color.ColorGenerationStrategy;
import net.kyori.adventure.text.format.TextColor;
import ru.cwcode.commands.color.ColoredScheme;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.cwcode.commands.arguments.HexColorArg;
import ru.cwcode.commands.arguments.EnumArg;
import org.bukkit.inventory.EquipmentSlot;
import ru.cwcode.commands.arguments.EmptyArg;
import ru.cwcode.commands.arguments.datetime.TimeArg;
import ru.cwcode.commands.arguments.datetime.DurationArg;
import ru.cwcode.commands.arguments.basic.BooleanArg;
import ru.cwcode.commands.arguments.basic.DoubleArg;
import ru.cwcode.commands.arguments.basic.IntegerArg;
import ru.cwcode.commands.arguments.SafetyStringArg;
import ru.cwcode.commands.arguments.ListArg;
import ru.cwcode.commands.arguments.spaced.SafetySpacedStringArg;
import ru.cwcode.commands.arguments.spaced.SpacedListArg;
import java.util.Arrays;
import ru.cwcode.commands.paperplatform.argument.location.TargetXArg;
import ru.cwcode.commands.paperplatform.argument.location.LocationPart;
import ru.cwcode.commands.paperplatform.argument.location.LocationArg;
import ru.cwcode.commands.paperplatform.argument.NearPlayersArg;
import ru.cwcode.commands.paperplatform.argument.OnlinePlayerWithPermissionArg;
import ru.cwcode.commands.paperplatform.argument.WorldArg;
import ru.cwcode.commands.paperplatform.argument.SoundArg;
import ru.cwcode.commands.paperplatform.argument.PotionEffectArg;
import ru.cwcode.commands.paperplatform.argument.PlayerArg;
import ru.cwcode.commands.paperplatform.argument.ParticleArg;
import ru.cwcode.commands.paperplatform.argument.OnlinePlayers;
import ru.cwcode.commands.paperplatform.argument.MaterialArg;
import ru.cwcode.commands.arguments.LegacyColorArg;
import ru.cwcode.commands.paperplatform.argument.EnchantmentArg;
import ru.cwcode.commands.paperplatform.argument.BlockArg;
import ru.cwcode.commands.preconditions.impl.PredicatePrecondition;
import ru.cwcode.commands.preconditions.Precondition;
import ru.cwcode.commands.paperplatform.paper.PaperSender;
import ru.cwcode.commands.arguments.basic.StringArg;
import ru.cwcode.commands.paperplatform.features.ItemFromBase64Command;
import ru.cwcode.commands.arguments.spaced.SpacedStringArg;
import ru.cwcode.commands.paperplatform.features.ItemFromSnbtCommand;
import ru.cwcode.commands.paperplatform.features.ItemToGsonCommand;
import ru.cwcode.commands.paperplatform.features.ItemToBase64Command;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.commands.paperplatform.features.ItemToSnbtCommand;
import ru.cwcode.commands.ArgumentSet;
import ru.cwcode.commands.Command;
import ru.cwcode.cwutils.server.PaperServerUtils;
import ru.cwcode.commands.api.Platform;
import ru.cwcode.commands.paperplatform.paper.PaperPlatform;
import ru.cwcode.cwutils.config.SimpleConfig;
import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.cwutils.l10n.L10nPlatform;
import ru.cwcode.cwutils.l10n.L10n;
import ru.cwcode.cwutils.l10n.PaperL10nPlatform;
import org.bukkit.plugin.java.JavaPlugin;

public final class PaperMain extends JavaPlugin
{
    public static JavaPlugin plugin;
    
    public void onLoad() {
        final PaperL10nPlatform l10nPlatform = new PaperL10nPlatform(this, this.getFile());
        CommandsAPI.setL10n(new L10n(l10nPlatform));
        CommandsAPI.setConfig(new SimpleConfig("config", l10nPlatform));
    }
    
    public void onEnable() {
        PaperMain.plugin = this;
        final PaperPlatform platform = new PaperPlatform();
        CommandsAPI.setPlatform(platform);
        this.registerBrigadierHook(platform);
        this.sendLogo();
        if (PaperServerUtils.isVersionBeforeOrEqual1_12_2()) {
            return;
        }
        try {
            new Command("commandsTest", "*").subCommands(new Command("feature").arguments(new ArgumentSet(new ItemToSnbtCommand(), new ExactStringArg("mainItemToSnbt"), new Argument[0]), new ArgumentSet(new ItemToBase64Command(), new ExactStringArg("mainItemToBase64"), new Argument[0]), new ArgumentSet(new ItemToGsonCommand(), new ExactStringArg("mainItemToGson"), new Argument[0]), new ArgumentSet(new ItemFromSnbtCommand(), new ExactStringArg("itemFromSnbt"), new Argument[] { new SpacedStringArg("snbt") }), new ArgumentSet(new ItemFromBase64Command(), new ExactStringArg("itemFromBase64"), new Argument[] { new StringArg("base64") })), new Command("preconditionTest").arguments(new ArgumentSet(new PrintArguments(), new ExactStringArg("onlyIfFlying"), new Argument[0]).canExecute(sender -> ((PaperSender)sender).getPlayer().isFlying()), new ArgumentSet(new PrintArguments(), new ExactStringArg("onlyIfNotFlying"), new Argument[0]).preconditions(new PredicatePrecondition(sender -> !((PaperSender)sender).getPlayer().isFlying(), "\u0418\u0433\u0440\u043e\u043a \u0434\u043e\u043b\u0436\u0435\u043d \u0441\u0442\u043e\u044f\u0442\u044c \u043d\u0430 \u0437\u0435\u043c\u043b\u0435")), new ArgumentSet(new PrintArguments(), new ExactStringArg("onlyForPlayer"), new Argument[0]).blockForNonPlayers(), new ArgumentSet(new PrintArguments(), new ExactStringArg("onlyForNonPlayer"), new Argument[0]).blockForPlayers()), new Command("bukkit").arguments(new ArgumentSet(new PrintArguments(), new ExactStringArg("block"), new Argument[] { new BlockArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("enchantment"), new Argument[] { new EnchantmentArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("legacyColor"), new Argument[] { new LegacyColorArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("material"), new Argument[] { new MaterialArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("onlinePlayers"), new Argument[] { new OnlinePlayers() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("particle"), new Argument[] { new ParticleArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("player"), new Argument[] { new PlayerArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("effect"), new Argument[] { new PotionEffectArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("sound"), new Argument[] { new SoundArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("world"), new Argument[] { new WorldArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("onlinePlayersWithPermission"), new Argument[] { new OnlinePlayerWithPermissionArg("*", "admin") }), new ArgumentSet(new PrintArguments(), new ExactStringArg("nearPlayers"), new Argument[] { new NearPlayersArg(10, 10) })).subCommands(new Command("target").arguments(new ArgumentSet(new PrintArguments(), new ExactStringArg("XYZ"), new Argument[] { LocationArg.xyz }), new ArgumentSet(new PrintArguments(), new ExactStringArg("X"), new Argument[] { new TargetXArg(LocationPart.X) }), new ArgumentSet(new PrintArguments(), new ExactStringArg("Y"), new Argument[] { new TargetXArg(LocationPart.Y) }), new ArgumentSet(new PrintArguments(), new ExactStringArg("Z"), new Argument[] { new TargetXArg(LocationPart.Z) }), new ArgumentSet(new PrintArguments(), new ExactStringArg("PITCH"), new Argument[] { new TargetXArg(LocationPart.PITCH) }), new ArgumentSet(new PrintArguments(), new ExactStringArg("YAW"), new Argument[] { new TargetXArg(LocationPart.YAW) }), new ArgumentSet(new PrintArguments(), new ExactStringArg("WORLD"), new Argument[] { new TargetXArg(LocationPart.WORLD) }))), new Command("basic").subCommands(new Command("string").subCommands(new Command("spaced").arguments(new ArgumentSet(new PrintArguments(), new ExactStringArg("simple"), new Argument[] { new SpacedStringArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("list"), new Argument[] { new SpacedListArg("list", Arrays.asList("one two", "three four")) }), new ArgumentSet(new PrintArguments(), new ExactStringArg("safeString"), new Argument[] { new SafetySpacedStringArg() }))).arguments(new ArgumentSet(new PrintArguments(), new ExactStringArg("simple"), new Argument[] { new StringArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("list"), new Argument[] { new ListArg("list", Arrays.asList("one", "two")) }), new ArgumentSet(new PrintArguments(), new ExactStringArg("safeString"), new Argument[] { new SafetyStringArg() })), new Command("auto").arguments(new ArgumentSet(new PrintArguments(), new Argument[] { new IntegerArg() }), new ArgumentSet(new PrintArguments(), new Argument[] { new DoubleArg() }), new ArgumentSet(new PrintArguments(), new Argument[] { new BooleanArg() }))).arguments(new ArgumentSet(new PrintArguments(), new ExactStringArg("int"), new Argument[] { new IntegerArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("double"), new Argument[] { new DoubleArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("boolean"), new Argument[] { new BooleanArg() })), new Command("datetime").arguments(new ArgumentSet(new PrintArguments(), new ExactStringArg("duration"), new Argument[] { new DurationArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("time"), new Argument[] { new TimeArg() }))).arguments(new ArgumentSet(new PrintArguments(), new ExactStringArg("empty"), new Argument[] { new EmptyArg() }), new ArgumentSet(new PrintArguments(), new ExactStringArg("enum"), new Argument[] { new EnumArg((Enum[])EquipmentSlot.values(), "equipmentSlot") }), new ArgumentSet(new PrintArguments(), new ExactStringArg("hexColor"), new Argument[] { new HexColorArg("color") })).setColorScheme(new ColoredScheme(NamedTextColor.GREEN, NamedTextColor.RED)).setPermissions(PermissionGenerationStrategy.ALL_DENIED).register();
        }
        catch (final Exception ex) {
            this.getLogger().warning(ex.getLocalizedMessage());
        }
    }
    
    private void registerBrigadierHook(final PaperPlatform platform) {
        try {
            Class.forName("com.destroystokyo.paper.event.brigadier.AsyncPlayerSendCommandsEvent");
            Class.forName("io.papermc.paper.command.brigadier.CommandSourceStack");
            this.registerBrigadierHook0(platform);
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    private void registerBrigadierHook0(final PaperPlatform platform) {
        Bukkit.getPluginManager().registerEvents((Listener)new BrigadierListener(platform), (Plugin)this);
    }
    
    private void sendLogo() {
        final NamedTextColor randomColor = CollectionUtils.getRandomListEntry((List<NamedTextColor>)List.of(NamedTextColor.DARK_GREEN, NamedTextColor.DARK_RED, NamedTextColor.DARK_BLUE, NamedTextColor.BLUE, NamedTextColor.YELLOW, NamedTextColor.GOLD, (T)NamedTextColor.GRAY));
        final ConsoleCommandSender console = Bukkit.getConsoleSender();
        console.sendMessage("");
        console.sendMessage((Component)Component.text("  ___ _         _  __      __       _   ", randomColor));
        console.sendMessage((Component)Component.text(" / __| |___  __| |_\\ \\    / /__ _ _| |__", randomColor));
        console.sendMessage((Component)Component.text("| (__| / _ \\/ _| / /\\ \\/\\/ / _ \\ '_| / /", randomColor));
        console.sendMessage((Component)Component.text(" \\___|_\\___/\\__|_\\_\\ \\_/\\_/\\___/_| |_\\_\\", randomColor));
        console.sendMessage((Component)Component.text(CommandsAPI.l10n.get("startup.logo.tooltip", new Object[0]), randomColor));
        console.sendMessage("");
    }
}
