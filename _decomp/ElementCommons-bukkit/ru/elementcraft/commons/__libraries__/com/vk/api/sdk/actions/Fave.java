// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveTrackPageInteractionQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveSetTagsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveSetPageTagsQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveReorderTagsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveRemoveVideoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveRemoveTagQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveRemoveProductQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveRemovePostQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveRemovePageQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveRemoveLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveRemoveArticleQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveMarkSeenQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveGetTagsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveGetPagesQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveGetQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveEditTagQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveAddVideoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveAddTagQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveAddProductQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveAddPostQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveAddPageQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveAddLinkQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave.FaveAddArticleQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Fave extends AbstractAction
{
    public Fave(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("fave.addArticle")
    public FaveAddArticleQuery addArticle(final UserActor actor, final String url) {
        return new FaveAddArticleQuery(this.getClient(), actor, url);
    }
    
    @ApiMethod("fave.addArticle")
    public FaveAddArticleQuery addArticle(final UserActor actor) {
        return new FaveAddArticleQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.addLink")
    public FaveAddLinkQuery addLink(final UserActor actor, final String link) {
        return new FaveAddLinkQuery(this.getClient(), actor, link);
    }
    
    @ApiMethod("fave.addLink")
    public FaveAddLinkQuery addLink(final UserActor actor) {
        return new FaveAddLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.addPage")
    public FaveAddPageQuery addPage(final UserActor actor) {
        return new FaveAddPageQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.addPost")
    public FaveAddPostQuery addPost(final UserActor actor, final Long ownerId, final Integer id) {
        return new FaveAddPostQuery(this.getClient(), actor, ownerId, id);
    }
    
    @ApiMethod("fave.addPost")
    public FaveAddPostQuery addPost(final UserActor actor) {
        return new FaveAddPostQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.addProduct")
    public FaveAddProductQuery addProduct(final UserActor actor, final Long ownerId, final Integer id) {
        return new FaveAddProductQuery(this.getClient(), actor, ownerId, id);
    }
    
    @ApiMethod("fave.addProduct")
    public FaveAddProductQuery addProduct(final UserActor actor) {
        return new FaveAddProductQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.addTag")
    public FaveAddTagQuery addTag(final UserActor actor) {
        return new FaveAddTagQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.addVideo")
    public FaveAddVideoQuery addVideo(final UserActor actor, final Long ownerId, final Integer id) {
        return new FaveAddVideoQuery(this.getClient(), actor, ownerId, id);
    }
    
    @ApiMethod("fave.addVideo")
    public FaveAddVideoQuery addVideo(final UserActor actor) {
        return new FaveAddVideoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.editTag")
    public FaveEditTagQuery editTag(final UserActor actor, final Integer id, final String name) {
        return new FaveEditTagQuery(this.getClient(), actor, id, name);
    }
    
    @ApiMethod("fave.editTag")
    public FaveEditTagQuery editTag(final UserActor actor) {
        return new FaveEditTagQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.get")
    public FaveGetQuery get(final UserActor actor) {
        return new FaveGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.get")
    public FaveGetQueryWithExtended getExtended(final UserActor actor) {
        return new FaveGetQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("fave.getPages")
    public FaveGetPagesQuery getPages(final UserActor actor) {
        return new FaveGetPagesQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.getTags")
    public FaveGetTagsQuery getTags(final UserActor actor) {
        return new FaveGetTagsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.markSeen")
    public FaveMarkSeenQuery markSeen(final UserActor actor) {
        return new FaveMarkSeenQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.removeArticle")
    public FaveRemoveArticleQuery removeArticle(final UserActor actor, final Long ownerId, final Integer articleId) {
        return new FaveRemoveArticleQuery(this.getClient(), actor, ownerId, articleId);
    }
    
    @ApiMethod("fave.removeArticle")
    public FaveRemoveArticleQuery removeArticle(final UserActor actor) {
        return new FaveRemoveArticleQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.removeLink")
    public FaveRemoveLinkQuery removeLink(final UserActor actor) {
        return new FaveRemoveLinkQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.removePage")
    public FaveRemovePageQuery removePage(final UserActor actor) {
        return new FaveRemovePageQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.removePost")
    public FaveRemovePostQuery removePost(final UserActor actor, final Long ownerId, final Integer id) {
        return new FaveRemovePostQuery(this.getClient(), actor, ownerId, id);
    }
    
    @ApiMethod("fave.removePost")
    public FaveRemovePostQuery removePost(final UserActor actor) {
        return new FaveRemovePostQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.removeProduct")
    public FaveRemoveProductQuery removeProduct(final UserActor actor, final Long ownerId, final Integer id) {
        return new FaveRemoveProductQuery(this.getClient(), actor, ownerId, id);
    }
    
    @ApiMethod("fave.removeProduct")
    public FaveRemoveProductQuery removeProduct(final UserActor actor) {
        return new FaveRemoveProductQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.removeTag")
    public FaveRemoveTagQuery removeTag(final UserActor actor, final Integer id) {
        return new FaveRemoveTagQuery(this.getClient(), actor, id);
    }
    
    @ApiMethod("fave.removeTag")
    public FaveRemoveTagQuery removeTag(final UserActor actor) {
        return new FaveRemoveTagQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.removeVideo")
    public FaveRemoveVideoQuery removeVideo(final UserActor actor, final Long ownerId, final Integer id) {
        return new FaveRemoveVideoQuery(this.getClient(), actor, ownerId, id);
    }
    
    @ApiMethod("fave.removeVideo")
    public FaveRemoveVideoQuery removeVideo(final UserActor actor) {
        return new FaveRemoveVideoQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.reorderTags")
    public FaveReorderTagsQuery reorderTags(final UserActor actor, final Integer... ids) {
        return new FaveReorderTagsQuery(this.getClient(), actor, ids);
    }
    
    @ApiMethod("fave.reorderTags")
    public FaveReorderTagsQuery reorderTags(final UserActor actor, final List<Integer> ids) {
        return new FaveReorderTagsQuery(this.getClient(), actor, ids);
    }
    
    @ApiMethod("fave.reorderTags")
    public FaveReorderTagsQuery reorderTags(final UserActor actor) {
        return new FaveReorderTagsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.setPageTags")
    public FaveSetPageTagsQuery setPageTags(final UserActor actor) {
        return new FaveSetPageTagsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.setTags")
    public FaveSetTagsQuery setTags(final UserActor actor) {
        return new FaveSetTagsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("fave.trackPageInteraction")
    public FaveTrackPageInteractionQuery trackPageInteraction(final UserActor actor) {
        return new FaveTrackPageInteractionQuery(this.getClient(), actor);
    }
}
