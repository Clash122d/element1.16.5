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

public class BoardFixTopicQuery extends AbstractQueryBuilder<BoardFixTopicQuery, OkResponse>
{
    public BoardFixTopicQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer topicId) {
        super(client, "board.fixTopic", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.topicId(topicId);
    }
    
    public BoardFixTopicQuery(final VkApiClient client, final UserActor actor) {
        super(client, "board.fixTopic", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public BoardFixTopicQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardFixTopicQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("topic_id")
    public BoardFixTopicQuery topicId(final Integer value) {
        return ((AbstractQueryBuilder<BoardFixTopicQuery, R>)this).unsafeParam("topic_id", (int)value);
    }
    
    @Override
    protected BoardFixTopicQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "topic_id", "access_token");
    }
}
