// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesRestoreCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesGetCommentsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesGetByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesEditCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesDeleteCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesDeleteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesCreateCommentQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notes.NotesAddQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Notes extends AbstractAction
{
    public Notes(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("notes.add")
    public NotesAddQuery add(final UserActor actor, final String title, final String text) {
        return new NotesAddQuery(this.getClient(), actor, title, text);
    }
    
    @ApiMethod("notes.add")
    public NotesAddQuery add(final UserActor actor) {
        return new NotesAddQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notes.createComment")
    public NotesCreateCommentQuery createComment(final UserActor actor, final Integer noteId, final String message) {
        return new NotesCreateCommentQuery(this.getClient(), actor, noteId, message);
    }
    
    @ApiMethod("notes.createComment")
    public NotesCreateCommentQuery createComment(final UserActor actor) {
        return new NotesCreateCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notes.delete")
    public NotesDeleteQuery delete(final UserActor actor, final Integer noteId) {
        return new NotesDeleteQuery(this.getClient(), actor, noteId);
    }
    
    @ApiMethod("notes.delete")
    public NotesDeleteQuery delete(final UserActor actor) {
        return new NotesDeleteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notes.deleteComment")
    public NotesDeleteCommentQuery deleteComment(final UserActor actor, final Integer commentId) {
        return new NotesDeleteCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("notes.deleteComment")
    public NotesDeleteCommentQuery deleteComment(final UserActor actor) {
        return new NotesDeleteCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notes.edit")
    public NotesEditQuery edit(final UserActor actor, final Integer noteId, final String title, final String text) {
        return new NotesEditQuery(this.getClient(), actor, noteId, title, text);
    }
    
    @ApiMethod("notes.edit")
    public NotesEditQuery edit(final UserActor actor) {
        return new NotesEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notes.editComment")
    public NotesEditCommentQuery editComment(final UserActor actor, final Integer commentId, final String message) {
        return new NotesEditCommentQuery(this.getClient(), actor, commentId, message);
    }
    
    @ApiMethod("notes.editComment")
    public NotesEditCommentQuery editComment(final UserActor actor) {
        return new NotesEditCommentQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notes.get")
    public NotesGetQuery get(final UserActor actor) {
        return new NotesGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notes.getById")
    public NotesGetByIdQuery getById(final UserActor actor, final Integer noteId) {
        return new NotesGetByIdQuery(this.getClient(), actor, noteId);
    }
    
    @ApiMethod("notes.getById")
    public NotesGetByIdQuery getById(final UserActor actor) {
        return new NotesGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notes.getComments")
    public NotesGetCommentsQuery getComments(final UserActor actor, final Integer noteId) {
        return new NotesGetCommentsQuery(this.getClient(), actor, noteId);
    }
    
    @ApiMethod("notes.getComments")
    public NotesGetCommentsQuery getComments(final UserActor actor) {
        return new NotesGetCommentsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notes.restoreComment")
    public NotesRestoreCommentQuery restoreComment(final UserActor actor, final Integer commentId) {
        return new NotesRestoreCommentQuery(this.getClient(), actor, commentId);
    }
    
    @ApiMethod("notes.restoreComment")
    public NotesRestoreCommentQuery restoreComment(final UserActor actor) {
        return new NotesRestoreCommentQuery(this.getClient(), actor);
    }
}
