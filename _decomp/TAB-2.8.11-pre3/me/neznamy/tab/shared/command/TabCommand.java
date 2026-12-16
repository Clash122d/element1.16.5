// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.level1.WidthCommand;
import me.neznamy.tab.shared.command.level1.ScoreboardCommand;
import me.neznamy.tab.shared.command.level1.SetCollisionCommand;
import me.neznamy.tab.shared.command.level1.SendCommand;
import me.neznamy.tab.shared.command.level1.ReloadCommand;
import me.neznamy.tab.shared.command.level1.PlayerUUIDCommand;
import me.neznamy.tab.shared.command.level1.PlayerCommand;
import me.neznamy.tab.shared.command.level1.ParseCommand;
import me.neznamy.tab.shared.command.level1.NTPreviewCommand;
import me.neznamy.tab.shared.command.level1.GroupCommand;
import me.neznamy.tab.shared.command.level1.DebugCommand;
import me.neznamy.tab.shared.command.level1.CpuTestCommand;
import me.neznamy.tab.shared.command.level1.CpuCommand;
import me.neznamy.tab.shared.command.level1.BossBarCommand;
import me.neznamy.tab.shared.command.level1.AnnounceCommand;
import me.neznamy.tab.shared.TAB;

public class TabCommand extends SubCommand
{
    private TAB tab;
    
    public TabCommand(final TAB tab) {
        super("tab", null);
        this.tab = tab;
        this.registerSubCommand(new AnnounceCommand());
        this.registerSubCommand(new BossBarCommand());
        this.registerSubCommand(new CpuCommand());
        this.registerSubCommand(new CpuTestCommand());
        this.registerSubCommand(new DebugCommand());
        this.registerSubCommand(new GroupCommand());
        this.registerSubCommand(new NTPreviewCommand());
        this.registerSubCommand(new ParseCommand());
        this.registerSubCommand(new PlayerCommand());
        this.registerSubCommand(new PlayerUUIDCommand());
        this.registerSubCommand(new ReloadCommand());
        this.registerSubCommand(new SendCommand());
        this.registerSubCommand(new SetCollisionCommand());
        if (tab.isPremium()) {
            this.registerSubCommand(new ScoreboardCommand());
            this.registerSubCommand(new WidthCommand());
        }
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (args.length > 0) {
            final String arg0 = args[0];
            final SubCommand command = this.subcommands.get(arg0.toLowerCase());
            if (command != null) {
                if (command.hasPermission(sender)) {
                    command.execute(sender, Arrays.copyOfRange(args, 1, args.length));
                }
                else {
                    this.sendMessage(sender, this.getTranslation("no_permission"));
                }
            }
            else {
                this.help(sender);
            }
        }
        else {
            this.help(sender);
        }
    }
    
    private void help(final TabPlayer sender) {
        if (sender == null) {
            this.tab.getPlatform().sendConsoleMessage("&3TAB v" + this.tab.getPluginVersion(), true);
        }
        if (sender == null || sender.hasPermission("tab.admin")) {
            final String command = this.tab.getPlatform().getSeparatorType().equals("world") ? "/tab" : "/btab";
            this.sendMessage(sender, "&m                                                                                ");
            this.sendMessage(sender, " &8>> &3&l" + command + " reload");
            this.sendMessage(sender, "      - &7Reloads plugin and config");
            this.sendMessage(sender, " &8>> &3&l" + command + " &9group&3/&9player &3<name> &9<property> &3<value...>");
            this.sendMessage(sender, "      - &7Do &8/tab group/player &7to show properties");
            this.sendMessage(sender, " &8>> &3&l" + command + " ntpreview");
            this.sendMessage(sender, "      - &7Shows your nametag for yourself, for testing purposes");
            this.sendMessage(sender, " &8>> &3&l" + command + " announce bar &3<name> &9<seconds>");
            this.sendMessage(sender, "      - &7Temporarily displays bossbar to all players");
            this.sendMessage(sender, " &8>> &3&l" + command + " parse <placeholder> ");
            this.sendMessage(sender, "      - &7Test if a placeholder works");
            this.sendMessage(sender, " &8>> &3&l" + command + " debug [player]");
            this.sendMessage(sender, "      - &7displays debug information about player");
            this.sendMessage(sender, " &8>> &3&l" + command + " cpu");
            this.sendMessage(sender, "      - &7shows CPU usage of the plugin");
            this.sendMessage(sender, " &8>> &4&l" + command + " group/player <name> remove");
            this.sendMessage(sender, "      - &7Clears all data about player/group");
            this.sendMessage(sender, "&m                                                                                ");
        }
    }
    
    @Override
    public List<String> complete(final TabPlayer sender, final String[] arguments) {
        if (!(boolean)this.tab.getConfiguration().getSecretOption("auto-command-complete", true)) {
            return new ArrayList<String>();
        }
        return super.complete(sender, arguments);
    }
}
