// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.config;

import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class Messages extends ReloadableYmlConfig
{
    public Message noBooster;
    
    public Messages() {
        this.noBooster = new Message("\u041d\u0435\u0442 \u0431\u0443\u0441\u0442\u0435\u0440\u0430");
    }
}
