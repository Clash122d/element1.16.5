// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.config;

import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldedit.util.report.Unreported;
import com.sk89q.util.yaml.YAMLProcessor;

public abstract class YamlWorldConfiguration extends WorldConfiguration
{
    @Unreported
    protected YAMLProcessor parentConfig;
    @Unreported
    protected YAMLProcessor config;
    
    public boolean getBoolean(final String node, final boolean def) {
        final boolean val = this.parentConfig.getBoolean(node, def);
        if (this.config.getProperty(node) != null) {
            return this.config.getBoolean(node, def);
        }
        return val;
    }
    
    public String getString(final String node, final String def) {
        final String val = this.parentConfig.getString(node, def);
        if (this.config.getProperty(node) != null) {
            return this.config.getString(node, def);
        }
        return val;
    }
    
    public int getInt(final String node, final int def) {
        final int val = this.parentConfig.getInt(node, def);
        if (this.config.getProperty(node) != null) {
            return this.config.getInt(node, def);
        }
        return val;
    }
    
    private double getDouble(final String node, final double def) {
        final double val = this.parentConfig.getDouble(node, def);
        if (this.config.getProperty(node) != null) {
            return this.config.getDouble(node, def);
        }
        return val;
    }
    
    public List<Integer> getIntList(final String node, final List<Integer> def) {
        List<Integer> res = this.parentConfig.getIntList(node, (List)def);
        if (res == null || res.size() == 0) {
            this.parentConfig.setProperty(node, (Object)new ArrayList());
        }
        if (this.config.getProperty(node) != null) {
            res = this.config.getIntList(node, (List)def);
        }
        return res;
    }
    
    public List<String> getStringList(final String node, final List<String> def) {
        List<String> res = this.parentConfig.getStringList(node, (List)def);
        if (res == null || res.size() == 0) {
            this.parentConfig.setProperty(node, (Object)new ArrayList());
        }
        if (this.config.getProperty(node) != null) {
            res = this.config.getStringList(node, (List)def);
        }
        return res;
    }
    
    public List<String> getKeys(final String node) {
        List<String> res = this.parentConfig.getKeys(node);
        if (res == null || res.size() == 0) {
            res = this.config.getKeys(node);
        }
        if (res == null) {
            res = new ArrayList<String>();
        }
        return res;
    }
    
    public Object getProperty(final String node) {
        Object res = this.parentConfig.getProperty(node);
        if (this.config.getProperty(node) != null) {
            res = this.config.getProperty(node);
        }
        return res;
    }
}
