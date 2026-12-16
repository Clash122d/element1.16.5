// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.json;

import be.dieterblancke.configuration.api.ConfigurationOptions;

public class JsonConfigurationOptions implements ConfigurationOptions
{
    JsonConfigurationOptions() {
    }
    
    public static JsonConfigurationOptionsBuilder builder() {
        return new JsonConfigurationOptionsBuilder();
    }
    
    public static class JsonConfigurationOptionsBuilder
    {
        JsonConfigurationOptionsBuilder() {
        }
        
        public JsonConfigurationOptions build() {
            return new JsonConfigurationOptions();
        }
        
        @Override
        public String toString() {
            return "JsonConfigurationOptions.JsonConfigurationOptionsBuilder()";
        }
    }
}
