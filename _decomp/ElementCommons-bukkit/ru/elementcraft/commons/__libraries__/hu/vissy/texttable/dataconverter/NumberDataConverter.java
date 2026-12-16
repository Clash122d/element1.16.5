// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataconverter;

import java.math.RoundingMode;
import java.text.NumberFormat;

public class NumberDataConverter<T extends Number> implements DataConverter<T>
{
    NumberFormat formatter;
    
    public static NumberDataConverter<Double> defaultDoubleFormatter() {
        final NumberFormat formatter = NumberFormat.getInstance();
        formatter.setMaximumFractionDigits(2);
        formatter.setMinimumFractionDigits(2);
        formatter.setGroupingUsed(false);
        formatter.setRoundingMode(RoundingMode.HALF_UP);
        return new NumberDataConverter<Double>(formatter);
    }
    
    public static NumberDataConverter<Integer> defaultIntegerFormatter() {
        final NumberFormat formatter = NumberFormat.getInstance();
        formatter.setMaximumFractionDigits(0);
        formatter.setMinimumFractionDigits(0);
        formatter.setGroupingUsed(true);
        formatter.setRoundingMode(RoundingMode.UNNECESSARY);
        return new NumberDataConverter<Integer>(formatter);
    }
    
    public static NumberDataConverter<Long> defaultLongFormatter() {
        final NumberFormat formatter = NumberFormat.getInstance();
        formatter.setMaximumFractionDigits(0);
        formatter.setMinimumFractionDigits(0);
        formatter.setGroupingUsed(true);
        formatter.setRoundingMode(RoundingMode.UNNECESSARY);
        return new NumberDataConverter<Long>(formatter);
    }
    
    public NumberDataConverter(final NumberFormat formatter) {
        this.formatter = formatter;
    }
    
    @Override
    public String convert(final T data) {
        if (data == null) {
            return null;
        }
        return this.formatter.format(data);
    }
}
