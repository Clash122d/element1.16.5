// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetFileResponse;

public class GetFile extends BaseRequest<GetFile, GetFileResponse>
{
    public GetFile(final String fileId) {
        super(GetFileResponse.class);
        this.add("file_id", fileId);
    }
}
