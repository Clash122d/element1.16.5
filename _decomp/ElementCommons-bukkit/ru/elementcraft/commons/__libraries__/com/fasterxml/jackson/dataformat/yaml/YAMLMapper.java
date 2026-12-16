// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperBuilder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;

public class YAMLMapper extends ObjectMapper
{
    private static final long serialVersionUID = 1L;
    
    public YAMLMapper() {
        this(new YAMLFactory());
    }
    
    public YAMLMapper(final YAMLFactory f) {
        super(f);
    }
    
    public YAMLMapper(final YAMLMapper base) {
        super(base);
    }
    
    public static Builder builder() {
        return new Builder(new YAMLMapper());
    }
    
    public static Builder builder(final YAMLFactory streamFactory) {
        return new Builder(new YAMLMapper(streamFactory));
    }
    
    @Override
    public YAMLMapper copy() {
        this._checkInvalidCopy(YAMLMapper.class);
        return new YAMLMapper(this);
    }
    
    public YAMLMapper configure(final YAMLGenerator.Feature f, final boolean state) {
        return state ? this.enable(f) : this.disable(f);
    }
    
    public YAMLMapper configure(final YAMLParser.Feature f, final boolean state) {
        return state ? this.enable(f) : this.disable(f);
    }
    
    public YAMLMapper enable(final YAMLGenerator.Feature f) {
        ((YAMLFactory)this._jsonFactory).enable(f);
        return this;
    }
    
    public YAMLMapper enable(final YAMLParser.Feature f) {
        ((YAMLFactory)this._jsonFactory).enable(f);
        return this;
    }
    
    public YAMLMapper disable(final YAMLGenerator.Feature f) {
        ((YAMLFactory)this._jsonFactory).disable(f);
        return this;
    }
    
    public YAMLMapper disable(final YAMLParser.Feature f) {
        ((YAMLFactory)this._jsonFactory).disable(f);
        return this;
    }
    
    @Override
    public final YAMLFactory getFactory() {
        return (YAMLFactory)this._jsonFactory;
    }
    
    public static class Builder extends MapperBuilder<YAMLMapper, Builder>
    {
        public Builder(final YAMLMapper m) {
            super(m);
        }
        
        public Builder enable(final YAMLParser.Feature... features) {
            for (final YAMLParser.Feature f : features) {
                ((YAMLMapper)this._mapper).enable(f);
            }
            return this;
        }
        
        public Builder disable(final YAMLParser.Feature... features) {
            for (final YAMLParser.Feature f : features) {
                ((YAMLMapper)this._mapper).disable(f);
            }
            return this;
        }
        
        public Builder configure(final YAMLParser.Feature f, final boolean state) {
            if (state) {
                ((YAMLMapper)this._mapper).enable(f);
            }
            else {
                ((YAMLMapper)this._mapper).disable(f);
            }
            return this;
        }
        
        public Builder enable(final YAMLGenerator.Feature... features) {
            for (final YAMLGenerator.Feature f : features) {
                ((YAMLMapper)this._mapper).enable(f);
            }
            return this;
        }
        
        public Builder disable(final YAMLGenerator.Feature... features) {
            for (final YAMLGenerator.Feature f : features) {
                ((YAMLMapper)this._mapper).disable(f);
            }
            return this;
        }
        
        public Builder configure(final YAMLGenerator.Feature f, final boolean state) {
            if (state) {
                ((YAMLMapper)this._mapper).enable(f);
            }
            else {
                ((YAMLMapper)this._mapper).disable(f);
            }
            return this;
        }
    }
}
