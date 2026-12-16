// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.command;

import org.bukkit.World;
import xuan.cat.fartherviewdistance.code.data.PlayerChunkView;
import xuan.cat.fartherviewdistance.code.data.CumulativeReport;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import xuan.cat.fartherviewdistance.code.ChunkIndex;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import xuan.cat.fartherviewdistance.code.data.ConfigData;
import xuan.cat.fartherviewdistance.code.ChunkServer;
import org.bukkit.command.CommandExecutor;

public final class Command implements CommandExecutor
{
    private final ChunkServer chunkServer;
    private final ConfigData configData;
    
    public Command(final ChunkServer chunkServer, final ConfigData configData) {
        this.chunkServer = chunkServer;
        this.configData = configData;
    }
    
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String message, final String[] parameters) {
        if (!sender.hasPermission("command.viewdistance")) {
            sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.no_permission"));
        }
        else if (parameters.length < 1) {
            sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.missing_parameters"));
        }
        else {
            final String s = parameters[0];
            switch (s) {
                case "reload": {
                    try {
                        this.configData.reload();
                        ChunkIndex.getChunkServer().reloadMultithreaded();
                        sender.sendMessage(ChatColor.YELLOW + this.chunkServer.lang.get(sender, "command.reread_configuration_successfully"));
                    }
                    catch (final Exception ex) {
                        ex.printStackTrace();
                        sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.reread_configuration_error"));
                    }
                    break;
                }
                case "report": {
                    if (parameters.length < 2) {
                        sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.missing_parameters"));
                        break;
                    }
                    final String s2 = parameters[1];
                    switch (s2) {
                        case "server": {
                            this.sendReportHead(sender);
                            this.sendReportCumulative(sender, "*SERVER", this.chunkServer.serverCumulativeReport);
                            break;
                        }
                        case "thread": {
                            this.sendReportHead(sender);
                            this.chunkServer.threadsCumulativeReport.forEach((threadNumber, cumulativeReport) -> this.sendReportCumulative(sender, "*THREAD#" + threadNumber, cumulativeReport));
                            break;
                        }
                        case "world": {
                            this.sendReportHead(sender);
                            this.chunkServer.worldsCumulativeReport.forEach((world, cumulativeReport) -> this.sendReportCumulative(sender, world.getName(), cumulativeReport));
                            break;
                        }
                        case "player": {
                            this.sendReportHead(sender);
                            final Player player;
                            this.chunkServer.playersViewMap.forEach((player, view) -> this.sendReportCumulative(sender, player.getName(), view.cumulativeReport));
                            break;
                        }
                        default: {
                            sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.unknown_parameter_type") + " " + parameters[0]);
                            break;
                        }
                    }
                    break;
                }
                case "start": {
                    this.chunkServer.globalPause = false;
                    sender.sendMessage(ChatColor.YELLOW + this.chunkServer.lang.get(sender, "command.continue_execution"));
                    break;
                }
                case "stop": {
                    this.chunkServer.globalPause = true;
                    sender.sendMessage(ChatColor.YELLOW + this.chunkServer.lang.get(sender, "command.suspension_execution"));
                    break;
                }
                case "permissionCheck": {
                    if (parameters.length < 2) {
                        sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.missing_parameters"));
                        break;
                    }
                    final Player player = Bukkit.getPlayer(parameters[1]);
                    if (player == null) {
                        sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.players_do_not_exist"));
                    }
                    else {
                        this.chunkServer.getView(player).permissionsNeed = true;
                        sender.sendMessage(ChatColor.YELLOW + this.chunkServer.lang.get(sender, "command.rechecked_player_permissions"));
                    }
                    break;
                }
                case "debug": {
                    if (parameters.length < 2) {
                        sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.missing_parameters"));
                        break;
                    }
                    final String s3 = parameters[1];
                    switch (s3) {
                        case "view": {
                            if (parameters.length < 3) {
                                sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.missing_parameters"));
                                break;
                            }
                            final Player player2 = Bukkit.getPlayer(parameters[2]);
                            if (player2 == null) {
                                sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.players_do_not_exist"));
                                break;
                            }
                            this.chunkServer.getView(player2).getMap().debug(sender);
                            break;
                        }
                    }
                    break;
                }
                default: {
                    sender.sendMessage(ChatColor.RED + this.chunkServer.lang.get(sender, "command.unknown_parameter_type") + " " + parameters[0]);
                    break;
                }
            }
        }
        return true;
    }
    
    private void sendReportHead(final CommandSender sender) {
        final String timeSegment = this.chunkServer.lang.get(sender, "command.report.5s") + "/" + this.chunkServer.lang.get(sender, "command.report.1m") + "/" + this.chunkServer.lang.get(sender, "command.report.5m");
        sender.sendMessage(ChatColor.YELLOW + this.chunkServer.lang.get(sender, "command.report.source") + ChatColor.WHITE + " | " + ChatColor.GREEN + this.chunkServer.lang.get(sender, "command.report.fast") + " " + timeSegment + ChatColor.WHITE + " | " + ChatColor.RED + this.chunkServer.lang.get(sender, "command.report.slow") + " " + timeSegment + ChatColor.WHITE + " | " + ChatColor.GOLD + this.chunkServer.lang.get(sender, "command.report.flow") + " " + timeSegment);
    }
    
    private void sendReportCumulative(final CommandSender sender, final String source, final CumulativeReport cumulativeReport) {
        sender.sendMessage(ChatColor.YELLOW + source + ChatColor.WHITE + " | " + ChatColor.GREEN + cumulativeReport.reportLoadFast5s() + "/" + cumulativeReport.reportLoadFast1m() + "/" + cumulativeReport.reportLoadFast5m() + ChatColor.WHITE + " | " + ChatColor.RED + cumulativeReport.reportLoadSlow5s() + "/" + cumulativeReport.reportLoadSlow1m() + "/" + cumulativeReport.reportLoadSlow5m() + ChatColor.WHITE + " | " + ChatColor.GOLD + cumulativeReport.reportConsume5s() + "/" + cumulativeReport.reportConsume1m() + "/" + cumulativeReport.reportConsume5m());
    }
}
