// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpromo.listeners;

import lombok.Generated;
import ru.elementcraft.elementdailyrewards.events.DailyRewardEvent;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import ru.elementcraft.elementpromo.Promo;
import com.projectkorra.projectkorra.BendingPlayer;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.elementpromo.config.PromoConfiguration;
import java.util.Locale;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import ru.elementcraft.elementpromo.repository.entity.PromoEntity;
import java.util.List;
import ru.elementcraft.elementpromo.CachedPlayerPromo;
import org.bukkit.entity.Player;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.elementcraft.elementpromo.repository.PromoRepository;
import ru.elementcraft.elementpromo.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementpromo.ElementPromo;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final ElementPromo elementPromo;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final PromoRepository promoRepository;
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        final CachedPlayerPromo cachedPlayerPromo = this.promoRepository.getCachedPlayerPromo(player.getUniqueId());
        ForkJoinPool.commonPool().execute(() -> {
            final List<PromoEntity> promoEntityList = this.promoRepository.getAllPromoByUUID(player.getUniqueId());
            cachedPlayerPromo.recreatePromos(promoEntityList);
        });
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onPlayerCommandPreprocessEvent(final PlayerCommandPreprocessEvent e) {
        final String commands = e.getMessage();
        final String[] args = commands.split(" ");
        if (args.length == 0) {
            return;
        }
        final String name = args[0].toLowerCase(Locale.ROOT).replaceFirst("/", "");
        final PromoConfiguration promoConfiguration = ((Configuration)this.configurationProvider.get()).getPromo().getPromos().get(name);
        if (promoConfiguration == null) {
            return;
        }
        if (!promoConfiguration.isEnabled()) {
            return;
        }
        e.setCancelled(true);
        final Player player = e.getPlayer();
        final CachedPlayerPromo cachedPlayerPromo = this.promoRepository.getCachedPlayerPromo(player.getUniqueId());
        final Promo promo = cachedPlayerPromo.getPromo(name);
        if (promo != null) {
            player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getPromoExists());
            return;
        }
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bendingPlayer == null) {
            return;
        }
        if (!bendingPlayer.hasElements()) {
            player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getElementIsNotSet());
            return;
        }
        ForkJoinPool.commonPool().execute(() -> {
            final String address = player.getAddress().getHostName();
            final List<PromoEntity> foundAddresses = this.promoRepository.getAllPromoByAddress(address);
            if (!foundAddresses.isEmpty()) {
                player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getMultiAccountDetected());
            }
            else {
                final long until = System.currentTimeMillis() + promoConfiguration.getDuration();
                cachedPlayerPromo.addPromo(new Promo(name, until));
                this.promoRepository.save(new PromoEntity(player.getUniqueId(), name, address, until));
                Bukkit.getScheduler().runTask((Plugin)this.elementPromo, () -> {
                    promoConfiguration.getCommands().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final String command = iterator.next();
                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("{PLAYER}", player.getName()));
                    }
                    player.sendMessage((ComponentLike)promoConfiguration.getAcceptedMessage());
                });
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onAbilityDamageEntityEvent(final AbilityDamageEntityEvent e) {
        final Player player = e.getSource();
        if (player == null) {
            return;
        }
        double multiplier = 0.0;
        final CachedPlayerPromo cachedPlayerPromo = this.promoRepository.getCachedPlayerPromo(player.getUniqueId());
        for (final Promo promo : cachedPlayerPromo.getAllPromos()) {
            if (promo.until() - System.currentTimeMillis() <= 0L) {
                continue;
            }
            final PromoConfiguration promoConfig = ((Configuration)this.configurationProvider.get()).getPromo().getPromos().get(promo.name());
            if (promoConfig == null) {
                continue;
            }
            multiplier += promoConfig.getMagicDamage();
        }
        if (multiplier > 0.0) {
            e.setDamage(e.getDamage() * (1.0 + multiplier));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onDailyRewardEvent(final DailyRewardEvent e) {
        final Player player = e.getPlayer();
        int count = 0;
        final CachedPlayerPromo cachedPlayerPromo = this.promoRepository.getCachedPlayerPromo(player.getUniqueId());
        for (final Promo promo : cachedPlayerPromo.getAllPromos()) {
            if (promo.until() - System.currentTimeMillis() <= 0L) {
                continue;
            }
            final PromoConfiguration promoConfig = ((Configuration)this.configurationProvider.get()).getPromo().getPromos().get(promo.name());
            if (promoConfig == null) {
                continue;
            }
            count += promoConfig.getDailyRewardsCount();
        }
        if (count > 0) {
            e.setCount(e.getCount() + count);
        }
    }
    
    @Generated
    public PlayerListener(final ElementPromo elementPromo, final ConfigurationProvider<Configuration> configurationProvider, final PromoRepository promoRepository) {
        this.elementPromo = elementPromo;
        this.configurationProvider = configurationProvider;
        this.promoRepository = promoRepository;
    }
}
