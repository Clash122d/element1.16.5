// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.config;

import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class Messages extends ReloadableYmlConfig
{
    public Message deathMessage;
    public Message interactCooldown;
    public Message totemCooldown;
    public Message consumeCooldown;
    public Message noTempEffect;
    
    public Messages() {
        this.deathMessage = new Message("\u0412\u044b \u0443\u043c\u0435\u0440\u043b\u0438 \u043d\u0430 <x> <y> <z>");
        this.interactCooldown = new Message("\u0412\u0437\u0430\u0438\u043c\u043e\u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0435 \u0441 <item> \u043d\u0435\u0432\u043e\u0437\u043c\u043e\u0436\u043d\u043e \u0435\u0449\u0451 <cooldown>");
        this.totemCooldown = new Message("<item> \u043d\u0435\u0432\u043e\u0437\u043c\u043e\u0436\u043d\u043e \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0435\u0449\u0451 <cooldown>");
        this.consumeCooldown = new Message("\u0423\u043f\u043e\u0442\u0440\u0435\u0431\u043b\u044f\u0442\u044c <item> \u043d\u0435\u0432\u043e\u0437\u043c\u043e\u0436\u043d\u043e \u0435\u0449\u0451 <cooldown>");
        this.noTempEffect = new Message("\u043d\u0435\u0442");
    }
}
