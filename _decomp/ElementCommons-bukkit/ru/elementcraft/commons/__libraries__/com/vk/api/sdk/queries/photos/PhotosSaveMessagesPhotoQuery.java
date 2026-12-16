// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.SaveMessagesPhotoResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosSaveMessagesPhotoQuery extends AbstractQueryBuilder<PhotosSaveMessagesPhotoQuery, List<SaveMessagesPhotoResponse>>
{
    public PhotosSaveMessagesPhotoQuery(final VkApiClient client, final GroupActor actor, final String photo) {
        super(client, "photos.saveMessagesPhoto", Utils.buildParametrizedType(List.class, SaveMessagesPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
        this.photo(photo);
    }
    
    public PhotosSaveMessagesPhotoQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "photos.saveMessagesPhoto", Utils.buildParametrizedType(List.class, SaveMessagesPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    public PhotosSaveMessagesPhotoQuery(final VkApiClient client, final UserActor actor, final String photo) {
        super(client, "photos.saveMessagesPhoto", Utils.buildParametrizedType(List.class, SaveMessagesPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
        this.photo(photo);
    }
    
    public PhotosSaveMessagesPhotoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.saveMessagesPhoto", Utils.buildParametrizedType(List.class, SaveMessagesPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("photo")
    public PhotosSaveMessagesPhotoQuery photo(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveMessagesPhotoQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("server")
    public PhotosSaveMessagesPhotoQuery server(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveMessagesPhotoQuery, R>)this).unsafeParam("server", (int)value);
    }
    
    @ApiParam("hash")
    public PhotosSaveMessagesPhotoQuery hash(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveMessagesPhotoQuery, R>)this).unsafeParam("hash", value);
    }
    
    @Override
    protected PhotosSaveMessagesPhotoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo", "access_token");
    }
}
