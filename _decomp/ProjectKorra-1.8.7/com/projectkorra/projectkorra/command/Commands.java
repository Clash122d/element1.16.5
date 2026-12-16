// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.util.HashSet;
import org.slf4j.LoggerFactory;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Set;
import lombok.Generated;
import org.slf4j.Logger;

public class Commands
{
    @Generated
    private static final Logger log;
    public static Set<String> invincible;
    public static boolean debugEnabled;
    public static boolean isToggledForAll;
    public static String[] airaliases;
    public static String[] chialiases;
    public static String[] earthaliases;
    public static String[] firealiases;
    public static String[] wateraliases;
    public static String[] elementaliases;
    public static String[] avataraliases;
    public static String[] aircomboaliases;
    public static String[] chicomboaliases;
    public static String[] earthcomboaliases;
    public static String[] firecomboaliases;
    public static String[] watercomboaliases;
    public static String[] comboaliases;
    public static String[] passivealiases;
    public static String[] subelementaliases;
    public static String[] flightaliases;
    public static String[] spiritualprojectionaliases;
    public static String[] bloodaliases;
    public static String[] healingaliases;
    public static String[] icealiases;
    public static String[] plantaliases;
    public static String[] metalbendingaliases;
    public static String[] lavabendingaliases;
    public static String[] sandbendingaliases;
    public static String[] combustionaliases;
    public static String[] lightningaliases;
    public static String[] commandaliases;
    private final ProjectKorra plugin;
    
    public Commands(final ProjectKorra plugin) {
        this.plugin = plugin;
        Commands.debugEnabled = ProjectKorra.plugin.getConfig().getBoolean("debug");
        this.init();
    }
    
    private void init() {
        final PluginCommand projectkorra = this.plugin.getCommand("projectkorra");
        if (projectkorra == null) {
            Commands.log.error("\u043a\u043e\u043c\u0430\u043d\u0434\u0430 projectkorra \u043d\u0435 \u0434\u043e\u0431\u0430\u0432\u043b\u0435\u043d\u0430 \u0432 plugin.yml");
            return;
        }
        new AddCommand();
        new CheckCommand();
        new ChooseCommand();
        new DebugCommand();
        new DisplayCommand();
        new HelpCommand();
        new InvincibleCommand();
        new PermaremoveCommand();
        new ReloadCommand();
        new RemoveCommand();
        new StatsCommand();
        new ToggleCommand();
        new TogglePassiveCommand();
        new VersionCommand();
        new WhoCommand();
        new ForceStartCommand();
        new SetLevelCommand();
        new GiveGemsCommand();
        new TakeGemsCommand();
        new BindCommand();
        new ClearCommand();
        new CopyCommand();
        new PresetCommand();
        projectkorra.setExecutor((CommandExecutor)new BendingCommand());
        projectkorra.setTabCompleter((TabCompleter)new BendingTabComplete());
    }
    
    static {
        log = LoggerFactory.getLogger((Class)Commands.class);
        Commands.invincible = new HashSet<String>();
        Commands.debugEnabled = false;
        Commands.isToggledForAll = false;
        Commands.airaliases = new String[] { "air", "a", "airbending", "airbender" };
        Commands.chialiases = new String[] { "chi", "c", "chiblocking", "chiblocker" };
        Commands.earthaliases = new String[] { "earth", "e", "earthbending", "earthbender" };
        Commands.firealiases = new String[] { "fire", "f", "firebending", "firebender" };
        Commands.wateraliases = new String[] { "water", "w", "waterbending", "waterbender" };
        Commands.elementaliases = new String[] { "air", "a", "airbending", "airbender", "chi", "c", "chiblocking", "chiblocker", "earth", "e", "earthbending", "earthbender", "fire", "f", "firebending", "firebender", "water", "w", "waterbending", "waterbender" };
        Commands.avataraliases = new String[] { "avatar", "av", "avy", "aang", "korra" };
        Commands.aircomboaliases = new String[] { "aircombo", "ac", "aircombos", "airbendingcombos" };
        Commands.chicomboaliases = new String[] { "chicombo", "cc", "chicombos", "chiblockingcombos", "chiblockercombos" };
        Commands.earthcomboaliases = new String[] { "earthcombo", "ec", "earthcombos", "earthbendingcombos" };
        Commands.firecomboaliases = new String[] { "firecombo", "fc", "firecombos", "firebendingcombos" };
        Commands.watercomboaliases = new String[] { "watercombo", "wc", "watercombos", "waterbendingcombos" };
        Commands.comboaliases = new String[] { "aircombo", "ac", "aircombos", "airbendingcombos", "chicombo", "cc", "chicombos", "chiblockingcombos", "chiblockercombos", "earthcombo", "ec", "earthcombos", "earthbendingcombos", "firecombo", "fc", "firecombos", "firebendingcombos", "watercombo", "wc", "watercombos", "waterbendingcombos" };
        Commands.passivealiases = new String[] { "airpassive", "ap", "airpassives", "airbendingpassives", "chipassive", "cp", "chipassives", "chiblockingpassives", "chiblockerpassives", "earthpassive", "ep", "earthpassives", "earthbendingpassives", "firepassive", "fp", "firepassives", "firebendingpassives", "waterpassive", "wp", "waterpassives", "waterbendingpassives" };
        Commands.subelementaliases = new String[] { "flight", "fl", "spiritualprojection", "sp", "spiritual", "bloodbending", "bb", "healing", "heal", "icebending", "ice", "ib", "plantbending", "plant", "metalbending", "mb", "metal", "lavabending", "lb", "lava", "sandbending", "sb", "sand", "combustionbending", "combustion", "cb", "lightningbending", "lightning" };
        Commands.flightaliases = new String[] { "flight", "fl" };
        Commands.spiritualprojectionaliases = new String[] { "spiritualprojection", "sp", "spiritual" };
        Commands.bloodaliases = new String[] { "bloodbending", "bb" };
        Commands.healingaliases = new String[] { "healing", "heal" };
        Commands.icealiases = new String[] { "icebending", "ice", "ib" };
        Commands.plantaliases = new String[] { "plantbending", "plant" };
        Commands.metalbendingaliases = new String[] { "metalbending", "mb", "metal" };
        Commands.lavabendingaliases = new String[] { "lavabending", "lb", "lava" };
        Commands.sandbendingaliases = new String[] { "sandbending", "sb", "sand" };
        Commands.combustionaliases = new String[] { "combustionbending", "combustion", "cb" };
        Commands.lightningaliases = new String[] { "lightningbending", "lightning" };
        Commands.commandaliases = new String[] { "b", "pk", "projectkorra", "bending", "mtla", "tla", "korra", "bend" };
    }
}
