// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.treasury;

import java.util.Optional;
import me.lokka30.treasury.api.common.response.TreasuryException;
import me.lokka30.treasury.api.common.response.FailureReason;
import me.lokka30.treasury.api.economy.response.EconomyException;
import me.lokka30.treasury.api.economy.response.EconomyFailureReason;
import me.lokka30.treasury.api.economy.account.Account;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.black_ixx.playerpoints.models.SortedPlayer;
import java.util.List;
import java.util.Collection;
import me.lokka30.treasury.api.economy.account.PlayerAccount;
import java.util.Objects;
import me.lokka30.treasury.api.economy.response.EconomySubscriber;
import java.util.UUID;
import java.util.Collections;
import me.lokka30.treasury.api.economy.misc.OptionalEconomyApiFeature;
import java.util.Set;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import me.lokka30.treasury.api.economy.currency.Currency;
import org.black_ixx.playerpoints.PlayerPoints;
import me.lokka30.treasury.api.economy.EconomyProvider;

public class PlayerPointsTreasuryLayer implements EconomyProvider
{
    private final PlayerPoints plugin;
    private final Currency currency;
    
    public PlayerPointsTreasuryLayer(final PlayerPoints plugin) {
        this.plugin = plugin;
        this.currency = (Currency)new PointsCurrency(plugin);
    }
    
    public Set<OptionalEconomyApiFeature> getSupportedOptionalEconomyApiFeatures() {
        return Collections.emptySet();
    }
    
    public void hasPlayerAccount(final UUID accountId, final EconomySubscriber<Boolean> subscription) {
        Objects.requireNonNull(accountId);
        Objects.requireNonNull(subscription);
        subscription.succeed((Object)true);
    }
    
    public void retrievePlayerAccount(final UUID accountId, final EconomySubscriber<PlayerAccount> subscription) {
        Objects.requireNonNull(accountId);
        Objects.requireNonNull(subscription);
        final PlayerPointsAccount account = new PlayerPointsAccount(this.plugin, accountId);
        subscription.succeed((Object)account);
    }
    
    public void createPlayerAccount(final UUID accountId, final EconomySubscriber<PlayerAccount> subscription) {
        Objects.requireNonNull(accountId);
        Objects.requireNonNull(subscription);
        final PlayerPointsAccount account = new PlayerPointsAccount(this.plugin, accountId);
        subscription.succeed((Object)account);
    }
    
    public void retrievePlayerAccountIds(final EconomySubscriber<Collection<UUID>> subscription) {
        Objects.requireNonNull(subscription);
        final List<UUID> accountIds = this.plugin.getAPI().getTopSortedPoints().stream().map((Function<? super Object, ?>)SortedPlayer::getUniqueId).collect((Collector<? super Object, ?, List<UUID>>)Collectors.toList());
        subscription.succeed((Object)accountIds);
    }
    
    public void hasAccount(final String identifier, final EconomySubscriber<Boolean> subscription) {
        Objects.requireNonNull(identifier);
        Objects.requireNonNull(subscription);
        try {
            UUID.fromString(identifier);
            subscription.succeed((Object)true);
        }
        catch (final IllegalArgumentException e) {
            subscription.succeed((Object)false);
        }
    }
    
    public void retrieveAccount(final String identifier, final EconomySubscriber<Account> subscription) {
        Objects.requireNonNull(identifier);
        Objects.requireNonNull(subscription);
        subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.ACCOUNT_NOT_FOUND, "Non-player accounts are not supported"));
    }
    
    public void createAccount(final String name, final String identifier, final EconomySubscriber<Account> subscription) {
        Objects.requireNonNull(identifier);
        Objects.requireNonNull(subscription);
        subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.ACCOUNT_NOT_FOUND, "Non-player accounts are not supported"));
    }
    
    public void retrieveAccountIds(final EconomySubscriber<Collection<String>> subscription) {
        Objects.requireNonNull(subscription);
        subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.ACCOUNT_NOT_FOUND, "Non-player accounts are not supported"));
    }
    
    public void retrieveNonPlayerAccountIds(final EconomySubscriber<Collection<String>> subscription) {
        Objects.requireNonNull(subscription);
        subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.FEATURE_NOT_SUPPORTED, "Non-player accounts are not supported"));
    }
    
    public Currency getPrimaryCurrency() {
        return this.currency;
    }
    
    public Optional<Currency> findCurrency(final String identifier) {
        Objects.requireNonNull(identifier);
        if (identifier.equalsIgnoreCase(this.currency.getIdentifier())) {
            return Optional.of(this.currency);
        }
        return Optional.empty();
    }
    
    public Set<Currency> getCurrencies() {
        return Collections.singleton(this.currency);
    }
    
    public void registerCurrency(final Currency currency, final EconomySubscriber<Boolean> subscription) {
        Objects.requireNonNull(currency);
        Objects.requireNonNull(subscription);
        subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.FEATURE_NOT_SUPPORTED, "Currency registration is not supported"));
    }
}
