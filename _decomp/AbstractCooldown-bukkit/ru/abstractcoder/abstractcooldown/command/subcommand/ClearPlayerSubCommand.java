// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.command.subcommand;

import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import ru.abstractcoder.abstractcooldown.yml.LanguageConfig;
import ru.abstractcoder.abstractcooldown.cooldown.CooldownCleaner;

public class ClearPlayerSubCommand extends SubCommand
{
    private final CooldownCleaner cooldownCleaner;
    private final LanguageConfig languageConfig;
    
    public ClearPlayerSubCommand(final CooldownCleaner cooldownCleaner, final LanguageConfig languageConfig) {
        super("clearplayer", 2, "&b/acd clearplayer <\u0438\u0433\u0440\u043e\u043a> &f- \u043e\u0447\u0438\u0441\u0442\u0438\u0442\u044c \u0432\u0441\u0435 \u043a\u0443\u043b\u0434\u0430\u0443\u043d\u044b \u0434\u043b\u044f \u0443\u043a\u0430\u0437\u0430\u043d\u043d\u043e\u0433\u043e \u0438\u0433\u0440\u043e\u043a\u0430");
        this.cooldownCleaner = cooldownCleaner;
        this.languageConfig = languageConfig;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args) {
        final Player player = Bukkit.getPlayer(args[1]);
        if (player == null) {
            sender.sendMessage(this.languageConfig.getMsg("playerNotOnline", true, args[1]));
            return;
        }
        this.cooldownCleaner.clearFor(player.getUniqueId());
        sender.sendMessage(this.languageConfig.getMsg("playerCleaned", true, player.getName()));
    }
}
