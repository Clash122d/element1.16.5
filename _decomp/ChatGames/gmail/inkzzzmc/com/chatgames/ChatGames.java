// 
// Decompiled by Procyon v0.6.0
// 

package gmail.inkzzzmc.com.chatgames;

import lombok.Generated;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import gmail.inkzzzmc.com.chatgames.listeners.ChatListener;
import org.black_ixx.playerpoints.PlayerPoints;
import gmail.inkzzzmc.com.chatgames.language.Language;
import java.io.IOException;
import gmail.inkzzzmc.com.chatgames.utils.FileUtil;
import gmail.inkzzzmc.com.chatgames.threads.GameTimer;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatGames extends JavaPlugin
{
    private static ChatGames instance;
    private VariablesController variablesController;
    private GameTimer gameTimer;
    
    public void onEnable() {
        ChatGames.instance = this;
        this.getConfig().options().copyDefaults(true);
        this.saveDefaultConfig();
        this.variablesController = new VariablesController(this);
        try {
            FileUtil.getFile("messages.yml", true);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        Language.loadMessages();
        final Economy economy = this.getEconomy();
        final PlayerPointsAPI playerPointsAPI = PlayerPoints.getInstance().getAPI();
        this.getServer().getPluginManager().registerEvents((Listener)new ChatListener(economy, playerPointsAPI, this.variablesController), (Plugin)this);
        (this.gameTimer = new GameTimer(this.variablesController)).runTaskTimer((Plugin)this, 20L, 20L);
        this.getLogger().info("Plugin successfully enabled!");
    }
    
    public void onDisable() {
        this.gameTimer.cancel();
        this.getLogger().info("Plugin successfully disabled!");
    }
    
    public static ChatGames getInstance() {
        return ChatGames.instance;
    }
    
    private Economy getEconomy() {
        final RegisteredServiceProvider<Economy> economyProvider = (RegisteredServiceProvider<Economy>)this.getServer().getServicesManager().getRegistration((Class)Economy.class);
        if (economyProvider != null) {
            return (Economy)economyProvider.getProvider();
        }
        return null;
    }
    
    @Generated
    public VariablesController getVariablesController() {
        return this.variablesController;
    }
    
    @Generated
    public GameTimer getGameTimer() {
        return this.gameTimer;
    }
}
