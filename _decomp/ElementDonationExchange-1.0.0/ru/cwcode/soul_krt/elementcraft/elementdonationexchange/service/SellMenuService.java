// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service;

import java.util.concurrent.CompletionStage;
import java.util.UUID;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import org.bukkit.OfflinePlayer;
import java.text.NumberFormat;
import java.util.Locale;
import net.luckperms.api.model.user.User;
import ru.cwcode.tkach.locale.Placeholders;
import java.util.function.Function;
import org.bukkit.Bukkit;
import net.kyori.adventure.audience.Audience;
import java.util.concurrent.CompletableFuture;
import ru.cwcode.tkach.locale.Placeholder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.AnvilGUI;
import java.util.function.Consumer;
import org.bukkit.entity.Player;
import java.util.List;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.SellDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Donate;
import net.luckperms.api.LuckPerms;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository.DonateRepository;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.RequestMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.ExchangeMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.GeneralConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.ElementDonationExchange;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class SellMenuService
{
    private ElementDonationExchange elementDonationExchange;
    private GeneralConfig generalConfig;
    private ExchangeMenuConfig exchangeMenuConfig;
    private RequestMenuConfig requestMenuConfig;
    private DonateRepository donateRepository;
    private Economy economy;
    private LuckPerms luckPerms;
    
    private SellMenuService() {
    }
    
    public SellDonateIngredient getSellDonateIngredient(final Donate donate, final String playerName) {
        final int coinsPrice = donate.calculateCoinsPrice(playerName, new String[0]);
        final int moneyCost = coinsPrice * this.generalConfig.getMoneyPerCoin();
        return new SellDonateIngredient(donate, coinsPrice, moneyCost);
    }
    
    public List<SellDonateIngredient> getSellDonateIngredients(final String category, final String playerName) {
        return this.donateRepository.getDonates(category).stream().map(donate -> donate.toSellIngredient(playerName)).toList();
    }
    
    public List<SellDonateIngredient> getSellDonateIngredients(final String category, final Player player) {
        return this.getSellDonateIngredients(player.getName(), category);
    }
    
    public void requestRecipient(final String title, final Player player, final Consumer<String> onSuccess, final Runnable onClose) {
        final AnvilGUI gui = new AnvilGUI.Builder().plugin((Plugin)this.elementDonationExchange).title(title).itemLeft(new ItemStack(Material.NAME_TAG)).itemRight(this.exchangeMenuConfig.getCloseMenuIngredient().getItem(Placeholder.add((Object)""))).text(player.getName()).onRename((renameText, stateSnapshot) -> {
            final Placeholders placeholders = Placeholder.add("recipient", renameText);
            return this.requestMenuConfig.getRecipientRequestItem().getItem(placeholders);
        }).onClickAsync((slot, stateSnapshot) -> {
            final boolean isClose = slot != 2;
            if (isClose) {
                return CompletableFuture.completedFuture(List.of(AnvilGUI.ResponseAction.run(onClose)));
            }
            else {
                final String recipientName = stateSnapshot.getText();
                final Function<User, List<AnvilGUI.ResponseAction>> checkUser = (Function<User, List<AnvilGUI.ResponseAction>>)(recipientUser -> {
                    if (recipientUser == null) {
                        this.requestMenuConfig.getRecipientRequestMessageIfNotMoney().send((Audience)player);
                        final String newTitle = this.requestMenuConfig.getRecipientRequestTitleIfNotMoney().getLegacySection();
                        return List.of(AnvilGUI.ResponseAction.run(() -> Bukkit.getScheduler().runTask((Plugin)this.elementDonationExchange, () -> this.requestRecipient(newTitle, player, onSuccess, onClose))));
                    }
                    else {
                        return List.of(AnvilGUI.ResponseAction.run(() -> Bukkit.getScheduler().runTask((Plugin)this.elementDonationExchange, () -> onSuccess.accept(recipientName))));
                    }
                });
                final User user = this.luckPerms.getUserManager().getUser(recipientName);
                if (user != null) {
                    return (CompletableFuture<List<AnvilGUI.ResponseAction>>)CompletableFuture.completedFuture(checkUser.apply(user));
                }
                else {
                    return this.luckPerms.getUserManager().lookupUniqueId(recipientName).thenComposeAsync(uuid -> {
                        if (uuid == null) {
                            return CompletableFuture.completedFuture((List<AnvilGUI.ResponseAction>)null);
                        }
                        else {
                            return this.luckPerms.getUserManager().loadUser(uuid, recipientName);
                        }
                    }).thenApply((Function<? super Object, ? extends List<AnvilGUI.ResponseAction>>)checkUser);
                }
            }
        }).onClose(stateSnapshot -> {}).open(player);
    }
    
    public void requestRecipient(final Player player, final Consumer<String> onSuccess, final Runnable onClose) {
        final String title = this.requestMenuConfig.getRecipientRequestTitle().getLegacySection();
        this.requestRecipient(title, player, onSuccess, onClose);
    }
    
    public void requestMoneys(final String title, final Player player, final int minMoney, final int oldMoneyOffered, final Consumer<Integer> onSuccess, final Runnable onClose) {
        final int money = Math.max(minMoney, oldMoneyOffered);
        final String text = NumberFormat.getInstance(Locale.US).format(money);
        final AnvilGUI gui = new AnvilGUI.Builder().plugin((Plugin)this.elementDonationExchange).title(title).itemLeft(new ItemStack(Material.GOLD_INGOT)).itemRight(this.exchangeMenuConfig.getCloseMenuIngredient().getItem(Placeholder.add((Object)""))).text(text).onRename((renameText, stateSnapshot) -> {
            final String input = renameText.trim().replaceAll("\\.", "").replaceAll(",", "");
            if (!this.isValidMoneyOffer(input)) {
                return new ItemStack(Material.AIR);
            }
            else {
                final int moneyOffered = Integer.parseInt(input);
                final String input2 = NumberFormat.getInstance(Locale.US).format(moneyOffered);
                stateSnapshot.getContainer().setRenameText(input2);
                return this.requestMenuConfig.getMoneyRequestItem().getItem(Placeholder.add("money-offered", input2));
            }
        }).onClick((slot, stateSnapshot) -> {
            final boolean isClose = slot != 2;
            if (isClose) {
                return List.of(AnvilGUI.ResponseAction.run(onClose));
            }
            else {
                final String input3 = stateSnapshot.getText().trim().replaceAll("\\.", "").replaceAll(",", "");
                if (!this.isValidMoneyOffer(input3)) {
                    this.requestMenuConfig.getMoneyRequestMessageIfIncorrect().send((Audience)player);
                    final String newTitle = this.requestMenuConfig.getMoneyRequestTitleIfIncorrect().getLegacySection();
                    return List.of(AnvilGUI.ResponseAction.run(() -> this.requestMoneys(newTitle, player, minMoney, oldMoneyOffered, onSuccess, onClose)));
                }
                else {
                    final int moneyOffered2 = Integer.parseInt(input3);
                    if (moneyOffered2 < minMoney) {
                        this.requestMenuConfig.getMoneyRequestMessageIfSmallOffer().send((Audience)player);
                        final String newTitle2 = this.requestMenuConfig.getMoneyRequestTitleIfSmallOffer().getLegacySection();
                        final String newTitle;
                        return List.of(AnvilGUI.ResponseAction.run(() -> this.requestMoneys(newTitle, player, minMoney, oldMoneyOffered, onSuccess, onClose)));
                    }
                    else {
                        final int needMoney = moneyOffered2 - oldMoneyOffered;
                        if (needMoney > 0 && !this.economy.has((OfflinePlayer)player, (double)needMoney)) {
                            this.requestMenuConfig.getMoneyRequestMessageIfNotMoney().send((Audience)player);
                            final String newTitle3 = this.requestMenuConfig.getMoneyRequestTitleIfNotMoney().getLegacySection();
                            final String newTitle;
                            return List.of(AnvilGUI.ResponseAction.run(() -> this.requestMoneys(newTitle, player, minMoney, oldMoneyOffered, onSuccess, onClose)));
                        }
                        else {
                            return List.of(AnvilGUI.ResponseAction.run(() -> onSuccess.accept(moneyOffered)));
                        }
                    }
                }
            }
        }).onClose(stateSnapshot -> {}).open(player);
    }
    
    public void requestMoneys(final Player player, final int minMoney, final int oldMoneyOffered, final Consumer<Integer> onSuccess, final Runnable onClose) {
        final String title = this.requestMenuConfig.getMoneyRequestTitle().getLegacySection();
        this.requestMoneys(title, player, minMoney, oldMoneyOffered, onSuccess, onClose);
    }
    
    private boolean isValidMoneyOffer(final String input) {
        return input.length() <= 10 && NumbersUtils.isInteger(input) && Long.parseLong(input) <= 2147483647L;
    }
}
