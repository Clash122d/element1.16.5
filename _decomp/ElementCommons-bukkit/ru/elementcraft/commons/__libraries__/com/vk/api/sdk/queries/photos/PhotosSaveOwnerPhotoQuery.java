// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.SaveOwnerPhotoResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosSaveOwnerPhotoQuery extends AbstractQueryBuilder<PhotosSaveOwnerPhotoQuery, SaveOwnerPhotoResponse>
{
    public PhotosSaveOwnerPhotoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.saveOwnerPhoto", SaveOwnerPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("server")
    public PhotosSaveOwnerPhotoQuery server(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerPhotoQuery, R>)this).unsafeParam("server", value);
    }
    
    @ApiParam("hash")
    public PhotosSaveOwnerPhotoQuery hash(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerPhotoQuery, R>)this).unsafeParam("hash", value);
    }
    
    @ApiParam("photo")
    public PhotosSaveOwnerPhotoQuery photo(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerPhotoQuery, R>)this).unsafeParam("photo", value);
    }
    
    @Override
    protected PhotosSaveOwnerPhotoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
