// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.managers;

import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.universal.util.UUIDUtils;
import net.luckperms.api.model.data.NodeMap;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.types.PermissionNode;
import net.luckperms.api.node.Node;
import net.luckperms.api.node.types.InheritanceNode;
import ru.elementcraft.elementtestdonate.utils.LuckPermsUtils;
import ru.elementcraft.elementtestdonate.repository.WrappedCache;
import ru.elementcraft.elementtestdonate.utils.DateUtils;
import ru.elementcraft.commons.paper.ExtensionsKt;
import ru.elementcraft.elementtestdonate.config.LegacyTitleConfigurationReplacer;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import ru.elementcraft.elementtestdonate.config.GroupConfiguration;
import ru.elementcraft.elementtestdonate.repository.entity.TestDonateEntity;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.ScheduledExecutorService;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.elementtestdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementtestdonate.repository.TestDonateRepository;
import ru.elementcraft.elementtestdonate.ElementTestDonate;

public class DonateManager
{
    private final ElementTestDonate elementTestDonate;
    private final TestDonateRepository testDonateRepository;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final ConcurrentMap<UUID, Long> playerInformCooldown;
    private ScheduledExecutorService executor;
    
    public void load() {
        if (this.executor != null) {
            return;
        }
        (this.executor = Executors.newScheduledThreadPool(1, new ThreadFactoryBuilder().setNameFormat("DonateTestScheduler-%d").build())).scheduleWithFixedDelay(() -> {
            Bukkit.getOnlinePlayers().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Player player = iterator.next();
                if (!player.isOnline()) {
                    continue;
                }
                else {
                    try {
                        this.checkAndRemoveDonate(player);
                    }
                    catch (final Exception e) {
                        this.elementTestDonate.getLogger().log(Level.SEVERE, "Failed to check donate for " + player.getName(), (Throwable)e);
                    }
                }
            }
        }, 10L, 10L, TimeUnit.SECONDS);
    }
    
    public void submitCheckAndRemoveDonate(final Player player) {
        this.executor.execute(() -> {
            final TestDonateEntity testDonateEntity = this.testDonateRepository.getTestDonateEntityByUUID(player.getUniqueId());
            if (testDonateEntity != null) {
                testDonateEntity.setAddress(player.getAddress().getHostString());
                this.testDonateRepository.saveTestDonateEntity(testDonateEntity);
            }
            this.checkAndRemoveDonate(player);
        });
    }
    
    public void checkAndRemoveDonate(final Player player) {
        final WrappedCache<UUID, TestDonateEntity> wrappedCache = this.testDonateRepository.getCachedTestDonateEntityByUUID(player.getUniqueId());
        TestDonateEntity testDonateEntity = wrappedCache.getData();
        if (testDonateEntity == null) {
            return;
        }
        if (testDonateEntity.getTestFinishTime() != null && testDonateEntity.getBoughtTime() == null) {
            final TestDonateEntity tmp = this.testDonateRepository.getTestDonateEntityByUUID(player.getUniqueId());
            if (tmp != null) {
                testDonateEntity = tmp;
            }
        }
        if (testDonateEntity.getTestFinishTime() != null && ((Configuration)this.configurationProvider.get()).getDonate().isEnableBuyInform()) {
            if (testDonateEntity.getBoughtTime() == null && testDonateEntity.getCallActionCount() < ((Configuration)this.configurationProvider.get()).getDonate().getMaxBuyInformCount()) {
                final Long lastCallActionTime = testDonateEntity.getLastCallActionTime();
                if (lastCallActionTime != null && System.currentTimeMillis() - lastCallActionTime > ((Configuration)this.configurationProvider.get()).getDonate().getBuyingInformCooldown()) {
                    testDonateEntity.setLastCallActionTime(System.currentTimeMillis());
                    testDonateEntity.setCallActionCount(testDonateEntity.getCallActionCount() + 1);
                    this.testDonateRepository.saveTestDonateEntity(testDonateEntity);
                    final GroupConfiguration groupConfiguration = ((Configuration)this.configurationProvider.get()).getDonate().getGroups().get(testDonateEntity.getGroupName());
                    if (groupConfiguration == null) {
                        return;
                    }
                    player.sendMessage(new JavaComponentReplacer(((Configuration)this.configurationProvider.get()).getMessages().getTestDonateBuy()).replace("{NAME}", (ComponentLike)groupConfiguration.getDisplayName()).get());
                    ExtensionsKt.sendTitle(player, new LegacyTitleConfigurationReplacer(((Configuration)this.configurationProvider.get()).getMessages().getTestDonateBuyTitle()).replace("{NAME}", (ComponentLike)groupConfiguration.getDisplayName()).build());
                }
            }
            return;
        }
        final Long until = testDonateEntity.getUntilTime();
        final String groupName = testDonateEntity.getGroupName();
        if (groupName == null || until == null) {
            return;
        }
        final GroupConfiguration groupConfiguration2 = ((Configuration)this.configurationProvider.get()).getDonate().getGroups().get(groupName);
        if (groupConfiguration2 == null) {
            return;
        }
        final long remainTime = until - System.currentTimeMillis();
        if (remainTime > 0L) {
            final Long playerCooldownData = this.playerInformCooldown.computeIfAbsent(player.getUniqueId(), uuid -> 0L);
            if (System.currentTimeMillis() - playerCooldownData > ((Configuration)this.configurationProvider.get()).getDonate().getTestingInformCooldown()) {
                this.playerInformCooldown.put(player.getUniqueId(), System.currentTimeMillis());
                final String formatTime = DateUtils.formattedTime(remainTime);
                player.sendMessage(new JavaComponentReplacer(((Configuration)this.configurationProvider.get()).getMessages().getTestDonateTesting()).replace("{NAME}", (ComponentLike)groupConfiguration2.getDisplayName()).replace("{TIME}", formatTime).get());
                ExtensionsKt.sendTitle(player, new LegacyTitleConfigurationReplacer(((Configuration)this.configurationProvider.get()).getMessages().getTestDonateTestingTitle()).replace("{NAME}", (ComponentLike)groupConfiguration2.getDisplayName()).replace("{TIME}", formatTime).build());
            }
            return;
        }
        this.removeAndFinishPlayerGroup(testDonateEntity, null, null);
        player.sendMessage(new JavaComponentReplacer(groupConfiguration2.getEndTestMessage()).replace("{NAME}", (ComponentLike)groupConfiguration2.getDisplayName()).get());
        ExtensionsKt.sendTitle(player, new LegacyTitleConfigurationReplacer(groupConfiguration2.getEndTestTitle()).replace("{NAME}", (ComponentLike)groupConfiguration2.getDisplayName()).build());
    }
    
    public void removeAndFinishPlayerGroup(final TestDonateEntity testDonateEntity, final Long boughtTime, final String boughtGroup) {
        final User user = LuckPermsUtils.getUser(testDonateEntity.getUuid());
        final String groupName = testDonateEntity.getGroupName();
        final NodeMap nodeMap = user.data();
        nodeMap.remove((Node)InheritanceNode.builder(groupName).build());
        final GroupConfiguration groupConfiguration = ((Configuration)this.configurationProvider.get()).getDonate().getGroups().get(groupName);
        if (groupConfiguration != null) {
            for (final String permission : groupConfiguration.getAntiPermissions()) {
                nodeMap.remove((Node)((PermissionNode.Builder)PermissionNode.builder(permission).value(false)).build());
            }
        }
        LuckPermsUtils.saveUser(user);
        testDonateEntity.setUntilTime(null);
        testDonateEntity.setTestFinishTime(System.currentTimeMillis());
        testDonateEntity.setLastCallActionTime(System.currentTimeMillis());
        testDonateEntity.setCallActionCount(0);
        testDonateEntity.setBoughtTime(boughtTime);
        testDonateEntity.setBoughtGroup(boughtGroup);
        this.testDonateRepository.saveTestDonateEntity(testDonateEntity);
    }
    
    public void handleGroupBuy(final String playerName, final String newGroupName) {
        final UUID uuid = UUIDUtils.Companion.getOfflineUUIDByPlayerName(playerName);
        final TestDonateEntity testDonateEntity = this.testDonateRepository.getCachedTestDonateEntityByUUID(uuid).getData();
        if (testDonateEntity == null) {
            return;
        }
        this.removeAndFinishPlayerGroup(testDonateEntity, System.currentTimeMillis(), newGroupName);
    }
    
    public void unload() {
        if (this.executor == null) {
            return;
        }
        this.executor.shutdownNow();
        this.executor = null;
    }
    
    @Generated
    public DonateManager(final ElementTestDonate elementTestDonate, final TestDonateRepository testDonateRepository, final ConfigurationProvider<Configuration> configurationProvider) {
        this.playerInformCooldown = new ConcurrentHashMap<UUID, Long>();
        this.executor = null;
        this.elementTestDonate = elementTestDonate;
        this.testDonateRepository = testDonateRepository;
        this.configurationProvider = configurationProvider;
    }
}
