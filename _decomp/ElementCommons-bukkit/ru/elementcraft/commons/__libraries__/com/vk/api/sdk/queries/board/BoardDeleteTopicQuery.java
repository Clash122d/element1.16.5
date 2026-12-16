// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class BoardDeleteTopicQuery extends AbstractQueryBuilder<BoardDeleteTopicQuery, OkResponse>
{
    public BoardDeleteTopicQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer topicId) {
        super(client, "board.deleteTopic", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.topicId(topicId);
    }
    
    public BoardDeleteTopicQuery(final VkApiClient client, final UserActor actor) {
        super(client, "board.deleteTopic", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public BoardDeleteTopicQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardDeleteTopicQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("topic_id")
    public BoardDeleteTopicQuery topicId(final Integer value) {
        return ((AbstractQueryBuilder<BoardDeleteTopicQuery, R>)this).unsafeParam("topic_id", (int)value);
    }
    
    @Override
    protected BoardDeleteTopicQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "topic_id", "access_token");
    }
}
