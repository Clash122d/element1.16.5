// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.common.cwcode.config;

import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class ReloadableYmlConfig extends YmlConfig implements Reloadable
{
    transient DiApplication diApplication;
    
    public boolean reload() {
        try {
            final ReloadableYmlConfig config = this.diApplication.getContainer().create(this.getClass());
            this.diApplication.getContainer().recreate(this.getClass(), config);
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
