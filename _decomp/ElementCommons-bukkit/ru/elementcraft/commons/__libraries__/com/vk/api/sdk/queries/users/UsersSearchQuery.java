// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.SearchStatus;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.SearchSex;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.SearchSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UsersSearchQuery extends AbstractQueryBuilder<UsersSearchQuery, SearchResponse>
{
    public UsersSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "users.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public UsersSearchQuery q(final String value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("sort")
    public UsersSearchQuery sort(final SearchSort value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public UsersSearchQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public UsersSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("city")
    public UsersSearchQuery city(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("city", (int)value);
    }
    
    @ApiParam("city_id")
    public UsersSearchQuery cityId(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("city_id", (int)value);
    }
    
    @ApiParam("country")
    public UsersSearchQuery country(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("country", (int)value);
    }
    
    @ApiParam("country_id")
    public UsersSearchQuery countryId(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("country_id", (int)value);
    }
    
    @ApiParam("hometown")
    public UsersSearchQuery hometown(final String value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("hometown", value);
    }
    
    @ApiParam("university_country")
    public UsersSearchQuery universityCountry(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("university_country", (int)value);
    }
    
    @ApiParam("university")
    public UsersSearchQuery university(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("university", (int)value);
    }
    
    @ApiParam("university_year")
    public UsersSearchQuery universityYear(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("university_year", (int)value);
    }
    
    @ApiParam("university_faculty")
    public UsersSearchQuery universityFaculty(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("university_faculty", (int)value);
    }
    
    @ApiParam("university_chair")
    public UsersSearchQuery universityChair(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("university_chair", (int)value);
    }
    
    @ApiParam("sex")
    public UsersSearchQuery sex(final SearchSex value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("sex", (EnumParam)value);
    }
    
    @ApiParam("status")
    public UsersSearchQuery status(final SearchStatus value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("status", (EnumParam)value);
    }
    
    @ApiParam("age_from")
    public UsersSearchQuery ageFrom(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("age_from", (int)value);
    }
    
    @ApiParam("age_to")
    public UsersSearchQuery ageTo(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("age_to", (int)value);
    }
    
    @ApiParam("birth_day")
    public UsersSearchQuery birthDay(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("birth_day", (int)value);
    }
    
    @ApiParam("birth_month")
    public UsersSearchQuery birthMonth(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("birth_month", (int)value);
    }
    
    @ApiParam("birth_year")
    public UsersSearchQuery birthYear(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("birth_year", (int)value);
    }
    
    @ApiParam("online")
    public UsersSearchQuery online(final Boolean value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("online", (boolean)value);
    }
    
    @ApiParam("has_photo")
    public UsersSearchQuery hasPhoto(final Boolean value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("has_photo", (boolean)value);
    }
    
    @ApiParam("school_country")
    public UsersSearchQuery schoolCountry(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("school_country", (int)value);
    }
    
    @ApiParam("school_city")
    public UsersSearchQuery schoolCity(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("school_city", (int)value);
    }
    
    @ApiParam("school_class")
    public UsersSearchQuery schoolClass(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("school_class", (int)value);
    }
    
    @ApiParam("school")
    public UsersSearchQuery school(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("school", (int)value);
    }
    
    @ApiParam("school_year")
    public UsersSearchQuery schoolYear(final Integer value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("school_year", (int)value);
    }
    
    @ApiParam("religion")
    public UsersSearchQuery religion(final String value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("religion", value);
    }
    
    @ApiParam("company")
    public UsersSearchQuery company(final String value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("company", value);
    }
    
    @ApiParam("position")
    public UsersSearchQuery position(final String value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("position", value);
    }
    
    @ApiParam("group_id")
    public UsersSearchQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("screen_ref")
    public UsersSearchQuery screenRef(final String value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("screen_ref", value);
    }
    
    @ApiParam("from_group_id")
    public UsersSearchQuery fromGroupId(final Long value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("from_group_id", value);
    }
    
    @ApiParam("fields")
    public UsersSearchQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public UsersSearchQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("from_list")
    public UsersSearchQuery fromList(final String... value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("from_list", value);
    }
    
    @ApiParam("from_list")
    public UsersSearchQuery fromList(final List<String> value) {
        return ((AbstractQueryBuilder<UsersSearchQuery, R>)this).unsafeParam("from_list", value);
    }
    
    @Override
    protected UsersSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
