// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.GetUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetChatUploadServerQuery extends AbstractQueryBuilder<PhotosGetChatUploadServerQuery, GetUploadServerResponse>
{
    public PhotosGetChatUploadServerQuery(final VkApiClient client, final GroupActor actor, final Integer chatId) {
        super(client, "photos.getChatUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.chatId(chatId);
    }
    
    public PhotosGetChatUploadServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "photos.getChatUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public PhotosGetChatUploadServerQuery(final VkApiClient client, final UserActor actor, final Integer chatId) {
        super(client, "photos.getChatUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.chatId(chatId);
    }
    
    public PhotosGetChatUploadServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getChatUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("chat_id")
    public PhotosGetChatUploadServerQuery chatId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetChatUploadServerQuery, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("crop_x")
    public PhotosGetChatUploadServerQuery cropX(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetChatUploadServerQuery, R>)this).unsafeParam("crop_x", (int)value);
    }
    
    @ApiParam("crop_y")
    public PhotosGetChatUploadServerQuery cropY(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetChatUploadServerQuery, R>)this).unsafeParam("crop_y", (int)value);
    }
    
    @ApiParam("crop_width")
    public PhotosGetChatUploadServerQuery cropWidth(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetChatUploadServerQuery, R>)this).unsafeParam("crop_width", (int)value);
    }
    
    @Override
    protected PhotosGetChatUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("chat_id", "access_token");
    }
}
