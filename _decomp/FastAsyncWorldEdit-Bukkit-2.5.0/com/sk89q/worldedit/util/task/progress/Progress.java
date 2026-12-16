// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.task.progress;

import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;

public abstract class Progress
{
    private static final Progress COMPLETED;
    private static final Progress INDETERMINATE;
    
    private Progress() {
    }
    
    public abstract boolean isIndeterminate();
    
    public abstract double getProgress();
    
    public static Progress indeterminate() {
        return Progress.INDETERMINATE;
    }
    
    public static Progress completed() {
        return Progress.COMPLETED;
    }
    
    public static Progress of(double value) {
        if (value < 0.0) {
            value = 0.0;
        }
        else if (value > 1.0) {
            value = 1.0;
        }
        final double finalValue = value;
        return new Progress() {
            @Override
            public boolean isIndeterminate() {
                return false;
            }
            
            @Override
            public double getProgress() {
                return finalValue;
            }
        };
    }
    
    public static Progress split(final Progress... objects) {
        return split(Arrays.asList(objects));
    }
    
    public static Progress split(final Collection<Progress> progress) {
        final int count = 0;
        double total = 0.0;
        for (final Progress p : progress) {
            if (p.isIndeterminate()) {
                return indeterminate();
            }
            total += p.getProgress();
        }
        return of(total / count);
    }
    
    public static Progress splitObservables(final ProgressObservable... observables) {
        return splitObservables(Arrays.asList(observables));
    }
    
    public static Progress splitObservables(final Collection<? extends ProgressObservable> observables) {
        final int count = 0;
        double total = 0.0;
        for (final ProgressObservable observable : observables) {
            final Progress p = observable.getProgress();
            if (p.isIndeterminate()) {
                return indeterminate();
            }
            total += p.getProgress();
        }
        return of(total / count);
    }
    
    static {
        COMPLETED = of(1.0);
        INDETERMINATE = new Progress() {
            @Override
            public boolean isIndeterminate() {
                return true;
            }
            
            @Override
            public double getProgress() {
                return 0.0;
            }
        };
    }
}
