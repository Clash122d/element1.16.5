// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.treasury;

import java.util.Locale;
import org.black_ixx.playerpoints.config.SettingKey;
import java.util.UUID;
import me.lokka30.treasury.api.common.response.TreasuryException;
import me.lokka30.treasury.api.common.response.FailureReason;
import me.lokka30.treasury.api.economy.response.EconomyException;
import me.lokka30.treasury.api.economy.response.EconomyFailureReason;
import java.util.Objects;
import me.lokka30.treasury.api.economy.response.EconomySubscriber;
import java.math.BigDecimal;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.manager.LocaleManager;
import me.lokka30.treasury.api.economy.currency.Currency;

public class PointsCurrency implements Currency
{
    private final LocaleManager localeManager;
    
    public PointsCurrency(final RosePlugin rosePlugin) {
        this.localeManager = rosePlugin.getManager(LocaleManager.class);
    }
    
    public String getIdentifier() {
        return "Points";
    }
    
    public String getSymbol() {
        return "";
    }
    
    public char getDecimal() {
        return PointsUtils.getDecimalSeparator();
    }
    
    public String getDisplayNameSingular() {
        return this.localeManager.getLocaleMessage("currency-singular");
    }
    
    public String getDisplayNamePlural() {
        return this.localeManager.getLocaleMessage("currency-plural");
    }
    
    public int getPrecision() {
        return 0;
    }
    
    public boolean isPrimary() {
        return true;
    }
    
    public void to(final Currency currency, final BigDecimal amount, final EconomySubscriber<BigDecimal> subscription) {
        Objects.requireNonNull(currency);
        Objects.requireNonNull(amount);
        Objects.requireNonNull(subscription);
        subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.FEATURE_NOT_SUPPORTED, "Currency conversion not supported"));
    }
    
    public void parse(final String formatted, final EconomySubscriber<BigDecimal> subscription) {
        Objects.requireNonNull(formatted);
        Objects.requireNonNull(subscription);
        try {
            subscription.succeed((Object)new BigDecimal(Integer.parseInt(formatted)));
        }
        catch (final NumberFormatException e) {
            subscription.fail((TreasuryException)new EconomyException((FailureReason)EconomyFailureReason.NUMBER_PARSING_ERROR));
        }
    }
    
    public BigDecimal getStartingBalance(final UUID playerID) {
        return new BigDecimal(SettingKey.STARTING_BALANCE.get());
    }
    
    public String format(final BigDecimal amount, final Locale locale) {
        Objects.requireNonNull(amount);
        return PointsUtils.formatPoints(amount.longValue());
    }
    
    public String format(final BigDecimal amount, final Locale locale, final int precision) {
        return this.format(amount, locale);
    }
}
