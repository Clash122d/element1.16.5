// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupFullSection implements EnumParam<Integer>
{
    @SerializedName("0")
    NONE(Integer.valueOf(0)), 
    @SerializedName("1")
    PHOTOS(Integer.valueOf(1)), 
    @SerializedName("2")
    TOPICS(Integer.valueOf(2)), 
    @SerializedName("3")
    AUDIOS(Integer.valueOf(3)), 
    @SerializedName("4")
    VIDEOS(Integer.valueOf(4)), 
    @SerializedName("5")
    MARKET(Integer.valueOf(5)), 
    @SerializedName("6")
    STORIES(Integer.valueOf(6)), 
    @SerializedName("7")
    APPS(Integer.valueOf(7)), 
    @SerializedName("8")
    FOLLOWERS(Integer.valueOf(8)), 
    @SerializedName("9")
    LINKS(Integer.valueOf(9)), 
    @SerializedName("10")
    EVENTS(Integer.valueOf(10)), 
    @SerializedName("11")
    PLACES(Integer.valueOf(11)), 
    @SerializedName("12")
    CONTACTS(Integer.valueOf(12)), 
    @SerializedName("13")
    APP_BTNS(Integer.valueOf(13)), 
    @SerializedName("14")
    DOCS(Integer.valueOf(14)), 
    @SerializedName("15")
    EVENT_COUNTERS(Integer.valueOf(15)), 
    @SerializedName("16")
    GROUP_MESSAGES(Integer.valueOf(16)), 
    @SerializedName("24")
    ALBUMS(Integer.valueOf(24)), 
    @SerializedName("26")
    CATEGORIES(Integer.valueOf(26)), 
    @SerializedName("27")
    ADMIN_HELP(Integer.valueOf(27)), 
    @SerializedName("31")
    APP_WIDGET(Integer.valueOf(31)), 
    @SerializedName("32")
    PUBLIC_HELP(Integer.valueOf(32)), 
    @SerializedName("33")
    HS_DONATION_APP(Integer.valueOf(33)), 
    @SerializedName("34")
    HS_MARKET_APP(Integer.valueOf(34)), 
    @SerializedName("35")
    ADDRESSES(Integer.valueOf(35)), 
    @SerializedName("36")
    ARTIST_PAGE(Integer.valueOf(36)), 
    @SerializedName("37")
    PODCAST(Integer.valueOf(37)), 
    @SerializedName("39")
    ARTICLES(Integer.valueOf(39)), 
    @SerializedName("40")
    ADMIN_TIPS(Integer.valueOf(40)), 
    @SerializedName("41")
    MENU(Integer.valueOf(41)), 
    @SerializedName("42")
    FIXED_POST(Integer.valueOf(42)), 
    @SerializedName("43")
    CHATS(Integer.valueOf(43)), 
    @SerializedName("44")
    EVERGREEN_NOTICE(Integer.valueOf(44)), 
    @SerializedName("45")
    MUSICIANS(Integer.valueOf(45)), 
    @SerializedName("46")
    NARRATIVES(Integer.valueOf(46)), 
    @SerializedName("47")
    DONUT_DONATE(Integer.valueOf(47)), 
    @SerializedName("48")
    CLIPS(Integer.valueOf(48)), 
    @SerializedName("49")
    MARKET_CART(Integer.valueOf(49)), 
    @SerializedName("50")
    CURATORS(Integer.valueOf(50)), 
    @SerializedName("51")
    MARKET_SERVICES(Integer.valueOf(51)), 
    @SerializedName("53")
    CLASSIFIEDS(Integer.valueOf(53)), 
    @SerializedName("54")
    TEXTLIVES(Integer.valueOf(54)), 
    @SerializedName("55")
    DONUT_FOR_DONS(Integer.valueOf(55)), 
    @SerializedName("57")
    BADGES(Integer.valueOf(57)), 
    @SerializedName("58")
    CHATS_CREATION(Integer.valueOf(58)), 
    @SerializedName("59")
    STREAM_CREATION(Integer.valueOf(59)), 
    @SerializedName("60")
    RATING(Integer.valueOf(60)), 
    @SerializedName("61")
    SERVICE_RATING(Integer.valueOf(61)), 
    @SerializedName("62")
    RECOMMENDED_TIPS_WIDGET(Integer.valueOf(62));
    
    private final Integer value;
    
    private GroupFullSection(final Integer value) {
        this.value = value;
    }
    
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toString().toLowerCase();
    }
}
