// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.fave.SetTagsItemType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveSetTagsQuery extends AbstractQueryBuilder<FaveSetTagsQuery, OkResponse>
{
    public FaveSetTagsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.setTags", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("item_type")
    public FaveSetTagsQuery itemType(final SetTagsItemType value) {
        return ((AbstractQueryBuilder<FaveSetTagsQuery, R>)this).unsafeParam("item_type", (EnumParam)value);
    }
    
    @ApiParam("item_owner_id")
    public FaveSetTagsQuery itemOwnerId(final Long value) {
        return ((AbstractQueryBuilder<FaveSetTagsQuery, R>)this).unsafeParam("item_owner_id", value);
    }
    
    @ApiParam("item_id")
    public FaveSetTagsQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<FaveSetTagsQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("link_id")
    public FaveSetTagsQuery linkId(final String value) {
        return ((AbstractQueryBuilder<FaveSetTagsQuery, R>)this).unsafeParam("link_id", value);
    }
    
    @ApiParam("link_url")
    public FaveSetTagsQuery linkUrl(final String value) {
        return ((AbstractQueryBuilder<FaveSetTagsQuery, R>)this).unsafeParam("link_url", value);
    }
    
    @ApiParam("tag_ids")
    public FaveSetTagsQuery tagIds(final Integer... value) {
        return ((AbstractQueryBuilder<FaveSetTagsQuery, R>)this).unsafeParam("tag_ids", value);
    }
    
    @ApiParam("tag_ids")
    public FaveSetTagsQuery tagIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<FaveSetTagsQuery, R>)this).unsafeParam("tag_ids", value);
    }
    
    @Override
    protected FaveSetTagsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
