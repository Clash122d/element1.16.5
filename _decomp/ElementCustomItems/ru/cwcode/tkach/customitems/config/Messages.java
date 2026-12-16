// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.config;

import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class Messages extends ReloadableYmlConfig
{
    public Message antimageEffectMessage;
    public Message chronosEffectMessage;
    public Message cannotUseItemHere;
    
    public Messages() {
        this.antimageEffectMessage = new Message("\u0412\u044b \u043f\u043e\u0434 \u044d\u0444\u0444\u0435\u043a\u0442\u043e\u043c \u0430\u043d\u0442\u0438\u043c\u0430\u0433\u0430 <cooldown>");
        this.chronosEffectMessage = new Message("\u0412\u044b \u043f\u043e\u0434 \u044d\u0444\u0444\u0435\u043a\u0442\u043e\u043c \u0445\u0440\u043e\u043d\u043e\u0441\u0430 <cooldown>");
        this.cannotUseItemHere = new Message("<item> \u043d\u0435\u043b\u044c\u0437\u044f \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0437\u0434\u0435\u0441\u044c");
    }
}
