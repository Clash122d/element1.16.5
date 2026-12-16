// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.treasury;

import java.time.temporal.Temporal;
import java.util.Collection;
import me.lokka30.treasury.api.economy.transaction.EconomyTransaction;
import me.lokka30.treasury.api.economy.transaction.EconomyTransactionInitiator;
import me.lokka30.treasury.api.common.response.TreasuryException;
import me.lokka30.treasury.api.common.response.FailureReason;
import me.lokka30.treasury.api.economy.response.EconomyException;
import me.lokka30.treasury.api.economy.response.EconomyFailureReason;
import java.util.Objects;
import java.math.BigDecimal;
import me.lokka30.treasury.api.economy.response.EconomySubscriber;
import me.lokka30.treasury.api.economy.currency.Currency;
import org.black_ixx.playerpoints.util.NameFetcher;
import java.util.Optional;
import java.util.UUID;
import org.black_ixx.playerpoints.PlayerPoints;
import me.lokka30.treasury.api.economy.account.PlayerAccount;

public class PlayerPointsAccount implements PlayerAccount
{
    private final PlayerPoints plugin;
    private final UUID uuid;
    
    public PlayerPointsAccount(final PlayerPoints plugin, final UUID uuid) {
        this.plugin = plugin;
        this.uuid = uuid;
    }
    
    public UUID getUniqueId() {
        return this.uuid;
    }
    
    public Optional<String> getName() {
        return Optional.of(NameFetcher.getName(this.uuid));
    }
    
    public void retrieveBalance(final Currency currency, final EconomySubscriber<BigDecimal> subscription) {
        Objects.requireNonNull(currency);
        Objects.requireNonNull(subscription);
        if (!currency.isPrimary()) {
            subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.CURRENCY_NOT_FOUND, "Currency is not supported"));
            return;
        }
        subscription.succeed((Object)new BigDecimal(this.plugin.getAPI().look(this.uuid)));
    }
    
    public void setBalance(final BigDecimal amount, final EconomyTransactionInitiator<?> initiator, final Currency currency, final EconomySubscriber<BigDecimal> subscription) {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(initiator);
        Objects.requireNonNull(currency);
        Objects.requireNonNull(subscription);
        if (!currency.isPrimary()) {
            subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.CURRENCY_NOT_FOUND, "Currency is not supported"));
            return;
        }
        this.plugin.getAPI().set(this.uuid, amount.intValue());
        subscription.succeed((Object)new BigDecimal(this.plugin.getAPI().look(this.uuid)));
    }
    
    public void doTransaction(final EconomyTransaction economyTransaction, final EconomySubscriber<BigDecimal> subscription) {
        Objects.requireNonNull(economyTransaction);
        Objects.requireNonNull(subscription);
        switch (economyTransaction.getTransactionType()) {
            case DEPOSIT: {
                this.plugin.getAPI().give(this.uuid, economyTransaction.getTransactionAmount().intValue());
                subscription.succeed((Object)new BigDecimal(this.plugin.getAPI().look(this.uuid)));
                break;
            }
            case WITHDRAWAL: {
                this.plugin.getAPI().take(this.uuid, economyTransaction.getTransactionAmount().intValue());
                subscription.succeed((Object)new BigDecimal(this.plugin.getAPI().look(this.uuid)));
                break;
            }
            default: {
                subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.FEATURE_NOT_SUPPORTED, "Transaction type not supported"));
                break;
            }
        }
    }
    
    public void deleteAccount(final EconomySubscriber<Boolean> subscription) {
        Objects.requireNonNull(subscription);
        subscription.succeed((Object)this.plugin.getAPI().reset(this.uuid));
    }
    
    public void retrieveHeldCurrencies(final EconomySubscriber<Collection<String>> subscription) {
        Objects.requireNonNull(subscription);
        subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.FEATURE_NOT_SUPPORTED, "Only a primary currency is supported"));
    }
    
    public void retrieveTransactionHistory(final int transactionCount, final Temporal from, final Temporal to, final EconomySubscriber<Collection<EconomyTransaction>> subscription) {
        Objects.requireNonNull(from);
        Objects.requireNonNull(to);
        Objects.requireNonNull(subscription);
        subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.FEATURE_NOT_SUPPORTED, "Transaction history is not supported"));
    }
}
