// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetMyDefaultAdministratorRightsResponse;

public class GetMyDefaultAdministratorRights extends BaseRequest<GetMyDefaultAdministratorRights, GetMyDefaultAdministratorRightsResponse>
{
    public GetMyDefaultAdministratorRights() {
        super(GetMyDefaultAdministratorRightsResponse.class);
    }
    
    public GetMyDefaultAdministratorRights forChannels(final boolean forChannels) {
        return ((BaseRequest<GetMyDefaultAdministratorRights, R>)this).add("for_channels", forChannels);
    }
}
