// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.JacksonFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.VersionUtil;
import java.io.Serializable;

public class DatatypeFeatures implements Serializable
{
    private static final long serialVersionUID = 1L;
    protected static final int FEATURE_INDEX_ENUM = 0;
    protected static final int FEATURE_INDEX_JSON_NODE = 1;
    private final int _enabledFor1;
    private final int _enabledFor2;
    private final int _explicitFor1;
    private final int _explicitFor2;
    
    protected DatatypeFeatures(final int enabledFor1, final int explicitFor1, final int enabledFor2, final int explicitFor2) {
        this._enabledFor1 = enabledFor1;
        this._explicitFor1 = explicitFor1;
        this._enabledFor2 = enabledFor2;
        this._explicitFor2 = explicitFor2;
    }
    
    public static DatatypeFeatures defaultFeatures() {
        return DefaultHolder.getDefault();
    }
    
    private DatatypeFeatures _with(final int enabledFor1, final int explicitFor1, final int enabledFor2, final int explicitFor2) {
        if (this._enabledFor1 == enabledFor1 && this._explicitFor1 == explicitFor1 && this._enabledFor2 == enabledFor2 && this._explicitFor2 == explicitFor2) {
            return this;
        }
        return new DatatypeFeatures(enabledFor1, explicitFor1, enabledFor2, explicitFor2);
    }
    
    public DatatypeFeatures with(final DatatypeFeature f) {
        final int mask = f.getMask();
        switch (f.featureIndex()) {
            case 0: {
                return this._with(this._enabledFor1 | mask, this._explicitFor1 | mask, this._enabledFor2, this._explicitFor2);
            }
            case 1: {
                return this._with(this._enabledFor1, this._explicitFor1, this._enabledFor2 | mask, this._explicitFor2 | mask);
            }
            default: {
                VersionUtil.throwInternal();
                return this;
            }
        }
    }
    
    public DatatypeFeatures withFeatures(final DatatypeFeature... features) {
        final int mask = _calcMask(features);
        if (mask == 0) {
            return this;
        }
        switch (features[0].featureIndex()) {
            case 0: {
                return this._with(this._enabledFor1 | mask, this._explicitFor1 | mask, this._enabledFor2, this._explicitFor2);
            }
            case 1: {
                return this._with(this._enabledFor1, this._explicitFor1, this._enabledFor2 | mask, this._explicitFor2 | mask);
            }
            default: {
                VersionUtil.throwInternal();
                return this;
            }
        }
    }
    
    public DatatypeFeatures without(final DatatypeFeature f) {
        final int mask = f.getMask();
        switch (f.featureIndex()) {
            case 0: {
                return this._with(this._enabledFor1 & ~mask, this._explicitFor1 | mask, this._enabledFor2, this._explicitFor2);
            }
            case 1: {
                return this._with(this._enabledFor1, this._explicitFor1, this._enabledFor2 & ~mask, this._explicitFor2 | mask);
            }
            default: {
                VersionUtil.throwInternal();
                return this;
            }
        }
    }
    
    public DatatypeFeatures withoutFeatures(final DatatypeFeature... features) {
        final int mask = _calcMask(features);
        if (mask == 0) {
            return this;
        }
        switch (features[0].featureIndex()) {
            case 0: {
                return this._with(this._enabledFor1 & ~mask, this._explicitFor1 | mask, this._enabledFor2, this._explicitFor2);
            }
            case 1: {
                return this._with(this._enabledFor1, this._explicitFor1, this._enabledFor2 & ~mask, this._explicitFor2 | mask);
            }
            default: {
                VersionUtil.throwInternal();
                return this;
            }
        }
    }
    
    private static final int _calcMask(final DatatypeFeature... features) {
        int mask = 0;
        for (final DatatypeFeature f : features) {
            mask |= f.getMask();
        }
        return mask;
    }
    
    public boolean isEnabled(final DatatypeFeature f) {
        switch (f.featureIndex()) {
            case 0: {
                return f.enabledIn(this._enabledFor1);
            }
            case 1: {
                return f.enabledIn(this._enabledFor2);
            }
            default: {
                VersionUtil.throwInternal();
                return false;
            }
        }
    }
    
    public boolean isExplicitlySet(final DatatypeFeature f) {
        switch (f.featureIndex()) {
            case 0: {
                return f.enabledIn(this._explicitFor1);
            }
            case 1: {
                return f.enabledIn(this._explicitFor2);
            }
            default: {
                VersionUtil.throwInternal();
                return false;
            }
        }
    }
    
    public boolean isExplicitlyEnabled(final DatatypeFeature f) {
        switch (f.featureIndex()) {
            case 0: {
                return f.enabledIn(this._explicitFor1 & this._enabledFor1);
            }
            case 1: {
                return f.enabledIn(this._explicitFor2 & this._enabledFor2);
            }
            default: {
                VersionUtil.throwInternal();
                return false;
            }
        }
    }
    
    public boolean isExplicitlyDisabled(final DatatypeFeature f) {
        switch (f.featureIndex()) {
            case 0: {
                return f.enabledIn(this._explicitFor1 & ~this._enabledFor1);
            }
            case 1: {
                return f.enabledIn(this._explicitFor2 & ~this._enabledFor2);
            }
            default: {
                VersionUtil.throwInternal();
                return false;
            }
        }
    }
    
    public Boolean getExplicitState(final DatatypeFeature f) {
        switch (f.featureIndex()) {
            case 0: {
                if (f.enabledIn(this._explicitFor1)) {
                    return f.enabledIn(this._enabledFor1);
                }
                return null;
            }
            case 1: {
                if (f.enabledIn(this._explicitFor2)) {
                    return f.enabledIn(this._enabledFor2);
                }
                return null;
            }
            default: {
                VersionUtil.throwInternal();
                return null;
            }
        }
    }
    
    private static class DefaultHolder
    {
        private static final DatatypeFeatures DEFAULT_FEATURES;
        
        private static <F extends Enum<F> & JacksonFeature> int collectDefaults(final F[] features) {
            int flags = 0;
            for (final JacksonFeature f : features) {
                if (f.enabledByDefault()) {
                    flags |= f.getMask();
                }
            }
            return flags;
        }
        
        public static DatatypeFeatures getDefault() {
            return DefaultHolder.DEFAULT_FEATURES;
        }
        
        static {
            DEFAULT_FEATURES = new DatatypeFeatures(collectDefaults(EnumFeature.values()), 0, collectDefaults(JsonNodeFeature.values()), 0);
        }
    }
}
