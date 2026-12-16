// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Permissions;

import java.util.HashSet;
import java.util.Set;

public class PermissionInfo
{
    private String permission;
    private boolean enabled;
    private Long delay;
    private Long lastChecked;
    private Double maxValue;
    private Double minValue;
    private Set<String> values;
    
    public PermissionInfo(final String permission, final Long delay) {
        this.enabled = false;
        this.delay = 1000L;
        this.lastChecked = null;
        this.maxValue = null;
        this.minValue = null;
        this.values = new HashSet<String>();
        this.permission = permission;
        if (delay != null) {
            this.delay = delay;
        }
    }
    
    public boolean isTimeToRecalculate() {
        return this.lastChecked == null || this.delay + this.lastChecked < System.currentTimeMillis();
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public void setPermission(final String permission) {
        this.permission = permission;
    }
    
    public Long getDelay() {
        return this.delay;
    }
    
    public void setDelay(final long delay) {
        this.delay = delay;
    }
    
    public Long getLastChecked() {
        if (this.lastChecked == null) {
            this.lastChecked = System.currentTimeMillis();
        }
        return this.lastChecked;
    }
    
    public void setLastChecked(final long lastChecked) {
        this.lastChecked = lastChecked;
    }
    
    public Double getMaxValue() {
        return this.maxValue;
    }
    
    public Double getMaxValue(final double defaultV) {
        return (this.maxValue == null) ? defaultV : ((this.maxValue > defaultV) ? this.maxValue : defaultV);
    }
    
    public int getMaxValue(final int defaultV) {
        return (this.maxValue == null) ? defaultV : ((this.maxValue > defaultV) ? this.maxValue.intValue() : defaultV);
    }
    
    public void setMaxValue(final Double maxValue) {
        this.maxValue = maxValue;
    }
    
    public Double getMinValue() {
        return this.minValue;
    }
    
    public Double getMinValue(final double defaultV) {
        return (this.minValue == null) ? defaultV : ((this.minValue < defaultV) ? this.minValue : defaultV);
    }
    
    public int getMinValue(final int defaultV) {
        return (this.minValue == null) ? defaultV : ((this.minValue < defaultV) ? this.minValue.intValue() : defaultV);
    }
    
    public void setMinValue(final Double minValue) {
        this.minValue = minValue;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    public Set<String> getValues() {
        return this.values;
    }
    
    public void addValue(final String value) {
        this.values.add(value);
    }
}
