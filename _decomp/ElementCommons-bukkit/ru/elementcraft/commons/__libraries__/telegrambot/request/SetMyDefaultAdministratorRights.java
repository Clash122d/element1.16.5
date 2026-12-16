// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ChatAdministratorRights;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetMyDefaultAdministratorRights extends BaseRequest<SetMyDefaultAdministratorRights, BaseResponse>
{
    public SetMyDefaultAdministratorRights() {
        super(BaseResponse.class);
    }
    
    public SetMyDefaultAdministratorRights rights(final ChatAdministratorRights chatAdministratorRights) {
        return ((BaseRequest<SetMyDefaultAdministratorRights, R>)this).add("rights", chatAdministratorRights);
    }
    
    public SetMyDefaultAdministratorRights forChannels(final boolean forChannels) {
        return ((BaseRequest<SetMyDefaultAdministratorRights, R>)this).add("for_channels", forChannels);
    }
}
