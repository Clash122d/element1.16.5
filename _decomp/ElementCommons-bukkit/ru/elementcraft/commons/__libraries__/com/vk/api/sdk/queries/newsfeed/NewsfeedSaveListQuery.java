// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedSaveListQuery extends AbstractQueryBuilder<NewsfeedSaveListQuery, Integer>
{
    public NewsfeedSaveListQuery(final VkApiClient client, final UserActor actor, final String title, final Long... sourceIds) {
        super(client, "newsfeed.saveList", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.title(title);
        this.sourceIds(sourceIds);
    }
    
    public NewsfeedSaveListQuery(final VkApiClient client, final UserActor actor, final String title, final List<Long> sourceIds) {
        super(client, "newsfeed.saveList", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.title(title);
        this.sourceIds(sourceIds);
    }
    
    public NewsfeedSaveListQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.saveList", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("list_id")
    public NewsfeedSaveListQuery listId(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSaveListQuery, R>)this).unsafeParam("list_id", (int)value);
    }
    
    @ApiParam("title")
    public NewsfeedSaveListQuery title(final String value) {
        return ((AbstractQueryBuilder<NewsfeedSaveListQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("no_reposts")
    public NewsfeedSaveListQuery noReposts(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedSaveListQuery, R>)this).unsafeParam("no_reposts", (boolean)value);
    }
    
    @ApiParam("source_ids")
    public NewsfeedSaveListQuery sourceIds(final Long... value) {
        return ((AbstractQueryBuilder<NewsfeedSaveListQuery, R>)this).unsafeParam("source_ids", value);
    }
    
    @ApiParam("source_ids")
    public NewsfeedSaveListQuery sourceIds(final List<Long> value) {
        return ((AbstractQueryBuilder<NewsfeedSaveListQuery, R>)this).unsafeParam("source_ids", value);
    }
    
    @Override
    protected NewsfeedSaveListQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("title", "source_ids", "access_token");
    }
}
