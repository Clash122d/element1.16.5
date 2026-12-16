// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardUnfixTopicQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardRestoreCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardOpenTopicQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardGetTopicsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardGetTopicsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardGetCommentsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardGetCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardFixTopicQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardEditTopicQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardEditCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardDeleteTopicQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardDeleteCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardCreateCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardCloseTopicQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board.BoardAddTopicQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Board extends AbstractAction
{
    public Board(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("board.addTopic")
    public BoardAddTopicQuery addTopic(final UserActor actor, final Long groupId, final String title) {
        return new BoardAddTopicQuery(this.getClient(), actor, groupId, title);
    }
    
    @ApiMethod("board.addTopic")
    public BoardAddTopicQuery addTopic(final UserActor actor) {
        return new BoardAddTopicQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.closeTopic")
    public BoardCloseTopicQuery closeTopic(final UserActor actor, final Long groupId, final Integer topicId) {
        return new BoardCloseTopicQuery(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.closeTopic")
    public BoardCloseTopicQuery closeTopic(final UserActor actor) {
        return new BoardCloseTopicQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.createComment")
    public BoardCreateCommentQuery createComment(final UserActor actor, final Long groupId, final Integer topicId) {
        return new BoardCreateCommentQuery(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.createComment")
    public BoardCreateCommentQuery createComment(final UserActor actor) {
        return new BoardCreateCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.deleteComment")
    public BoardDeleteCommentQuery deleteComment(final UserActor actor, final Long groupId, final Integer topicId, final Integer commentId) {
        return new BoardDeleteCommentQuery(this.getClient(), actor, groupId, topicId, commentId);
    }
    
    @ApiMethod("board.deleteComment")
    public BoardDeleteCommentQuery deleteComment(final UserActor actor) {
        return new BoardDeleteCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.deleteComment")
    public BoardDeleteCommentQuery deleteComment(final GroupActor actor, final Long groupId, final Integer topicId, final Integer commentId) {
        return new BoardDeleteCommentQuery(this.getClient(), actor, groupId, topicId, commentId);
    }
    
    @ApiMethod("board.deleteComment")
    public BoardDeleteCommentQuery deleteComment(final GroupActor actor) {
        return new BoardDeleteCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.deleteTopic")
    public BoardDeleteTopicQuery deleteTopic(final UserActor actor, final Long groupId, final Integer topicId) {
        return new BoardDeleteTopicQuery(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.deleteTopic")
    public BoardDeleteTopicQuery deleteTopic(final UserActor actor) {
        return new BoardDeleteTopicQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.editComment")
    public BoardEditCommentQuery editComment(final UserActor actor, final Long groupId, final Integer topicId, final Integer commentId) {
        return new BoardEditCommentQuery(this.getClient(), actor, groupId, topicId, commentId);
    }
    
    @ApiMethod("board.editComment")
    public BoardEditCommentQuery editComment(final UserActor actor) {
        return new BoardEditCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.editTopic")
    public BoardEditTopicQuery editTopic(final UserActor actor, final Long groupId, final Integer topicId, final String title) {
        return new BoardEditTopicQuery(this.getClient(), actor, groupId, topicId, title);
    }
    
    @ApiMethod("board.editTopic")
    public BoardEditTopicQuery editTopic(final UserActor actor) {
        return new BoardEditTopicQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.fixTopic")
    public BoardFixTopicQuery fixTopic(final UserActor actor, final Long groupId, final Integer topicId) {
        return new BoardFixTopicQuery(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.fixTopic")
    public BoardFixTopicQuery fixTopic(final UserActor actor) {
        return new BoardFixTopicQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.getComments")
    public BoardGetCommentsQuery getComments(final UserActor actor, final Long groupId, final Integer topicId) {
        return new BoardGetCommentsQuery(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.getComments")
    public BoardGetCommentsQuery getComments(final UserActor actor) {
        return new BoardGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.getComments")
    public BoardGetCommentsQuery getComments(final ServiceActor actor, final Long groupId, final Integer topicId) {
        return new BoardGetCommentsQuery(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.getComments")
    public BoardGetCommentsQuery getComments(final ServiceActor actor) {
        return new BoardGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.getComments")
    public BoardGetCommentsQueryWithExtended getCommentsExtended(final UserActor actor, final Long groupId, final Integer topicId) {
        return new BoardGetCommentsQueryWithExtended(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.getComments")
    public BoardGetCommentsQueryWithExtended getCommentsExtended(final ServiceActor actor, final Long groupId, final Integer topicId) {
        return new BoardGetCommentsQueryWithExtended(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.getTopics")
    public BoardGetTopicsQueryWithExtended getTopicsExtended(final UserActor actor, final Long groupId) {
        return new BoardGetTopicsQueryWithExtended(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("board.getTopics")
    public BoardGetTopicsQueryWithExtended getTopicsExtended(final ServiceActor actor, final Long groupId) {
        return new BoardGetTopicsQueryWithExtended(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("board.getTopics")
    public BoardGetTopicsQuery getTopics(final UserActor actor, final Long groupId) {
        return new BoardGetTopicsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("board.getTopics")
    public BoardGetTopicsQuery getTopics(final UserActor actor) {
        return new BoardGetTopicsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.getTopics")
    public BoardGetTopicsQuery getTopics(final ServiceActor actor, final Long groupId) {
        return new BoardGetTopicsQuery(this.getClient(), actor, groupId);
    }
    
    @ApiMethod("board.getTopics")
    public BoardGetTopicsQuery getTopics(final ServiceActor actor) {
        return new BoardGetTopicsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.openTopic")
    public BoardOpenTopicQuery openTopic(final UserActor actor, final Long groupId, final Integer topicId) {
        return new BoardOpenTopicQuery(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.openTopic")
    public BoardOpenTopicQuery openTopic(final UserActor actor) {
        return new BoardOpenTopicQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.restoreComment")
    public BoardRestoreCommentQuery restoreComment(final UserActor actor, final Long groupId, final Integer topicId, final Integer commentId) {
        return new BoardRestoreCommentQuery(this.getClient(), actor, groupId, topicId, commentId);
    }
    
    @ApiMethod("board.restoreComment")
    public BoardRestoreCommentQuery restoreComment(final UserActor actor) {
        return new BoardRestoreCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.restoreComment")
    public BoardRestoreCommentQuery restoreComment(final GroupActor actor, final Long groupId, final Integer topicId, final Integer commentId) {
        return new BoardRestoreCommentQuery(this.getClient(), actor, groupId, topicId, commentId);
    }
    
    @ApiMethod("board.restoreComment")
    public BoardRestoreCommentQuery restoreComment(final GroupActor actor) {
        return new BoardRestoreCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("board.unfixTopic")
    public BoardUnfixTopicQuery unfixTopic(final UserActor actor, final Long groupId, final Integer topicId) {
        return new BoardUnfixTopicQuery(this.getClient(), actor, groupId, topicId);
    }
    
    @ApiMethod("board.unfixTopic")
    public BoardUnfixTopicQuery unfixTopic(final UserActor actor) {
        return new BoardUnfixTopicQuery(this.getClient(), actor);
    }
}
