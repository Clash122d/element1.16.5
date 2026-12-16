// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.UserProfilePhotos;

public class GetUserProfilePhotosResponse extends BaseResponse
{
    private UserProfilePhotos result;
    
    GetUserProfilePhotosResponse() {
    }
    
    public UserProfilePhotos photos() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetUserProfilePhotosResponse{result=" + this.result + '}';
    }
}
