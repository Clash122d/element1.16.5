// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave.GetPagesType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave.responses.GetPagesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveGetPagesQuery extends AbstractQueryBuilder<FaveGetPagesQuery, GetPagesResponse>
{
    public FaveGetPagesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.getPages", GetPagesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public FaveGetPagesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<FaveGetPagesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public FaveGetPagesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<FaveGetPagesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("type")
    public FaveGetPagesQuery type(final GetPagesType value) {
        return ((AbstractQueryBuilder<FaveGetPagesQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("tag_id")
    public FaveGetPagesQuery tagId(final Integer value) {
        return ((AbstractQueryBuilder<FaveGetPagesQuery, R>)this).unsafeParam("tag_id", (int)value);
    }
    
    @ApiParam("fields")
    public FaveGetPagesQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<FaveGetPagesQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public FaveGetPagesQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<FaveGetPagesQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected FaveGetPagesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
