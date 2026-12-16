// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.commands;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.elementtestdonate.menu.TestDonateMenuPage;
import ru.elementcraft.elementtestdonate.menu.TestDonateInventorySession;
import ru.elementcraft.elementtestdonate.utils.DateUtils;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import java.time.Duration;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementtestdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "test.command" })
@Route(name = "testdonate")
public class TestDonateCommand
{
    private final ConfigurationProvider<Configuration> configurationWrapper;
    
    @Execute
    public final void onTestCommand(final CommandSender sender) {
        if (!(sender instanceof Player)) {
            return;
        }
        final Player player = (Player)sender;
        final int playTime = player.getStatistic(Statistic.PLAY_ONE_MINUTE) * 60 * 1000;
        final long needPlayTimeMillis = Duration.ofMinutes(((Configuration)this.configurationWrapper.get()).getRequirePlayTimeMinutes()).toMillis();
        if (playTime < needPlayTimeMillis) {
            player.sendMessage(new JavaComponentReplacer(((Configuration)this.configurationWrapper.get()).getMessages().getNeedPlayTime()).replace("{TIME}", DateUtils.formattedTime(needPlayTimeMillis - playTime)).get());
            return;
        }
        final TestDonateInventorySession testDonateInventorySession = new TestDonateInventorySession();
        Menu.open((PluginPage)TestDonateMenuPage.MAIN, player, (InventorySession)testDonateInventorySession);
    }
    
    @Generated
    public TestDonateCommand(final ConfigurationProvider<Configuration> configurationWrapper) {
        this.configurationWrapper = configurationWrapper;
    }
}
