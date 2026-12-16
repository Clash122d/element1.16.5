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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetAlbumsCountQuery extends AbstractQueryBuilder<PhotosGetAlbumsCountQuery, Integer>
{
    public PhotosGetAlbumsCountQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getAlbumsCount", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public PhotosGetAlbumsCountQuery userId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsCountQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("group_id")
    public PhotosGetAlbumsCountQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsCountQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("need_system")
    public PhotosGetAlbumsCountQuery needSystem(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsCountQuery, R>)this).unsafeParam("need_system", (boolean)value);
    }
    
    @Override
    protected PhotosGetAlbumsCountQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
