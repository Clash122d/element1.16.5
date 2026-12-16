// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetUserProfilePhotosResponse;

public class GetUserProfilePhotos extends BaseRequest<GetUserProfilePhotos, GetUserProfilePhotosResponse>
{
    public GetUserProfilePhotos(final long userId) {
        super(GetUserProfilePhotosResponse.class);
        this.add("user_id", userId);
    }
    
    public GetUserProfilePhotos offset(final int offset) {
        return ((BaseRequest<GetUserProfilePhotos, R>)this).add("offset", offset);
    }
    
    public GetUserProfilePhotos limit(final int limit) {
        return ((BaseRequest<GetUserProfilePhotos, R>)this).add("limit", limit);
    }
}
