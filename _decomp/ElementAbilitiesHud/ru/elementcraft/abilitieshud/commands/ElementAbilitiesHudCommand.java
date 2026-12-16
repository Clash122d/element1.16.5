// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.commands;

import ru.elementcraft.abilitieshud.AbilitiesHud;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "elementabilitieshud")
@Permission({ "elementabilitieshud.admin" })
public class ElementAbilitiesHudCommand
{
    @Route(name = "reload")
    public void reload(final CommandSender sender) {
        AbilitiesHud.getSettingsProvider().reload();
        AbilitiesHud.getDescriptionsProvider().reload();
        AbilitiesHud.getModelsActiveProvider().reload();
        AbilitiesHud.getModelsCooldownProvider().reload();
        AbilitiesHud.getInstance().loadSettings(true);
    }
}
