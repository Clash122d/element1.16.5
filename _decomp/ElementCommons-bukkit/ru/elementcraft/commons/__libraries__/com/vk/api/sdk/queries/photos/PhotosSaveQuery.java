// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.SaveResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosSaveQuery extends AbstractQueryBuilder<PhotosSaveQuery, List<SaveResponse>>
{
    public PhotosSaveQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.save", Utils.buildParametrizedType(List.class, SaveResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("album_id")
    public PhotosSaveQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("group_id")
    public PhotosSaveQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosSaveQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("server")
    public PhotosSaveQuery server(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveQuery, R>)this).unsafeParam("server", (int)value);
    }
    
    @ApiParam("photos_list")
    public PhotosSaveQuery photosList(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveQuery, R>)this).unsafeParam("photos_list", value);
    }
    
    @ApiParam("hash")
    public PhotosSaveQuery hash(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveQuery, R>)this).unsafeParam("hash", value);
    }
    
    @ApiParam("latitude")
    public PhotosSaveQuery latitude(final Number value) {
        return ((AbstractQueryBuilder<PhotosSaveQuery, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public PhotosSaveQuery longitude(final Number value) {
        return ((AbstractQueryBuilder<PhotosSaveQuery, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("caption")
    public PhotosSaveQuery caption(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveQuery, R>)this).unsafeParam("caption", value);
    }
    
    @Override
    protected PhotosSaveQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
