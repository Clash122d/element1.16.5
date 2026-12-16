// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.GetTopicsPreview;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.GetTopicsOrder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.responses.GetTopicsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class BoardGetTopicsQuery extends AbstractQueryBuilder<BoardGetTopicsQuery, GetTopicsResponse>
{
    public BoardGetTopicsQuery(final VkApiClient client, final ServiceActor actor, final Long groupId) {
        super(client, "board.getTopics", GetTopicsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
    }
    
    public BoardGetTopicsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "board.getTopics", GetTopicsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public BoardGetTopicsQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "board.getTopics", GetTopicsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public BoardGetTopicsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "board.getTopics", GetTopicsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public BoardGetTopicsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("order")
    public BoardGetTopicsQuery order(final GetTopicsOrder value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQuery, R>)this).unsafeParam("order", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public BoardGetTopicsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public BoardGetTopicsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public BoardGetTopicsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("preview")
    public BoardGetTopicsQuery preview(final GetTopicsPreview value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQuery, R>)this).unsafeParam("preview", (EnumParam)value);
    }
    
    @ApiParam("preview_length")
    public BoardGetTopicsQuery previewLength(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQuery, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("topic_ids")
    public BoardGetTopicsQuery topicIds(final Integer... value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQuery, R>)this).unsafeParam("topic_ids", value);
    }
    
    @ApiParam("topic_ids")
    public BoardGetTopicsQuery topicIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<BoardGetTopicsQuery, R>)this).unsafeParam("topic_ids", value);
    }
    
    @Override
    protected BoardGetTopicsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
