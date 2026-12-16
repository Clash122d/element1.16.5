// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.yaml;

import be.dieterblancke.configuration.api.ConfigurationOptions;

public class YamlConfigurationOptions implements ConfigurationOptions
{
    private boolean useComments;
    
    public boolean isUseComments() {
        return this.useComments;
    }
    
    public void setUseComments(final boolean useComments) {
        this.useComments = useComments;
    }
    
    YamlConfigurationOptions(final boolean useComments) {
        this.useComments = useComments;
    }
    
    public static YamlConfigurationOptionsBuilder builder() {
        return new YamlConfigurationOptionsBuilder();
    }
    
    public static class YamlConfigurationOptionsBuilder
    {
        private boolean useComments;
        
        YamlConfigurationOptionsBuilder() {
        }
        
        public YamlConfigurationOptionsBuilder useComments(final boolean useComments) {
            this.useComments = useComments;
            return this;
        }
        
        public YamlConfigurationOptions build() {
            return new YamlConfigurationOptions(this.useComments);
        }
        
        @Override
        public String toString() {
            return "YamlConfigurationOptions.YamlConfigurationOptionsBuilder(useComments=" + this.useComments + ")";
        }
    }
}
