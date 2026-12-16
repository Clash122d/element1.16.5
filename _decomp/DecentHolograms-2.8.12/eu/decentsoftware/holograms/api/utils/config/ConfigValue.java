// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.config;

public class ConfigValue<T>
{
    protected final FileConfig config;
    protected final boolean setDefault;
    protected final String path;
    protected final T defaultValue;
    protected T value;
    
    public ConfigValue(final FileConfig config, final boolean setDefault, final String path, final T defaultValue) {
        this.config = config;
        this.setDefault = setDefault;
        this.path = path;
        this.defaultValue = defaultValue;
        this.updateValue();
    }
    
    public ConfigValue(final FileConfig config, final String path, final T defaultValue) {
        this(config, true, path, defaultValue);
    }
    
    public void updateValue() {
        if (!this.config.contains(this.path)) {
            this.value = this.defaultValue;
            if (this.setDefault) {
                this.config.set(this.path, (Object)this.defaultValue);
                this.config.saveData();
                this.config.reload();
            }
        }
        else {
            final Object o = this.config.get(this.path);
            try {
                this.value = (T)o;
            }
            catch (final Exception e) {
                e.printStackTrace();
                this.value = this.defaultValue;
            }
        }
    }
    
    public FileConfig getConfig() {
        return this.config;
    }
    
    public String getPath() {
        return this.path;
    }
    
    public T getDefaultValue() {
        return this.defaultValue;
    }
    
    public T getValue() {
        return (this.value == null) ? this.defaultValue : this.value;
    }
    
    public void setValue(final T value) {
        this.value = value;
    }
}
