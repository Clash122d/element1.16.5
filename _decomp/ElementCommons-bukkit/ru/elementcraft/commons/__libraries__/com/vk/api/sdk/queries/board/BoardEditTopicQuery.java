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

public class BoardEditTopicQuery extends AbstractQueryBuilder<BoardEditTopicQuery, OkResponse>
{
    public BoardEditTopicQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer topicId, final String title) {
        super(client, "board.editTopic", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.topicId(topicId);
        this.title(title);
    }
    
    public BoardEditTopicQuery(final VkApiClient client, final UserActor actor) {
        super(client, "board.editTopic", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public BoardEditTopicQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardEditTopicQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("topic_id")
    public BoardEditTopicQuery topicId(final Integer value) {
        return ((AbstractQueryBuilder<BoardEditTopicQuery, R>)this).unsafeParam("topic_id", (int)value);
    }
    
    @ApiParam("title")
    public BoardEditTopicQuery title(final String value) {
        return ((AbstractQueryBuilder<BoardEditTopicQuery, R>)this).unsafeParam("title", value);
    }
    
    @Override
    protected BoardEditTopicQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "title", "topic_id", "access_token");
    }
}
