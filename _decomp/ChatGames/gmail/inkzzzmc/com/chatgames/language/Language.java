// 
// Decompiled by Procyon v0.6.0
// 

package gmail.inkzzzmc.com.chatgames.language;

import org.bukkit.configuration.file.FileConfiguration;
import gmail.inkzzzmc.com.chatgames.utils.FileUtil;
import gmail.inkzzzmc.com.chatgames.utils.Utils;

public enum Language
{
    PREFIX("PREFIX", "&a&lChat Games &8//"), 
    NO_PERMISSION("NO_PERMISSION", "%prefix% &7You don't have permission!"), 
    WINNER("WINNER", "%prefix% &e%player% &7has won the game!"), 
    FORCE_END("FORCE_END", "%prefix% &7No one won the game! The number was: &e%number%&7!"), 
    NEW_GAME("NEW_GAME", "%prefix% &7Solve &e%sum% &7to get rewards!"), 
    MONEY_REWARD("MONEY_REWARD", "%prefix% &7You have been rewarded &e$%amount%&7!");
    
    private final String path;
    private String message;
    
    private Language(final String path, final String message) {
        this.path = path;
        this.message = message;
    }
    
    public String getPath() {
        return this.path;
    }
    
    public String getRawMessage() {
        return this.message;
    }
    
    public String getMessage() {
        return Utils.color(this.getRawMessage().replace("%prefix%", Language.PREFIX.getRawMessage()));
    }
    
    public void setMessage(final String message) {
        this.message = message;
    }
    
    public static void loadMessages() {
        final FileConfiguration file = FileUtil.getFile("messages.yml");
        Language[] values;
        for (int length = (values = values()).length, i = 0; i < length; ++i) {
            final Language l = values[i];
            if (file.getString(l.getPath()) == null) {
                file.set(l.getPath(), (Object)l.getRawMessage());
            }
            else {
                l.setMessage(file.getString(l.getPath()));
            }
        }
        FileUtil.saveFile(file, "messages.yml");
    }
}
