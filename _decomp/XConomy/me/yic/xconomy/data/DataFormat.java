// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data;

import java.util.Iterator;
import me.yic.xconomy.info.DefaultConfig;
import java.text.DecimalFormatSymbols;
import me.yic.xconomy.XConomyLoad;
import net.md_5.bungee.api.ChatColor;
import me.yic.xconomy.adapter.comp.CChat;
import java.math.RoundingMode;
import java.math.BigDecimal;
import java.text.DecimalFormat;

public class DataFormat
{
    public static boolean isint;
    public static DecimalFormat decimalFormat;
    public static DecimalFormat decimalFormatX;
    public static BigDecimal maxNumber;
    static final String displayformat;
    static final String pluralname;
    static final String singularname;
    
    public static BigDecimal formatString(final String am) {
        final BigDecimal bigDecimal = new BigDecimal(am);
        if (DataFormat.isint) {
            return bigDecimal.setScale(0, RoundingMode.DOWN);
        }
        return bigDecimal.setScale(2, RoundingMode.DOWN);
    }
    
    public static BigDecimal formatdouble(final double am) {
        final BigDecimal bigDecimal = BigDecimal.valueOf(am);
        if (DataFormat.isint) {
            return bigDecimal.setScale(0, RoundingMode.DOWN);
        }
        return bigDecimal.setScale(2, RoundingMode.DOWN);
    }
    
    public static BigDecimal formatBigDecimal(final BigDecimal am) {
        if (DataFormat.isint) {
            return am.setScale(0, RoundingMode.DOWN);
        }
        return am.setScale(2, RoundingMode.DOWN);
    }
    
    public static String shown(final BigDecimal am) {
        if (am.compareTo(BigDecimal.ONE) == 0) {
            return CChat.translateAlternateColorCodes('&', DataFormat.displayformat.replace("%balance%", DataFormat.decimalFormat.format(am)).replace("%format_balance%", getformatbalance(am)).replace("%currencyname%", DataFormat.singularname));
        }
        return CChat.translateAlternateColorCodes('&', DataFormat.displayformat.replace("%balance%", DataFormat.decimalFormat.format(am)).replace("%format_balance%", getformatbalance(am)).replace("%currencyname%", DataFormat.pluralname));
    }
    
    public static String shown(final double am) {
        return shown(BigDecimal.valueOf(am));
    }
    
    public static String PEshownf(final BigDecimal am) {
        if (am.compareTo(BigDecimal.ONE) == 0) {
            return ChatColor.translateAlternateColorCodes('&', DataFormat.displayformat.replace("%balance%", getformatbalance(am)).replace("%format_balance%", getformatbalance(am)).replace("%currencyname%", DataFormat.singularname));
        }
        return ChatColor.translateAlternateColorCodes('&', DataFormat.displayformat.replace("%balance%", getformatbalance(am)).replace("%format_balance%", getformatbalance(am)).replace("%currencyname%", DataFormat.pluralname));
    }
    
    public static boolean isMAX(final BigDecimal am) {
        return am.compareTo(DataFormat.maxNumber) > 0;
    }
    
    public static void load() {
        DataFormat.maxNumber = setmaxnumber();
        DataFormat.isint = XConomyLoad.Config.INTEGER_BAL;
        final String gpoint = XConomyLoad.Config.THOUSANDS_SEPARATOR;
        DataFormat.decimalFormat = new DecimalFormat();
        (DataFormat.decimalFormatX = new DecimalFormat()).setMinimumFractionDigits(2);
        DataFormat.decimalFormatX.setMaximumFractionDigits(2);
        if (DataFormat.isint) {
            DataFormat.decimalFormat.setMinimumFractionDigits(0);
            DataFormat.decimalFormat.setMaximumFractionDigits(0);
        }
        else {
            DataFormat.decimalFormat.setMinimumFractionDigits(2);
            DataFormat.decimalFormat.setMaximumFractionDigits(2);
        }
        if (gpoint != null && gpoint.length() == 1) {
            final DecimalFormatSymbols spoint = new DecimalFormatSymbols();
            spoint.setGroupingSeparator(gpoint.charAt(0));
            DataFormat.decimalFormat.setDecimalFormatSymbols(spoint);
            DataFormat.decimalFormatX.setDecimalFormatSymbols(spoint);
        }
        XConomyLoad.Config.PAYMENT_TAX = setpaymenttax();
    }
    
    private static BigDecimal setmaxnumber() {
        final String maxn = XConomyLoad.Config.MAX_NUMBER;
        final BigDecimal defaultmaxnumber = new BigDecimal("10000000000000000");
        if (maxn == null) {
            return defaultmaxnumber;
        }
        if (maxn.length() > 17) {
            return defaultmaxnumber;
        }
        final BigDecimal mnumber = new BigDecimal(maxn);
        if (mnumber.compareTo(defaultmaxnumber) >= 0) {
            return defaultmaxnumber;
        }
        return mnumber;
    }
    
    private static BigDecimal setpaymenttax() {
        double pt = DefaultConfig.config.getDouble("Settings.payment-tax");
        if (pt < 0.0) {
            pt = 0.0;
        }
        return BigDecimal.valueOf(pt).add(BigDecimal.ONE);
    }
    
    private static String getformatbalance(final BigDecimal bal) {
        if (XConomyLoad.Config.FORMAT_BALANCE == null) {
            return DataFormat.decimalFormat.format(bal);
        }
        if (bal.compareTo(XConomyLoad.Config.FORMAT_BALANCE.get(0)) < 0) {
            return DataFormat.decimalFormat.format(bal);
        }
        BigDecimal x = BigDecimal.ZERO;
        for (final BigDecimal b : XConomyLoad.Config.FORMAT_BALANCE) {
            if (bal.compareTo(b) < 0) {
                break;
            }
            x = b;
        }
        final BigDecimal aa = bal.divide(x, 3, RoundingMode.DOWN);
        return DataFormat.decimalFormatX.format(aa) + XConomyLoad.Config.FORMAT_BALANCE_C.get(x);
    }
    
    static {
        DataFormat.isint = false;
        displayformat = XConomyLoad.Config.DISPLAY_FORMAT;
        pluralname = XConomyLoad.Config.PLURAL_NAME;
        singularname = XConomyLoad.Config.SINGULAR_NAME;
    }
}
