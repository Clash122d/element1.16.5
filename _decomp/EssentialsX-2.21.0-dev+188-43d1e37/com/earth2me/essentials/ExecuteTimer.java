// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Iterator;
import java.util.ArrayList;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.text.DecimalFormat;
import java.util.List;

public class ExecuteTimer
{
    private final transient List<ExecuteRecord> times;
    private final transient DecimalFormat decimalFormat;
    
    public ExecuteTimer() {
        this.decimalFormat = new DecimalFormat("#0.000", DecimalFormatSymbols.getInstance(Locale.US));
        this.times = new ArrayList<ExecuteRecord>();
    }
    
    public void start() {
        this.times.clear();
        this.mark("start");
    }
    
    public void mark(final String label) {
        if (!this.times.isEmpty() || "start".equals(label)) {
            this.times.add(new ExecuteRecord(label, System.nanoTime()));
        }
    }
    
    public String end() {
        final StringBuilder output = new StringBuilder();
        output.append("execution time: ");
        long time0 = 0L;
        long time2 = 0L;
        long time3 = 0L;
        for (final ExecuteRecord pair : this.times) {
            final String mark = pair.getMark();
            time3 = pair.getTime();
            if (time2 > 0L) {
                final double duration = (time3 - time2) / 1000000.0;
                output.append(mark).append(": ").append(this.decimalFormat.format(duration)).append("ms - ");
            }
            else {
                time0 = time3;
            }
            time2 = time3;
        }
        final double duration = (time2 - time0) / 1000000.0;
        output.append("Total: ").append(this.decimalFormat.format(duration)).append("ms");
        this.times.clear();
        return output.toString();
    }
    
    private static class ExecuteRecord
    {
        private final String mark;
        private final long time;
        
        ExecuteRecord(final String mark, final long time) {
            this.mark = mark;
            this.time = time;
        }
        
        public String getMark() {
            return this.mark;
        }
        
        public long getTime() {
            return this.time;
        }
    }
}
