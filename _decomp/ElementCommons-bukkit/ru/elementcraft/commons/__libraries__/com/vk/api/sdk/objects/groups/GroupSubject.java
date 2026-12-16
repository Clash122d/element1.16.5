// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GroupSubject implements EnumParam<Integer>
{
    @SerializedName("1")
    AUTO(Integer.valueOf(1)), 
    @SerializedName("2")
    ACTIVITY_HOLIDAYS(Integer.valueOf(2)), 
    @SerializedName("3")
    BUSINESS(Integer.valueOf(3)), 
    @SerializedName("4")
    PETS(Integer.valueOf(4)), 
    @SerializedName("5")
    HEALTH(Integer.valueOf(5)), 
    @SerializedName("6")
    DATING_AND_COMMUNICATION(Integer.valueOf(6)), 
    @SerializedName("7")
    GAMES(Integer.valueOf(7)), 
    @SerializedName("8")
    IT(Integer.valueOf(8)), 
    @SerializedName("9")
    CINEMA(Integer.valueOf(9)), 
    @SerializedName("10")
    BEAUTY_AND_FASHION(Integer.valueOf(10)), 
    @SerializedName("11")
    COOKING(Integer.valueOf(11)), 
    @SerializedName("12")
    ART_AND_CULTURE(Integer.valueOf(12)), 
    @SerializedName("13")
    LITERATURE(Integer.valueOf(13)), 
    @SerializedName("14")
    MOBILE_SERVICES_AND_INTERNET(Integer.valueOf(14)), 
    @SerializedName("15")
    MUSIC(Integer.valueOf(15)), 
    @SerializedName("16")
    SCIENCE_AND_TECHNOLOGY(Integer.valueOf(16)), 
    @SerializedName("17")
    REAL_ESTATE(Integer.valueOf(17)), 
    @SerializedName("18")
    NEWS_AND_MEDIA(Integer.valueOf(18)), 
    @SerializedName("19")
    SECURITY(Integer.valueOf(19)), 
    @SerializedName("20")
    EDUCATION(Integer.valueOf(20)), 
    @SerializedName("21")
    HOME_AND_RENOVATIONS(Integer.valueOf(21)), 
    @SerializedName("22")
    POLITICS(Integer.valueOf(22)), 
    @SerializedName("23")
    FOOD(Integer.valueOf(23)), 
    @SerializedName("24")
    INDUSTRY(Integer.valueOf(24)), 
    @SerializedName("25")
    TRAVEL(Integer.valueOf(25)), 
    @SerializedName("26")
    WORK(Integer.valueOf(26)), 
    @SerializedName("27")
    ENTERTAINMENT(Integer.valueOf(27)), 
    @SerializedName("28")
    RELIGION(Integer.valueOf(28)), 
    @SerializedName("29")
    FAMILY(Integer.valueOf(29)), 
    @SerializedName("30")
    SPORTS(Integer.valueOf(30)), 
    @SerializedName("31")
    INSURANCE(Integer.valueOf(31)), 
    @SerializedName("32")
    TELEVISION(Integer.valueOf(32)), 
    @SerializedName("33")
    GOODS_AND_SERVICES(Integer.valueOf(33)), 
    @SerializedName("34")
    HOBBIES(Integer.valueOf(34)), 
    @SerializedName("35")
    FINANCE(Integer.valueOf(35)), 
    @SerializedName("36")
    PHOTO(Integer.valueOf(36)), 
    @SerializedName("37")
    ESOTERICS(Integer.valueOf(37)), 
    @SerializedName("38")
    ELECTRONICS_AND_APPLIANCES(Integer.valueOf(38)), 
    @SerializedName("39")
    EROTIC(Integer.valueOf(39)), 
    @SerializedName("40")
    HUMOR(Integer.valueOf(40)), 
    @SerializedName("41")
    SOCIETY_HUMANITIES(Integer.valueOf(41)), 
    @SerializedName("42")
    DESIGN_AND_GRAPHICS(Integer.valueOf(42));
    
    private final Integer value;
    
    private GroupSubject(final Integer value) {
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
