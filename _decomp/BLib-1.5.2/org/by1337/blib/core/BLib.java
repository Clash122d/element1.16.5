// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core;

import java.util.List;
import org.by1337.blib.command.CommandException;
import org.by1337.blib.command.argument.ArgumentMap;
import java.util.Iterator;
import java.util.Collection;
import org.by1337.blib.core.test.CommandTests;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.util.SpacedNameKey;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentPlayer;
import org.by1337.blib.command.argument.ArgumentSetList;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentBoolean;
import java.io.IOException;
import java.io.Reader;
import org.by1337.blib.translation.Translation;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.by1337.blib.util.Version;
import org.by1337.blib.lang.Lang;
import org.bukkit.event.Listener;
import org.by1337.blib.block.custom.listener.CustomBlockListener;
import org.by1337.blib.block.custom.registry.WorldRegistry;
import org.bukkit.Bukkit;
import org.by1337.blib.block.custom.CustomBlock;
import org.by1337.blib.block.custom.registry.BlockRegistry;
import org.by1337.blib.block.custom.impl.CustomBlockExample;
import org.by1337.blib.core.fastutil.FastUtilCommands;
import org.by1337.blib.Api;
import java.io.File;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;
import org.by1337.blib.command.CommandWrapper;
import org.by1337.blib.core.block.CustomBlockManager;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class BLib extends JavaPlugin
{
    private static Plugin instance;
    private BApi api;
    public static boolean DEBUG;
    private CustomBlockManager customBlockManager;
    private CommandWrapper commandWrapper;
    private static Command<CommandSender> command;
    
    public static Plugin getInstance() {
        return BLib.instance;
    }
    
    public void onLoad() {
        final File libraries = new File(this.getDataFolder(), "libraries");
        if (!libraries.exists()) {
            this.getSLF4JLogger().info("Downloading libraries...");
            libraries.mkdirs();
        }
        LibLoader.load(libraries.toPath(), (Plugin)this);
        BLib.instance = (Plugin)this;
        org.by1337.blib.BLib.setApi(this.api = new BApi());
        this.customBlockManager = new CustomBlockManager();
    }
    
    public void onEnable() {
        this.init();
        this.setCommand();
        (this.commandWrapper = new CommandWrapper(BLib.command, (Plugin)this)).setPermission("blib.use");
        this.commandWrapper.register();
        BLib.command.addSubCommand(FastUtilCommands.SET);
        BLib.command.addSubCommand(FastUtilCommands.SHEM_PASTE);
        this.api.getPooledBlockReplacer().enable();
        final CustomBlockExample example = new CustomBlockExample();
        BlockRegistry.get().register(example.getId(), example);
        Bukkit.getPluginManager().registerEvents((Listener)new CustomBlockListener(WorldRegistry.CUSTOM_BLOCK_REGISTRY), (Plugin)this);
        this.customBlockManager.load();
    }
    
    public void onDisable() {
        this.api.getPooledBlockReplacer().close();
        this.customBlockManager.save();
        this.commandWrapper.close();
    }
    
    private void init() {
        Lang.loadTranslations(this.api.getMessage().getTranslation());
        this.api.getMessage().log(Lang.getMessage("detect-version"), Version.VERSION.getVer());
    }
    
    private void setCommand() {
        (BLib.command = new Command<CommandSender>("blib").requires(new RequiresPermission<CommandSender>("blib.use")).addSubCommand(new Command<CommandSender>("reload").requires(new RequiresPermission<CommandSender>("blib.reload")).executor((sender, args) -> {
            final File file = new File(getInstance().getDataFolder(), "translation.json");
            if (!file.exists()) {
                getInstance().saveResource("translation.json", false);
            }
            try (final FileReader reader = new FileReader(file, StandardCharsets.UTF_8)) {
                final Translation translation = Translation.fromJson(reader, this.api.getMessage());
                this.api.getMessage().setTranslation(translation);
            }
            catch (final IOException e) {
                throw new RuntimeException(e);
            }
            this.init();
            sender.sendMessage(Lang.getMessage("reload"));
        })).addSubCommand(new Command<CommandSender>("enableDebug").requires(new RequiresPermission<CommandSender>("blib.debug")).argument(new ArgumentBoolean<CommandSender>("enable")).executor((sender, args) -> BLib.DEBUG = (boolean)args.getOrDefault("enable", !BLib.DEBUG))).addSubCommand(new Command<CommandSender>("cb").requires(new RequiresPermission<CommandSender>("blib.cb")).addSubCommand(new Command<CommandSender>("list").requires(new RequiresPermission<CommandSender>("blib.cb.list")).executor((sender, args) -> {
            final Collection<CustomBlock> customBlocks = BlockRegistry.get().getAll();
            final StringBuilder sb = new StringBuilder();
            int x = 0;
            customBlocks.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final CustomBlock customBlock = iterator.next();
                sb.append("&f").append(++x).append(". id:'&a").append(customBlock.getId()).append("&f' loader:'&a").append(BlockRegistry.getPlugin(customBlock.getClass())).append("&f'\n");
            }
            this.api.getMessage().sendMsg(sender, sb.toString(), sender);
        })).addSubCommand(new Command<CommandSender>("give").requires(new RequiresPermission<CommandSender>("blib.cb.give")).argument(new ArgumentSetList<CommandSender>("id", () -> BlockRegistry.get().getAll().stream().map(c -> c.getId().toString()).toList())).argument(new ArgumentPlayer<CommandSender>("player")).executor((sender, args) -> {
            final String id = args.getOrThrow("id", "/blib cb give <id>");
            Player defaultValue;
            if (sender instanceof final Player player) {
                final Player pl = defaultValue = player;
            }
            else {
                defaultValue = null;
            }
            final Object key;
            final Player player = (Player)args.getOrDefault(key, defaultValue);
            if (player == null) {
                this.api.getMessage().sendTranslatable(sender, "no-selected-player", new Object[0]);
            }
            else {
                final SpacedNameKey spacedNameKey = new SpacedNameKey(id);
                final CustomBlock customBlock2 = BlockRegistry.get().getCustomBlock(spacedNameKey);
                player.getInventory().addItem(new ItemStack[] { customBlock2.getItem() }).forEach((slot, i) -> player.getWorld().dropItemNaturally(player.getLocation(), i));
            }
        }))).executor((sender, args) -> this.api.getMessage().sendTranslatable(sender, "hello-message", this.getDescription().getVersion()))).addSubCommand(new Command<CommandSender>("test").requires(pl -> BLib.DEBUG).requires(new RequiresPermission<CommandSender>("blib.tests")).addSubCommand(CommandTests.packetArmorStandTest()).addSubCommand(CommandTests.sysInfo()).addSubCommand(CommandTests.msgTest()).addSubCommand(CommandTests.logTest()).addSubCommand(CommandTests.sleep()).addSubCommand(CommandTests.itemClone()).addSubCommand(CommandTests.args()).addSubCommand(CommandTests.gc()));
    }
    
    static {
        BLib.DEBUG = false;
    }
}
