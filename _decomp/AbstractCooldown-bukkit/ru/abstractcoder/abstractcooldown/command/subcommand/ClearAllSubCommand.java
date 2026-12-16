// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.command.subcommand;

import org.bukkit.command.CommandSender;
import ru.abstractcoder.abstractcooldown.yml.LanguageConfig;
import ru.abstractcoder.abstractcooldown.cooldown.CooldownCleaner;

public class ClearAllSubCommand extends SubCommand
{
    private final CooldownCleaner cooldownCleaner;
    private final LanguageConfig languageConfig;
    
    public ClearAllSubCommand(final CooldownCleaner cooldownCleaner, final LanguageConfig languageConfig) {
        super("clearall", 1, "&b/acd clearall &f- \u043e\u0447\u0438\u0441\u0442\u0438\u0442\u044c \u0432\u0441\u0435 \u043a\u0443\u043b\u0434\u0430\u0443\u043d\u044b");
        this.cooldownCleaner = cooldownCleaner;
        this.languageConfig = languageConfig;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args) {
        this.cooldownCleaner.clearAll();
        sender.sendMessage(this.languageConfig.getMsg("allCleaned", true, new String[0]));
    }
}
