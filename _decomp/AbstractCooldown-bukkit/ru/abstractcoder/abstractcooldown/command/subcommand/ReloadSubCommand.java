// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.command.subcommand;

import org.bukkit.command.CommandSender;
import ru.abstractcoder.abstractcooldown.yml.LanguageConfig;
import ru.abstractcoder.abstractcooldown.yml.MainConfig;

public class ReloadSubCommand extends SubCommand
{
    private final MainConfig mainConfig;
    private final LanguageConfig languageConfig;
    
    public ReloadSubCommand(final MainConfig mainConfig, final LanguageConfig languageConfig) {
        super("reload", 1, "&b/acd reload &f- \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u044c \u043a\u043e\u043d\u0444\u0438\u0433 \u0438 \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u044f");
        this.mainConfig = mainConfig;
        this.languageConfig = languageConfig;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args) {
        this.mainConfig.reload();
        this.languageConfig.reload();
        sender.sendMessage(this.languageConfig.getMsg("reloaded", true, new String[0]));
    }
}
