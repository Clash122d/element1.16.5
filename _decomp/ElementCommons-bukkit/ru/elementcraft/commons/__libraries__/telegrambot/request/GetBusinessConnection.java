// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetBusinessConnectionResponse;

public class GetBusinessConnection extends BaseRequest<GetBusinessConnection, GetBusinessConnectionResponse>
{
    public GetBusinessConnection(final String businessConnectionId) {
        super(GetBusinessConnectionResponse.class);
        this.add("business_connection_id", businessConnectionId);
    }
}
