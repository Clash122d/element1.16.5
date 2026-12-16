// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class BoardAddTopicQuery extends AbstractQueryBuilder<BoardAddTopicQuery, Integer>
{
    public BoardAddTopicQuery(final VkApiClient client, final UserActor actor, final Long groupId, final String title) {
        super(client, "board.addTopic", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.title(title);
    }
    
    public BoardAddTopicQuery(final VkApiClient client, final UserActor actor) {
        super(client, "board.addTopic", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public BoardAddTopicQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardAddTopicQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("title")
    public BoardAddTopicQuery title(final String value) {
        return ((AbstractQueryBuilder<BoardAddTopicQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("text")
    public BoardAddTopicQuery text(final String value) {
        return ((AbstractQueryBuilder<BoardAddTopicQuery, R>)this).unsafeParam("text", value);
    }
    
    @ApiParam("from_group")
    public BoardAddTopicQuery fromGroup(final Boolean value) {
        return ((AbstractQueryBuilder<BoardAddTopicQuery, R>)this).unsafeParam("from_group", (boolean)value);
    }
    
    @ApiParam("attachments")
    public BoardAddTopicQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<BoardAddTopicQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public BoardAddTopicQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<BoardAddTopicQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected BoardAddTopicQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "title", "access_token");
    }
}
