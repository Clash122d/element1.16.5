// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.config;

import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class Messages extends ReloadableYmlConfig
{
    public Message drillEnabled;
    public Message drillDisabled;
    public Message toolSaveNotify;
    public Message cashbackNotify;
    public Message filterEnchantmentNotPresent;
    
    public Messages() {
        this.drillEnabled = new Message("\u0411\u0443\u0440 \u0432\u043a\u043b\u044e\u0447\u0451\u043d");
        this.drillDisabled = new Message("\u0411\u0443\u0440 \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d");
        this.toolSaveNotify = new Message("\u041f\u0440\u043e\u0447\u043d\u043e\u0441\u0442\u044c \u0438\u043d\u0441\u0442\u0440\u0443\u043c\u0435\u043d\u0442\u0430 \u043f\u043e\u0447\u0442\u0438 \u043d\u0430 \u043d\u0443\u043b\u0435!");
        this.cashbackNotify = new Message("\u0411\u043b\u0430\u0433\u0440\u0434\u0430\u0440\u044f \u0447\u0430\u0440\u0443 \u041a\u0435\u0448\u0431\u0435\u043a, <item> \u0431\u0443\u0434\u0435\u0442 \u0432\u043e\u0441\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d \u043f\u043e\u0441\u043b\u0435 \u0441\u043c\u0435\u0440\u0442\u0438");
        this.filterEnchantmentNotPresent = new Message("\u041d\u0430 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0435 \u043d\u0435\u0442 \u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u044f \u0444\u0438\u043b\u044c\u0442\u0440\u0430");
    }
}
