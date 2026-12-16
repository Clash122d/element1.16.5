// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupMarketCurrency;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.EditAgeLimits;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupWiki;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupDocs;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupAudio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupVideo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupPhotos;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupTopics;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupWall;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupSubject;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupAccess;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsEditQuery extends AbstractQueryBuilder<GroupsEditQuery, OkResponse>
{
    public GroupsEditQuery(final VkApiClient client, final GroupActor actor, final Long groupId) {
        super(client, "groups.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
    }
    
    public GroupsEditQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsEditQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsEditQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("title")
    public GroupsEditQuery title(final String value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("description")
    public GroupsEditQuery description(final String value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("screen_name")
    public GroupsEditQuery screenName(final String value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("screen_name", value);
    }
    
    @ApiParam("access")
    public GroupsEditQuery access(final GroupAccess value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("access", (EnumParam)value);
    }
    
    @ApiParam("website")
    public GroupsEditQuery website(final String value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("website", value);
    }
    
    @ApiParam("subject")
    public GroupsEditQuery subject(final GroupSubject value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("subject", (EnumParam)value);
    }
    
    @ApiParam("email")
    public GroupsEditQuery email(final String value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("email", value);
    }
    
    @ApiParam("phone")
    public GroupsEditQuery phone(final String value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("phone", value);
    }
    
    @ApiParam("rss")
    public GroupsEditQuery rss(final String value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("rss", value);
    }
    
    @ApiParam("event_start_date")
    public GroupsEditQuery eventStartDate(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("event_start_date", (int)value);
    }
    
    @ApiParam("event_finish_date")
    public GroupsEditQuery eventFinishDate(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("event_finish_date", (int)value);
    }
    
    @ApiParam("event_group_id")
    public GroupsEditQuery eventGroupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("event_group_id", value);
    }
    
    @ApiParam("public_category")
    public GroupsEditQuery publicCategory(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("public_category", (int)value);
    }
    
    @ApiParam("public_subcategory")
    public GroupsEditQuery publicSubcategory(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("public_subcategory", (int)value);
    }
    
    @ApiParam("public_date")
    public GroupsEditQuery publicDate(final String value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("public_date", value);
    }
    
    @ApiParam("wall")
    public GroupsEditQuery wall(final GroupWall value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("wall", (EnumParam)value);
    }
    
    @ApiParam("topics")
    public GroupsEditQuery topics(final GroupTopics value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("topics", (EnumParam)value);
    }
    
    @ApiParam("photos")
    public GroupsEditQuery photos(final GroupPhotos value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("photos", (EnumParam)value);
    }
    
    @ApiParam("video")
    public GroupsEditQuery video(final GroupVideo value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("video", (EnumParam)value);
    }
    
    @ApiParam("audio")
    public GroupsEditQuery audio(final GroupAudio value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("audio", (EnumParam)value);
    }
    
    @ApiParam("links")
    public GroupsEditQuery links(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("links", (boolean)value);
    }
    
    @ApiParam("events")
    public GroupsEditQuery events(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("events", (boolean)value);
    }
    
    @ApiParam("places")
    public GroupsEditQuery places(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("places", (boolean)value);
    }
    
    @ApiParam("contacts")
    public GroupsEditQuery contacts(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("contacts", (boolean)value);
    }
    
    @ApiParam("docs")
    public GroupsEditQuery docs(final GroupDocs value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("docs", (EnumParam)value);
    }
    
    @ApiParam("wiki")
    public GroupsEditQuery wiki(final GroupWiki value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("wiki", (EnumParam)value);
    }
    
    @ApiParam("messages")
    public GroupsEditQuery messages(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("messages", (boolean)value);
    }
    
    @ApiParam("articles")
    public GroupsEditQuery articles(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("articles", (boolean)value);
    }
    
    @ApiParam("addresses")
    public GroupsEditQuery addresses(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("addresses", (boolean)value);
    }
    
    @ApiParam("age_limits")
    public GroupsEditQuery ageLimits(final EditAgeLimits value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("age_limits", (EnumParam)value);
    }
    
    @ApiParam("market")
    public GroupsEditQuery market(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market", (boolean)value);
    }
    
    @ApiParam("market_comments")
    public GroupsEditQuery marketComments(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_comments", (boolean)value);
    }
    
    @ApiParam("market_currency")
    public GroupsEditQuery marketCurrency(final GroupMarketCurrency value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_currency", (EnumParam)value);
    }
    
    @ApiParam("market_contact")
    public GroupsEditQuery marketContact(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_contact", (int)value);
    }
    
    @ApiParam("market_wiki")
    public GroupsEditQuery marketWiki(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_wiki", (int)value);
    }
    
    @ApiParam("obscene_filter")
    public GroupsEditQuery obsceneFilter(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("obscene_filter", (boolean)value);
    }
    
    @ApiParam("obscene_stopwords")
    public GroupsEditQuery obsceneStopwords(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("obscene_stopwords", (boolean)value);
    }
    
    @ApiParam("toxic_filter")
    public GroupsEditQuery toxicFilter(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("toxic_filter", (boolean)value);
    }
    
    @ApiParam("disable_replies_from_groups")
    public GroupsEditQuery disableRepliesFromGroups(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("disable_replies_from_groups", (boolean)value);
    }
    
    @ApiParam("main_section")
    public GroupsEditQuery mainSection(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("main_section", (int)value);
    }
    
    @ApiParam("secondary_section")
    public GroupsEditQuery secondarySection(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("secondary_section", (int)value);
    }
    
    @ApiParam("country")
    public GroupsEditQuery country(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("country", (int)value);
    }
    
    @ApiParam("city")
    public GroupsEditQuery city(final Integer value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("city", (int)value);
    }
    
    @ApiParam("market_buttons")
    public GroupsEditQuery marketButtons(final JsonObject... value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_buttons", new Gson().toJson(value));
    }
    
    @ApiParam("market_buttons")
    public GroupsEditQuery marketButtons(final List<JsonObject> value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_buttons", new Gson().toJson(value));
    }
    
    @ApiParam("market_country")
    public GroupsEditQuery marketCountry(final Integer... value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_country", value);
    }
    
    @ApiParam("market_country")
    public GroupsEditQuery marketCountry(final List<Integer> value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_country", value);
    }
    
    @ApiParam("market_city")
    public GroupsEditQuery marketCity(final Integer... value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_city", value);
    }
    
    @ApiParam("market_city")
    public GroupsEditQuery marketCity(final List<Integer> value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("market_city", value);
    }
    
    @ApiParam("obscene_words")
    public GroupsEditQuery obsceneWords(final String... value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("obscene_words", value);
    }
    
    @ApiParam("obscene_words")
    public GroupsEditQuery obsceneWords(final List<String> value) {
        return ((AbstractQueryBuilder<GroupsEditQuery, R>)this).unsafeParam("obscene_words", value);
    }
    
    @Override
    protected GroupsEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
