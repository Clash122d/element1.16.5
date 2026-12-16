// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.samples.content.player;

import lombok.Generated;
import org.bukkit.entity.Player;
import splug.slib.commands.exception.HandleArgumentDataException;
import org.bukkit.Bukkit;
import splug.slib.commands.content.ArgumentHandleData;
import java.util.Set;
import splug.slib.commands.content.AbstractArgumentContent;
import org.bukkit.plugin.java.JavaPlugin;

public class PlayerArgumentContent<P extends JavaPlugin, T extends PlayerCommandData> extends AbstractArgumentContent<P, T>
{
    private String incorrectMSG;
    
    public PlayerArgumentContent(final P plugin, final String permission) {
        super(plugin, permission, (Set<String>)null);
        this.incorrectMSG = "§8[§6%plugin%§8] §c\u0418\u0433\u0440\u043e\u043a §6%s §c\u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d";
        this.parseIncorrectMSG(plugin.getName());
    }
    
    public PlayerArgumentContent(final P plugin, final String permission, final String pluginName) {
        super(plugin, permission, (Set<String>)null);
        this.incorrectMSG = "§8[§6%plugin%§8] §c\u0418\u0433\u0440\u043e\u043a §6%s §c\u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d";
        this.parseIncorrectMSG(pluginName);
    }
    
    private void parseIncorrectMSG(final String pluginName) {
        this.incorrectMSG = this.incorrectMSG.replace("%plugin%", pluginName);
    }
    
    @Override
    public void handleArgumentData(final ArgumentHandleData<T> handleData) {
        final String playerName = handleData.getTargetArg();
        final Player player = Bukkit.getPlayerExact(playerName);
        if (player == null) {
            handleData.getSender().sendMessage(this.incorrectMSG.formatted(playerName));
            throw new HandleArgumentDataException(handleData.isLast());
        }
        handleData.getData().setPlayer(player);
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerArgumentContent(incorrectMSG=" + this.incorrectMSG;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerArgumentContent)) {
            return false;
        }
        final PlayerArgumentContent<?, ?> other = (PlayerArgumentContent<?, ?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Object this$incorrectMSG = this.incorrectMSG;
        final Object other$incorrectMSG = other.incorrectMSG;
        if (this$incorrectMSG == null) {
            if (other$incorrectMSG == null) {
                return true;
            }
        }
        else if (this$incorrectMSG.equals(other$incorrectMSG)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerArgumentContent;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        final Object $incorrectMSG = this.incorrectMSG;
        result = result * 59 + (($incorrectMSG == null) ? 43 : $incorrectMSG.hashCode());
        return result;
    }
}
