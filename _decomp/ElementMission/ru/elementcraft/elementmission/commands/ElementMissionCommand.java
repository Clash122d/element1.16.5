// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.commands;

import lombok.Generated;
import java.util.concurrent.ForkJoinPool;
import java.util.List;
import ru.elementcraft.elementmission.repository.entity.MissionEntity;
import ru.elementcraft.elementmission.repository.WrappedCache;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.elementmission.menu.MissionMenuPage;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.elementmission.menu.MissionInventorySession;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementmission.ElementMission;
import ru.elementcraft.elementmission.repository.MissionRepository;
import ru.elementcraft.elementmission.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementmission.command" })
@Route(name = "elementmission")
public class ElementMissionCommand
{
    private final Random random;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final MissionRepository missionRepository;
    private final ElementMission elementMission;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        this.elementMission.reloadMenu();
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getConfigurationReloaded());
    }
    
    @Route(name = "open")
    public final void open(@Arg final Player player, final CommandSender sender) {
        final WrappedCache cache = this.missionRepository.getCachedMissionEntityByUUID(player.getUniqueId());
        final MissionInventorySession missionInventorySession = new MissionInventorySession(cache);
        final MissionEntity missionEntity = cache.getData();
        if (missionEntity != null) {
            if (missionEntity.isFirst()) {
                missionEntity.setFirst(false);
                missionInventorySession.setChanged(true);
                player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getFirstOpenMessage());
            }
            else {
                final List<ComponentWrapper> messages = ((Configuration)this.configurationProvider.get()).getMessages().getOpenMessages();
                final ComponentWrapper randomMessage = messages.get(this.random.nextInt(messages.size()));
                player.sendMessage((ComponentLike)randomMessage);
            }
        }
        Menu.open((PluginPage)MissionMenuPage.MAIN, player, (InventorySession)missionInventorySession);
    }
    
    @Route(name = "set")
    public final void set(@Arg final Player player, @Arg final int count, final CommandSender sender) {
        final WrappedCache cache = this.missionRepository.getCachedMissionEntityByUUID(player.getUniqueId());
        final MissionEntity missionEntity = cache.getData();
        if (missionEntity == null) {
            sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getPlayerNotFound());
            return;
        }
        missionEntity.setMission(count);
        ForkJoinPool.commonPool().execute(() -> this.missionRepository.save(missionEntity));
        sender.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getMissionSet());
    }
    
    @Generated
    public ElementMissionCommand(final ConfigurationProvider<Configuration> configurationProvider, final MissionRepository missionRepository, final ElementMission elementMission) {
        this.random = new Random();
        this.configurationProvider = configurationProvider;
        this.missionRepository = missionRepository;
        this.elementMission = elementMission;
    }
}
