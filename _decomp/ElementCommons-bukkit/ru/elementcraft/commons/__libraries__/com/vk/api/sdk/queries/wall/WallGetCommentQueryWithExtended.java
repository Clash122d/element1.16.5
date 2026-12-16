// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.GetCommentExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallGetCommentQueryWithExtended extends AbstractQueryBuilder<WallGetCommentQueryWithExtended, GetCommentExtendedResponse>
{
    public WallGetCommentQueryWithExtended(final VkApiClient client, final UserActor actor, final Integer commentId) {
        super(client, "wall.getComment", GetCommentExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.commentId(commentId);
        this.extended(true);
    }
    
    @ApiParam("owner_id")
    public WallGetCommentQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallGetCommentQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public WallGetCommentQueryWithExtended commentId(final Integer value) {
        return ((AbstractQueryBuilder<WallGetCommentQueryWithExtended, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("extended")
    protected WallGetCommentQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<WallGetCommentQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public WallGetCommentQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<WallGetCommentQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public WallGetCommentQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<WallGetCommentQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WallGetCommentQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("comment_id", "access_token");
    }
}
