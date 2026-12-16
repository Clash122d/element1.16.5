// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand;

import it.emmerrei.mycommand.utilities.enums.CommandExecutionMode;
import java.util.HashMap;
import it.emmerrei.mycommand.utilities.enums.ExecuteForType;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import java.util.List;

public class MyCommand
{
    private int Position;
    private String Name;
    private String Command;
    private List<CommandsType> Types;
    private String Alias;
    private List<String> Text;
    private List<String> CommandsToRun;
    private boolean PermissionRequired;
    private String PermissionNode;
    private String PermissionErrorMessage;
    private double Cost;
    private String ItemCost;
    private Long Delaytimer;
    private String ErrorMessage;
    private String IconmenuTitle;
    private int IconmenuSize;
    private List<String> IconmenuCommands;
    private String ScoreboardName;
    private List<String> ScoreboardText;
    private String BungeeServerName;
    private List<String> AllowedWorlds;
    private ExecuteForType ExecuteFor;
    private boolean isRegistered;
    private HashMap<Integer, List<String>> TabCompleter;
    private CommandExecutionMode ExecuteMode;
    private HashMap<String, String> ExtraFieldsString;
    private HashMap<String, List<String>> ExtraFieldsStringList;
    private String FileName;
    private boolean hasOverlay;
    private int required_args;
    private List<String> Disable_on;
    
    public MyCommand(final int Position, final String Name, final String Command, final List<CommandsType> Types, final String Alias, final List<String> Text, final List<String> CommandsToRun, final boolean PermissionRequired, final String PermissionNode, final String PermissionErrorMessage, final double Cost, final String ItemCost, final Long Delaytimer, final String ErrorMessage, final String IconmenuTitle, final int IconmenuSize, final List<String> IconmenuCommands, final String ScoreboardName, final List<String> ScoreboardText, final String BungeeServerName, final List<String> AllowedWorlds, final ExecuteForType ExecuteFor, final boolean isRegistered, final HashMap<Integer, List<String>> TabCompleter, final CommandExecutionMode ExecuteMode, final HashMap<String, String> ExtraFieldsString, final HashMap<String, List<String>> ExtraFieldsStringList, final String FileName, final boolean hasOverlay, final int required_args, final List<String> Disable_on) {
        this.Position = Position;
        this.Name = Name;
        this.Command = Command;
        this.Types = Types;
        this.Alias = Alias;
        this.Text = Text;
        this.CommandsToRun = CommandsToRun;
        this.PermissionRequired = PermissionRequired;
        this.PermissionNode = PermissionNode;
        this.PermissionErrorMessage = PermissionErrorMessage;
        this.Cost = Cost;
        this.ItemCost = ItemCost;
        this.Delaytimer = Delaytimer;
        this.ErrorMessage = ErrorMessage;
        this.IconmenuTitle = IconmenuTitle;
        this.IconmenuSize = IconmenuSize;
        this.IconmenuCommands = IconmenuCommands;
        this.ScoreboardName = ScoreboardName;
        this.ScoreboardText = ScoreboardText;
        this.BungeeServerName = BungeeServerName;
        this.AllowedWorlds = AllowedWorlds;
        this.ExecuteFor = ExecuteFor;
        this.isRegistered = isRegistered;
        this.TabCompleter = TabCompleter;
        this.ExecuteMode = ExecuteMode;
        this.ExtraFieldsString = ExtraFieldsString;
        this.ExtraFieldsStringList = ExtraFieldsStringList;
        this.FileName = FileName;
        this.hasOverlay = hasOverlay;
        this.required_args = required_args;
        this.Disable_on = Disable_on;
    }
    
    public int getPosition() {
        return this.Position;
    }
    
    public String getName() {
        return this.Name;
    }
    
    public String getCommand() {
        return this.Command;
    }
    
    public List<CommandsType> getTypes() {
        return this.Types;
    }
    
    public String getAlias() {
        return this.Alias;
    }
    
    public List<String> getText() {
        return this.Text;
    }
    
    public List<String> getCommandsToRun() {
        return this.CommandsToRun;
    }
    
    public boolean getPermissionRequired() {
        return this.PermissionRequired;
    }
    
    public String getPermissionNode() {
        return this.PermissionNode;
    }
    
    public String getPermissionErrorMessage() {
        return this.PermissionErrorMessage;
    }
    
    public double getCost() {
        return this.Cost;
    }
    
    public String getItemCost() {
        return this.ItemCost;
    }
    
    public Long getDelayinSec() {
        return this.Delaytimer;
    }
    
    public String getErrorMessage() {
        return this.ErrorMessage;
    }
    
    public String getIconmenuTitle() {
        return this.IconmenuTitle;
    }
    
    public int getIconmenuSize() {
        return this.IconmenuSize;
    }
    
    public List<String> getIconmenuCommands() {
        return this.IconmenuCommands;
    }
    
    public String getScoreboardName() {
        return this.ScoreboardName;
    }
    
    public List<String> getScoreboardText() {
        return this.ScoreboardText;
    }
    
    public String getBungeeServerName() {
        return this.BungeeServerName;
    }
    
    public List<String> getAllowedWorlds() {
        return this.AllowedWorlds;
    }
    
    public ExecuteForType getExecuteFor() {
        return this.ExecuteFor;
    }
    
    public boolean isRegistered() {
        return this.isRegistered;
    }
    
    public HashMap<Integer, List<String>> getTabCompletions() {
        return this.TabCompleter;
    }
    
    public CommandExecutionMode getExecuteMode() {
        return this.ExecuteMode;
    }
    
    public HashMap<String, String> getExtraFieldsString() {
        return this.ExtraFieldsString;
    }
    
    public HashMap<String, List<String>> getExtraFieldsStringList() {
        return this.ExtraFieldsStringList;
    }
    
    public String getFileName() {
        return this.FileName;
    }
    
    public boolean hasOverlay() {
        return this.hasOverlay;
    }
    
    public int getRequiredArgs() {
        return this.required_args;
    }
    
    public List<String> get_when_to_disable_list() {
        return this.Disable_on;
    }
}
