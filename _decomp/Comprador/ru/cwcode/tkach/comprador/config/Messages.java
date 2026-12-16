// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.config;

import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class Messages extends ReloadableYmlConfig
{
    public Message sellMessage;
    public Message autoSellMessage;
    public Message hotSellMessage;
    public Message categoryLevelUpgraded;
    public MessageArr hotSellUpdateBroadcast;
    
    public Messages() {
        this.sellMessage = new Message("\u041f\u0440\u043e\u0434\u0430\u043d\u043e <item> x<amount> \u0437\u0430 <price>");
        this.autoSellMessage = new Message("[\u0410\u0432\u0442\u043e \u043f\u0440\u043e\u0434\u0430\u0436\u0430] \u041f\u0440\u043e\u0434\u0430\u043d\u043e <item> x<amount> \u0437\u0430 <price>");
        this.hotSellMessage = new Message("\u041f\u0440\u043e\u0434\u0430\u043d\u043e <item> x<amount> \u0437\u0430 <price>");
        this.categoryLevelUpgraded = new Message("\u0423\u0440\u043e\u0432\u0435\u043d\u044c \u043a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u0438 <category> \u0442\u0435\u043f\u0435\u0440\u044c <level>");
        this.hotSellUpdateBroadcast = new MessageArr(new String[] { "\u0413\u043e\u0440\u044f\u0447\u0438\u0435 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d\u044b", "<click:run_command:/buyer>\u041e\u0422\u041a\u0420\u042b\u0422\u042c</click>" });
    }
}
