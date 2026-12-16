// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class TSMGetParams implements IParams
{
    private boolean latest;
    private boolean withLabels;
    private String[] selectedLabels;
    
    public static TSMGetParams multiGetParams() {
        return new TSMGetParams();
    }
    
    public TSMGetParams latest() {
        this.latest = true;
        return this;
    }
    
    public TSMGetParams withLabels(final boolean withLabels) {
        this.withLabels = withLabels;
        return this;
    }
    
    public TSMGetParams withLabels() {
        return this.withLabels(true);
    }
    
    public TSMGetParams selectedLabels(final String... labels) {
        this.selectedLabels = labels;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.latest) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.LATEST);
        }
        if (this.withLabels) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.WITHLABELS);
        }
        else if (this.selectedLabels != null) {
            args.add(TimeSeriesProtocol.TimeSeriesKeyword.SELECTED_LABELS);
            for (final String label : this.selectedLabels) {
                args.add(label);
            }
        }
    }
}
