// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ChatAdministratorRights;

public class GetMyDefaultAdministratorRightsResponse extends BaseResponse
{
    private ChatAdministratorRights result;
    
    public ChatAdministratorRights result() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetMyDefaultAdministratorRightsResponse{result=" + this.result + '}';
    }
}
