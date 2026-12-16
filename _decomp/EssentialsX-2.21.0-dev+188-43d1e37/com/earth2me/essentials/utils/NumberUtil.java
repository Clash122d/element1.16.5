// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import java.math.RoundingMode;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import com.earth2me.essentials.commands.InvalidModifierException;
import com.earth2me.essentials.I18n;
import net.ess3.api.IEssentials;
import java.text.NumberFormat;
import java.util.Locale;
import java.text.DecimalFormat;
import java.math.BigDecimal;

public final class NumberUtil
{
    private static final BigDecimal THOUSAND;
    private static final BigDecimal MILLION;
    private static final BigDecimal BILLION;
    private static final BigDecimal TRILLION;
    private static final DecimalFormat twoDPlaces;
    private static final DecimalFormat currencyFormat;
    private static Locale PRETTY_LOCALE;
    private static NumberFormat PRETTY_FORMAT;
    
    private NumberUtil() {
    }
    
    public static void internalSetPrettyFormat(final NumberFormat prettyFormat) {
        NumberUtil.PRETTY_FORMAT = prettyFormat;
    }
    
    public static String shortCurrency(final BigDecimal value, final IEssentials ess) {
        if (ess.getSettings().isCurrencySymbolSuffixed()) {
            return formatAsCurrency(value) + ess.getSettings().getCurrencySymbol();
        }
        return ess.getSettings().getCurrencySymbol() + formatAsCurrency(value);
    }
    
    public static String formatDouble(final double value) {
        return NumberUtil.twoDPlaces.format(value);
    }
    
    public static String formatAsCurrency(final BigDecimal value) {
        String str = NumberUtil.currencyFormat.format(value);
        if (str.endsWith(".00")) {
            str = str.substring(0, str.length() - 3);
        }
        return str;
    }
    
    public static String formatAsPrettyCurrency(final BigDecimal value) {
        String str = NumberUtil.PRETTY_FORMAT.format(value);
        if (str.endsWith(".00")) {
            str = str.substring(0, str.length() - 3);
        }
        return str;
    }
    
    public static String displayCurrency(final BigDecimal value, final IEssentials ess) {
        return displayCurrency(value, ess, false);
    }
    
    public static String displayCurrencyExactly(final BigDecimal value, final IEssentials ess) {
        return displayCurrency(value, ess, true);
    }
    
    private static String displayCurrency(final BigDecimal value, final IEssentials ess, final boolean exact) {
        String currency = exact ? value.toPlainString() : formatAsPrettyCurrency(value);
        String sign = "";
        if (value.signum() < 0) {
            currency = currency.substring(1);
            sign = "-";
        }
        if (ess.getSettings().isCurrencySymbolSuffixed()) {
            return sign + I18n.tlLiteral("currency", currency, ess.getSettings().getCurrencySymbol());
        }
        return sign + I18n.tlLiteral("currency", ess.getSettings().getCurrencySymbol(), currency);
    }
    
    public static String sanitizeCurrencyString(final String input, final IEssentials ess) {
        return input.replace(ess.getSettings().getCurrencySymbol(), "");
    }
    
    public static boolean isInt(final String sInt) {
        try {
            Integer.parseInt(sInt);
        }
        catch (final NumberFormatException e) {
            return false;
        }
        return true;
    }
    
    public static boolean isLong(final String sLong) {
        try {
            Long.parseLong(sLong);
        }
        catch (final NumberFormatException e) {
            return false;
        }
        return true;
    }
    
    public static boolean isPositiveInt(final String sInt) {
        return isInt(sInt) && Integer.parseInt(sInt) > 0;
    }
    
    public static boolean isNumeric(final String sNum) {
        for (final char sChar : sNum.toCharArray()) {
            if (!Character.isDigit(sChar)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isHexadecimal(final String sNum) {
        try {
            Integer.parseInt(sNum, 16);
            return true;
        }
        catch (final NumberFormatException e) {
            return false;
        }
    }
    
    public static BigDecimal parseStringToBDecimal(final String sArg, final Locale locale) throws ParseException, InvalidModifierException {
        if (sArg.isEmpty()) {
            throw new IllegalArgumentException();
        }
        final String sanitizedString = sArg.replaceAll("[^0-9.,]", "");
        BigDecimal multiplier = null;
        final String upperCase = sArg.replace(sanitizedString, "").toUpperCase();
        switch (upperCase) {
            case "": {
                break;
            }
            case "K": {
                multiplier = NumberUtil.THOUSAND;
                break;
            }
            case "M": {
                multiplier = NumberUtil.MILLION;
                break;
            }
            case "B": {
                multiplier = NumberUtil.BILLION;
                break;
            }
            case "T": {
                multiplier = NumberUtil.TRILLION;
                break;
            }
            default: {
                throw new InvalidModifierException();
            }
        }
        final NumberFormat format = NumberFormat.getInstance(locale);
        final Number parsed = format.parse(sanitizedString);
        BigDecimal amount = new BigDecimal(parsed.toString());
        if (multiplier != null) {
            amount = amount.multiply(multiplier);
        }
        return amount;
    }
    
    public static BigDecimal parseStringToBDecimal(final String sArg) throws ParseException, InvalidModifierException {
        return parseStringToBDecimal(sArg, NumberUtil.PRETTY_LOCALE);
    }
    
    public static int constrainToRange(final int value, final int min, final int max) {
        return Math.min(Math.max(value, min), max);
    }
    
    static {
        THOUSAND = new BigDecimal(1000);
        MILLION = new BigDecimal(1000000);
        BILLION = new BigDecimal(1000000000);
        TRILLION = new BigDecimal(1000000000000L);
        twoDPlaces = new DecimalFormat("#,###.##");
        currencyFormat = new DecimalFormat("#0.00", DecimalFormatSymbols.getInstance(Locale.US));
        NumberUtil.PRETTY_LOCALE = Locale.US;
        NumberUtil.PRETTY_FORMAT = NumberFormat.getInstance(NumberUtil.PRETTY_LOCALE);
        NumberUtil.twoDPlaces.setRoundingMode(RoundingMode.HALF_UP);
        NumberUtil.currencyFormat.setRoundingMode(RoundingMode.FLOOR);
        NumberUtil.PRETTY_FORMAT.setRoundingMode(RoundingMode.FLOOR);
        NumberUtil.PRETTY_FORMAT.setGroupingUsed(true);
        NumberUtil.PRETTY_FORMAT.setMinimumFractionDigits(2);
        NumberUtil.PRETTY_FORMAT.setMaximumFractionDigits(2);
    }
}
