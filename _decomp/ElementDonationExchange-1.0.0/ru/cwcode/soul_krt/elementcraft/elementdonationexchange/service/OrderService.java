// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service;

import ru.cwcode.tkach.minedi.annotation.EventListener;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Donate;
import java.util.Optional;
import java.util.concurrent.CompletionStage;
import java.util.UUID;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.bungeecord.BungeeCordMainChannel;
import org.bukkit.command.CommandSender;
import ru.cwcode.tkach.locale.Placeholder;
import java.util.Iterator;
import net.luckperms.api.cacheddata.CachedPermissionData;
import org.bukkit.OfflinePlayer;
import net.kyori.adventure.audience.Audience;
import java.util.Map;
import java.util.Arrays;
import java.util.Set;
import java.util.Collection;
import org.bukkit.entity.Player;
import net.luckperms.api.model.user.User;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.OrderDTO;
import java.util.ArrayList;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Order;
import java.util.List;
import net.milkbowl.vault.economy.Economy;
import net.luckperms.api.LuckPerms;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.sql.CoinExchangeSqlService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.sql.OrderExchangeSqlService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository.DonateRepository;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.MessageConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.GeneralConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.ElementDonationExchange;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class OrderService
{
    private ElementDonationExchange elementDonationExchange;
    private GeneralConfig generalConfig;
    private MessageConfig messageConfig;
    private DonateRepository donateRepository;
    private OrderExchangeSqlService orderExchangeSqlService;
    private CoinExchangeSqlService coinExchangeSqlService;
    private LuckPerms luckPerms;
    private Economy economy;
    private List<Order> cachedOrders;
    
    private OrderService() {
        this.cachedOrders = new ArrayList<Order>();
    }
    
    private void updateCache() {
        final List<OrderDTO> orders = this.orderExchangeSqlService.getAll();
        orders.stream().map((Function<? super Object, ?>)OrderDTO::getRecipientName).distinct().forEach(recipientName -> {
            final User user = this.luckPerms.getUserManager().getUser(recipientName);
            if (user == null) {
                this.luckPerms.getUserManager().lookupUniqueId(recipientName).thenCompose(uuid -> {
                    if (uuid == null) {
                        return CompletableFuture.completedFuture((Object)null);
                    }
                    else {
                        return this.luckPerms.getUserManager().loadUser(uuid, recipientName);
                    }
                }).join();
            }
            return;
        });
        this.cachedOrders = orders.stream().map(orderDTO -> this.parseOrder(orderDTO).orElse(null)).filter(Objects::nonNull).sorted(Comparator.comparingDouble(Order::calculateProfit).reversed()).collect((Collector<? super Object, ?, List<Order>>)Collectors.toList());
        Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)this.elementDonationExchange, this::updateCache, 20L);
    }
    
    public List<Order> getCachedOrders(final Player player) {
        final String playerName = player.getName();
        return this.cachedOrders.stream().filter(order -> order.getPlayerName().equals(playerName)).toList();
    }
    
    public List<Order> getCachedOrders(final String... categories) {
        if (categories.length == 0) {
            return List.copyOf((Collection<? extends Order>)this.cachedOrders);
        }
        final Set<String> categoriesSet = Arrays.stream(categories).collect((Collector<? super String, ?, Set<String>>)Collectors.toSet());
        return this.cachedOrders.stream().filter(order -> categoriesSet.contains(order.getDonate().getMenuCategory())).toList();
    }
    
    public CompletableFuture<Boolean> createOrder(final Player player, final OrderDTO orderDTO) {
        if (orderDTO.getId() != -1) {
            return CompletableFuture.completedFuture(false);
        }
        return CompletableFuture.supplyAsync(() -> {
            final String playerName = orderDTO.getPlayerName();
            final int count = this.orderExchangeSqlService.get(playerName).size();
            final User user = this.luckPerms.getUserManager().getUser(playerName);
            if (user == null) {
                return Boolean.valueOf(false);
            }
            else {
                final CachedPermissionData cachedData = user.getCachedData().getPermissionData();
                final List<String> permissions = this.generalConfig.getExchangesCount().entrySet().stream().sorted((Comparator<? super Object>)Map.Entry.comparingByValue(Comparator.reverseOrder())).map((Function<? super Object, ? extends String>)Map.Entry::getKey).toList();
                int availableCount = this.generalConfig.getExchangesCount("default");
                permissions.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final String permission = iterator.next();
                    if (cachedData.checkPermission(permission).asBoolean()) {
                        availableCount = this.generalConfig.getExchangesCount().get(permission);
                        break;
                    }
                }
                if (count >= availableCount) {
                    this.messageConfig.youHaveReachedYourOrderLimit.send((Audience)player);
                    return Boolean.valueOf(false);
                }
                else {
                    final int money = orderDTO.getMoneyOffered();
                    final boolean debited = this.economy.has((OfflinePlayer)player, (double)money) && this.economy.withdrawPlayer((OfflinePlayer)player, (double)money).transactionSuccess();
                    if (!debited) {
                        this.messageConfig.notEnoughMoney.send((Audience)player);
                        return Boolean.valueOf(false);
                    }
                    else {
                        final Order order = this.parseOrder(this.orderExchangeSqlService.create(orderDTO)).orElse(null);
                        if (order == null) {
                            this.messageConfig.cantCreateOrder.send((Audience)player);
                            return Boolean.valueOf(false);
                        }
                        else {
                            this.cachedOrders.add(order);
                            this.messageConfig.orderCreatedSuccessfully.send((Audience)player);
                            return Boolean.valueOf(true);
                        }
                    }
                }
            }
        });
    }
    
    public CompletableFuture<Boolean> updateOrder(final Player player, final Order oldOrder, final OrderDTO orderDTO) {
        return CompletableFuture.supplyAsync(() -> {
            final int moneyDifference = orderDTO.getMoneyOffered() - oldOrder.getMoneyOffered();
            if (moneyDifference > 0) {
                final boolean debited = this.economy.has((OfflinePlayer)player, (double)moneyDifference) && this.economy.withdrawPlayer((OfflinePlayer)player, (double)moneyDifference).transactionSuccess();
                if (!debited) {
                    this.messageConfig.notEnoughMoney.send((Audience)player);
                    return Boolean.valueOf(false);
                }
            }
            else {
                this.economy.depositPlayer((OfflinePlayer)player, (double)Math.abs(moneyDifference));
            }
            final boolean isUpdated = this.orderExchangeSqlService.update(orderDTO);
            if (!isUpdated) {
                if (moneyDifference > 0) {
                    this.economy.depositPlayer((OfflinePlayer)player, (double)moneyDifference);
                }
                else {
                    this.economy.withdrawPlayer((OfflinePlayer)player, (double)Math.abs(moneyDifference));
                }
                this.messageConfig.orderNotUpdated.send((Audience)player);
                return Boolean.valueOf(false);
            }
            else {
                this.parseOrder(orderDTO).ifPresent(order -> {
                    this.cachedOrders.remove(order);
                    this.cachedOrders.add(order);
                    return;
                });
                this.messageConfig.orderUpdatedSuccessfully.send((Audience)player);
                return Boolean.valueOf(true);
            }
        });
    }
    
    public CompletableFuture<Boolean> completeOrder(final Player buyer, final Order order) {
        return CompletableFuture.supplyAsync(() -> this.orderExchangeSqlService.complete(order.getId(), orderDTO -> {
            final Order actualOrder = this.parseOrder(orderDTO).orElse(null);
            if (actualOrder == null) {
                return Boolean.valueOf(false);
            }
            else {
                final int coinsPrice = actualOrder.getDonate().calculateCoinsPrice(actualOrder.getRecipientName(), actualOrder.getParams());
                final boolean isTaken = this.coinExchangeSqlService.takeCoins(buyer.getName(), coinsPrice);
                if (!isTaken) {
                    this.messageConfig.notEnoughCoins.send((Audience)buyer);
                    return Boolean.valueOf(false);
                }
                else {
                    final Component donateItem = actualOrder.getDonate().getViewName().get();
                    this.economy.depositPlayer((OfflinePlayer)buyer, (double)actualOrder.getMoneyOffered());
                    this.messageConfig.orderSuccessfullyCompletedBuyer.send((Audience)buyer, Placeholder.add("customer", actualOrder.getPlayerName()).add("recipient", actualOrder.getRecipientName()).add("donate-item", donateItem).add("coins-price", coinsPrice).add("money-offered", actualOrder.getMoneyOffered()));
                    Bukkit.getScheduler().runTask((Plugin)this.elementDonationExchange, () -> {
                        final List<String> commands = actualOrder.getDonate().getCommands(actualOrder.getRecipientName(), actualOrder.getParams());
                        commands.iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final String command = iterator.next();
                            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command);
                        }
                        return;
                    });
                    final String message = this.messageConfig.orderSuccessfullyCompletedCustomer.getLegacySection(Placeholder.add("buyer", buyer.getName()).add("donate-item", donateItem));
                    BungeeCordMainChannel.message((Plugin)this.elementDonationExchange, buyer, actualOrder.getPlayerName(), message);
                    this.orderExchangeSqlService.commit(buyer, orderDTO, coinsPrice);
                    return Boolean.valueOf(true);
                }
            }
        }, () -> this.messageConfig.orderInvalid.send((Audience)buyer)));
    }
    
    public CompletableFuture<Boolean> destroyOrder(final OrderDTO orderDTO) {
        return CompletableFuture.supplyAsync(() -> {
            final User user = this.luckPerms.getUserManager().getUser(orderDTO.getPlayerName());
            if (user == null) {
                return Boolean.valueOf(false);
            }
            else {
                final UUID uuid = user.getUniqueId();
                final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(uuid);
                final boolean isDeleted = this.orderExchangeSqlService.delete(orderDTO.getId());
                if (!isDeleted) {
                    return Boolean.valueOf(false);
                }
                else {
                    final int money = orderDTO.getMoneyOffered();
                    this.economy.depositPlayer(offlinePlayer, (double)money);
                    final Player player = Bukkit.getOnlinePlayers().stream().findFirst().orElse(null);
                    if (player != null) {
                        final String message = this.messageConfig.yourOrderHasDestroyedYouGot$MoneyOffered.getLegacySection(Placeholder.add("money-offered", money));
                        BungeeCordMainChannel.message((Plugin)this.elementDonationExchange, player, orderDTO.getPlayerName(), message);
                    }
                    return Boolean.valueOf(true);
                }
            }
        });
    }
    
    public CompletionStage<Boolean> destroyOrder(final Order order) {
        return (CompletionStage<Boolean>)this.destroyOrder(order.toDTO()).thenApply(isDestroyed -> {
            if (isDestroyed) {
                this.cachedOrders.remove(order);
            }
            return isDestroyed;
        });
    }
    
    public Optional<Order> parseOrder(final OrderDTO orderDTO) {
        final int id = orderDTO.getId();
        if (id == -1) {
            return Optional.empty();
        }
        final String playerName = orderDTO.getPlayerName();
        final String[] donateItem = orderDTO.getDonateItem().split(":");
        final Donate donate = this.donateRepository.get((Object)donateItem[0]).orElse(null);
        if (donate == null) {
            return Optional.empty();
        }
        final String recipientName = orderDTO.getRecipientName();
        final String[] params = (donateItem.length == 2) ? donateItem[1].split("\\.") : new String[0];
        final int coinsPrice = donate.calculateCoinsPrice(recipientName, params);
        if (coinsPrice == 0) {
            this.destroyOrder(orderDTO);
            return Optional.empty();
        }
        final int moneyOffered = orderDTO.getMoneyOffered();
        if (coinsPrice * this.generalConfig.getMoneyPerCoin() > moneyOffered) {
            this.destroyOrder(orderDTO);
            return Optional.empty();
        }
        final long creationTime = orderDTO.getCreationTime();
        if (creationTime + donate.getLifetime() <= System.currentTimeMillis()) {
            this.destroyOrder(orderDTO);
            return Optional.empty();
        }
        final Order order = new Order(id, playerName, donate, recipientName, params, moneyOffered, creationTime);
        return Optional.of(order);
    }
    
    @EventListener
    void onConstructed(final BeanConstructedEvent event) {
        if (!this.orderExchangeSqlService.isConnected()) {
            return;
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.elementDonationExchange, this::updateCache);
    }
}
