// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.Iterator;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.List;

public abstract class WBCmd
{
    public String name;
    public String permission;
    public boolean hasWorldNameInput;
    public boolean consoleRequiresWorldName;
    public int minParams;
    public int maxParams;
    public String helpText;
    public static final String C_CMD;
    public static final String C_DESC;
    public static final String C_ERR;
    public static final String C_HEAD;
    public static final String C_OPT;
    public static final String C_REQ;
    public static final String CMD_C;
    public static final String CMD_P;
    public List<String> cmdExamplePlayer;
    public List<String> cmdExampleConsole;
    public static final List<String> cmdExamplesConsole;
    public static final List<String> cmdExamplesPlayer;
    
    public WBCmd() {
        this.name = "";
        this.permission = null;
        this.hasWorldNameInput = false;
        this.consoleRequiresWorldName = true;
        this.minParams = 0;
        this.maxParams = 9999;
        this.helpText = null;
        this.cmdExamplePlayer = new ArrayList<String>();
        this.cmdExampleConsole = new ArrayList<String>();
    }
    
    public abstract void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName);
    
    public void cmdStatus(final CommandSender sender) {
    }
    
    public void addCmdExample(final String example) {
        this.addCmdExample(example, true, true, true);
    }
    
    public void addCmdExample(String example, final boolean forPlayer, final boolean forConsole, final boolean prefix) {
        example = example.replace((CharSequence)"<", WBCmd.C_REQ).replace((CharSequence)"[", WBCmd.C_OPT).replace("^", WBCmd.C_CMD).replace((CharSequence)"- ", WBCmd.C_DESC + "- ");
        if (forPlayer) {
            final String exampleP = (prefix ? WBCmd.CMD_P : "") + example.replace((CharSequence)"{", WBCmd.C_OPT).replace("}", "]");
            this.cmdExamplePlayer.add(exampleP);
            WBCmd.cmdExamplesPlayer.add(exampleP);
        }
        if (forConsole) {
            final String exampleC = (prefix ? WBCmd.CMD_C : "") + example.replace((CharSequence)"{", WBCmd.C_REQ).replace("}", ">");
            this.cmdExampleConsole.add(exampleC);
            WBCmd.cmdExamplesConsole.add(exampleC);
        }
    }
    
    public String cmd(final CommandSender sender) {
        return (sender instanceof Player) ? WBCmd.CMD_P : WBCmd.CMD_C;
    }
    
    public String commandEmphasized(final String text) {
        return WBCmd.C_CMD + String.valueOf(ChatColor.UNDERLINE) + text + String.valueOf(ChatColor.RESET);
    }
    
    public String enabledColored(final boolean enabled) {
        return enabled ? (WBCmd.C_REQ + "enabled") : (WBCmd.C_ERR + "disabled");
    }
    
    public String nameEmphasized() {
        return this.commandEmphasized(this.name);
    }
    
    public String nameEmphasizedW() {
        return "{world} " + this.nameEmphasized();
    }
    
    public void sendCmdHelp(final CommandSender sender) {
        for (final String example : (sender instanceof Player) ? this.cmdExamplePlayer : this.cmdExampleConsole) {
            sender.sendMessage(example);
        }
        this.cmdStatus(sender);
        if (this.helpText != null && !this.helpText.isEmpty()) {
            sender.sendMessage(WBCmd.C_DESC + this.helpText);
        }
    }
    
    public void sendErrorAndHelp(final CommandSender sender, final String error) {
        sender.sendMessage(WBCmd.C_ERR + error);
        this.sendCmdHelp(sender);
    }
    
    public boolean strAsBool(String str) {
        str = str.toLowerCase();
        return str.startsWith("y") || str.startsWith("t") || str.startsWith("on") || str.startsWith("+") || str.startsWith("1");
    }
    
    static {
        C_CMD = ChatColor.AQUA.toString();
        C_DESC = ChatColor.WHITE.toString();
        C_ERR = ChatColor.RED.toString();
        C_HEAD = ChatColor.YELLOW.toString();
        C_OPT = ChatColor.DARK_GREEN.toString();
        C_REQ = ChatColor.GREEN.toString();
        CMD_C = WBCmd.C_CMD + "wb ";
        CMD_P = WBCmd.C_CMD + "/wb ";
        cmdExamplesConsole = new ArrayList<String>(48);
        cmdExamplesPlayer = new ArrayList<String>(48);
    }
}
