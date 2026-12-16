// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetByIdResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetByIdQuery extends AbstractQueryBuilder<PhotosGetByIdQuery, List<GetByIdResponse>>
{
    public PhotosGetByIdQuery(final VkApiClient client, final ServiceActor actor, final String... photos) {
        super(client, "photos.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.photos(photos);
    }
    
    public PhotosGetByIdQuery(final VkApiClient client, final ServiceActor actor, final List<String> photos) {
        super(client, "photos.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.photos(photos);
    }
    
    public PhotosGetByIdQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "photos.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public PhotosGetByIdQuery(final VkApiClient client, final UserActor actor, final String... photos) {
        super(client, "photos.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.photos(photos);
    }
    
    public PhotosGetByIdQuery(final VkApiClient client, final UserActor actor, final List<String> photos) {
        super(client, "photos.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.photos(photos);
    }
    
    public PhotosGetByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("extended")
    public PhotosGetByIdQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetByIdQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("photo_sizes")
    public PhotosGetByIdQuery photoSizes(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetByIdQuery, R>)this).unsafeParam("photo_sizes", (boolean)value);
    }
    
    @ApiParam("photos")
    public PhotosGetByIdQuery photos(final String... value) {
        return ((AbstractQueryBuilder<PhotosGetByIdQuery, R>)this).unsafeParam("photos", value);
    }
    
    @ApiParam("photos")
    public PhotosGetByIdQuery photos(final List<String> value) {
        return ((AbstractQueryBuilder<PhotosGetByIdQuery, R>)this).unsafeParam("photos", value);
    }
    
    @Override
    protected PhotosGetByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photos", "access_token");
    }
}
