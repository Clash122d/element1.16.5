// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsBanQuery extends AbstractQueryBuilder<GroupsBanQuery, OkResponse>
{
    public GroupsBanQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.ban", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsBanQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.ban", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsBanQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsBanQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("owner_id")
    public GroupsBanQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<GroupsBanQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("end_date")
    public GroupsBanQuery endDate(final Integer value) {
        return ((AbstractQueryBuilder<GroupsBanQuery, R>)this).unsafeParam("end_date", (int)value);
    }
    
    @ApiParam("reason")
    public GroupsBanQuery reason(final Integer value) {
        return ((AbstractQueryBuilder<GroupsBanQuery, R>)this).unsafeParam("reason", (int)value);
    }
    
    @ApiParam("comment")
    public GroupsBanQuery comment(final String value) {
        return ((AbstractQueryBuilder<GroupsBanQuery, R>)this).unsafeParam("comment", value);
    }
    
    @ApiParam("comment_visible")
    public GroupsBanQuery commentVisible(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsBanQuery, R>)this).unsafeParam("comment_visible", (boolean)value);
    }
    
    @Override
    protected GroupsBanQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
