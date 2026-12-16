// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.api;

import java.lang.reflect.Array;
import me.lucko.spark.api.statistic.types.GenericStatistic;
import me.lucko.spark.api.statistic.types.DoubleStatistic;
import java.util.Arrays;
import me.lucko.spark.api.statistic.Statistic;
import me.lucko.spark.api.statistic.StatisticWindow;

public abstract class AbstractStatistic<W extends Enum<W> & StatisticWindow> implements Statistic<W>
{
    private final String name;
    protected final W[] windows;
    
    protected AbstractStatistic(final String name, final Class<W> enumClass) {
        this.name = name;
        this.windows = enumClass.getEnumConstants();
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public W[] getWindows() {
        return Arrays.copyOf(this.windows, this.windows.length);
    }
    
    public abstract static class Double<W extends Enum<W> & StatisticWindow> extends AbstractStatistic<W> implements DoubleStatistic<W>
    {
        public Double(final String name, final Class<W> enumClass) {
            super(name, enumClass);
        }
        
        @Override
        public double[] poll() {
            final double[] values = new double[this.windows.length];
            for (int i = 0; i < values.length; ++i) {
                values[i] = this.poll(this.windows[i]);
            }
            return values;
        }
    }
    
    public abstract static class Generic<T, W extends Enum<W> & StatisticWindow> extends AbstractStatistic<W> implements GenericStatistic<T, W>
    {
        private final Class<T> typeClass;
        
        public Generic(final String name, final Class<T> typeClass, final Class<W> enumClass) {
            super(name, enumClass);
            this.typeClass = typeClass;
        }
        
        @Override
        public T[] poll() {
            final T[] values = (T[])Array.newInstance(this.typeClass, this.windows.length);
            for (int i = 0; i < values.length; ++i) {
                values[i] = this.poll((W)this.windows[i]);
            }
            return values;
        }
    }
}
