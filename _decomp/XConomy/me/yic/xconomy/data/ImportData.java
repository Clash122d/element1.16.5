// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data;

import java.math.BigDecimal;
import org.bukkit.OfflinePlayer;
import me.yic.xconomy.depend.economy.VaultCM;
import java.io.IOException;
import org.bukkit.configuration.file.YamlConfiguration;
import me.yic.xconomy.command.core.CommandCore;
import me.yic.xconomy.adapter.comp.CSender;
import me.yic.xconomy.XConomyLoad;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import me.yic.xconomy.depend.LoadEconomy;
import me.yic.xconomy.XConomy;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import org.bukkit.command.CommandExecutor;

public class ImportData implements CommandExecutor
{
    public static File importdataf;
    public static FileConfiguration importdata;
    public static boolean hasImportFile;
    private final XConomy plugin;
    
    public ImportData(final XConomy main) {
        this.plugin = main;
    }
    
    public void onEnable() {
        if (!this.CreateFile()) {
            this.plugin.logger("XConomy\u5df2\u6210\u529f\u5378\u8f7d", 0, null);
            return;
        }
        if (LoadEconomy.loadcm()) {
            Bukkit.getPluginCommand("xconomy").setExecutor((CommandExecutor)this);
            this.plugin.logger(null, 1, "Convertion mode enable");
        }
        else {
            this.plugin.logger(null, 1, "Conversion mode enable error");
            this.plugin.logger("XConomy\u5df2\u6210\u529f\u5378\u8f7d", 0, null);
        }
        this.plugin.logger(null, 0, "===== YiC =====");
    }
    
    public void onDisable() {
        this.plugin.logger("XConomy\u5df2\u6210\u529f\u5378\u8f7d", 0, null);
    }
    
    public boolean onCommand(@NotNull final CommandSender commandSender, @NotNull final Command command, @NotNull final String s, @NotNull final String[] strings) {
        if (commandSender.isOp() && XConomyLoad.Config.IMPORTMODE) {
            commandSender.sendMessage("Data import start");
            this.ImportBalance();
            commandSender.sendMessage("Data import completed");
            return true;
        }
        CommandCore.showVersion(new CSender(commandSender));
        return true;
    }
    
    public boolean CreateFile() {
        if (XConomyLoad.Config.IMPORTMODE) {
            final File dataFolder = new File(XConomy.getInstance().getDataFolder(), "importdata");
            if (!dataFolder.exists() && !dataFolder.mkdirs()) {
                XConomy.getInstance().logger("\u6587\u4ef6\u5939\u521b\u5efa\u5f02\u5e38", 1, null);
                return false;
            }
            ImportData.importdataf = new File(dataFolder, "data.yml");
            ImportData.importdata = (FileConfiguration)YamlConfiguration.loadConfiguration(ImportData.importdataf);
            if (!ImportData.importdataf.exists()) {
                try {
                    ImportData.importdata.save(ImportData.importdataf);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                    XConomy.getInstance().logger("\u7f13\u5b58\u6587\u4ef6\u521b\u5efa\u5f02\u5e38", 1, null);
                    return false;
                }
            }
        }
        return true;
    }
    
    public void ImportBalance() {
        for (final OfflinePlayer op : Bukkit.getServer().getOfflinePlayers()) {
            if (!ImportData.importdata.contains(op.getName())) {
                ImportData.importdata.createSection(op.getName() + ".balance");
                ImportData.importdata.set(op.getName() + ".balance", (Object)VaultCM.getBalance(op).toString());
            }
        }
        this.save();
    }
    
    public void save() {
        try {
            ImportData.importdata.save(ImportData.importdataf);
        }
        catch (final IOException exception) {
            exception.printStackTrace();
        }
    }
    
    public static void isExitsFile() {
        final File idataFolder = new File(XConomy.getInstance().getDataFolder(), "importdata");
        if (idataFolder.exists()) {
            ImportData.importdataf = new File(idataFolder, "data.yml");
            if (ImportData.importdataf.exists()) {
                ImportData.hasImportFile = true;
                ImportData.importdata = (FileConfiguration)YamlConfiguration.loadConfiguration(ImportData.importdataf);
            }
        }
    }
    
    public static BigDecimal getBalance(final String player, final double inb) {
        if (ImportData.hasImportFile && ImportData.importdata.contains(player)) {
            return DataFormat.formatString(ImportData.importdata.getString(player + ".balance"));
        }
        return DataFormat.formatdouble(inb);
    }
    
    static {
        ImportData.hasImportFile = false;
    }
}
