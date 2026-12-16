// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.configuration.objects;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.Setting;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class InfoItem
{
    @Setting("name")
    private String name;
    @Setting("lore")
    private String lore;
    
    public InfoItem() {
        this.name = "\u0412\u042b\u041b\u0415\u0417\u0410\u0415\u0422 \u0422\u0415\u041a\u0421\u0422 \u0417\u0410 \u042d\u041a\u0420\u0410\u041d";
        this.lore = """
                    \u0415\u0441\u043b\u0438 \u0443 \u0412\u0430\u0441 \u0432\u044b\u043b\u0435\u0437\u0430\u0435\u0442 \u0442\u0435\u043a\u0441\u0442 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0435\u0439
                        \u0437\u0430 \u044d\u043a\u0440\u0430\u043d, \u0412\u0430\u043c \u043d\u0443\u0436\u043d\u043e \u0437\u0430\u0439\u0442\u0438 \u0432 \u043d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438
                        \u043c\u0430\u0439\u043d\u043a\u0440\u0430\u0444\u0442\u0430, \u0438 \u0434\u0430\u043b\u0435\u0435 \u043d\u0430\u0436\u0430\u0442\u044c \u043d\u0430 \u043f\u0443\u043d\u043a\u0442:
                        &l\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u0433\u0440\u0430\u0444\u0438\u043a\u0438...
                        \u041f\u043e\u0441\u043b\u0435 \u0447\u0435\u0433\u043e, \u043d\u0430\u0436\u0430\u0442\u044c \u043d\u0430 \u043f\u0443\u043d\u043a\u0442:
                        &l\u0418\u043d\u0442\u0435\u0440\u0444\u0435\u0439\u0441
                        \u0418 \u0441\u0434\u0435\u043b\u0430\u0442\u044c \u0435\u0433\u043e \u043c\u0430\u043b\u0435\u043d\u044c\u043a\u0438\u043c.
                    
                        &a\u0413\u043e\u0442\u043e\u0432\u043e, \u0442\u0435\u043f\u0435\u0440\u044c \u0432\u0441\u0451 \u0431\u0443\u0434\u0435\u0442 \u043f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c\u0441\u044f.""";
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public String getLore() {
        return this.lore;
    }
}
