// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Info implements Validable
{
    @SerializedName("2fa_required")
    private BoolInt _2faRequired;
    @SerializedName("https_required")
    private BoolInt httpsRequired;
    @SerializedName("intro")
    private Integer intro;
    @SerializedName("lang")
    private Integer lang;
    @SerializedName("no_wall_replies")
    private BoolInt noWallReplies;
    @SerializedName("own_posts_default")
    private BoolInt ownPostsDefault;
    
    public boolean is_2faRequired() {
        return this._2faRequired == BoolInt.YES;
    }
    
    public BoolInt get_2faRequired() {
        return this._2faRequired;
    }
    
    public boolean isHttpsRequired() {
        return this.httpsRequired == BoolInt.YES;
    }
    
    public BoolInt getHttpsRequired() {
        return this.httpsRequired;
    }
    
    public Integer getIntro() {
        return this.intro;
    }
    
    public Info setIntro(final Integer intro) {
        this.intro = intro;
        return this;
    }
    
    public Integer getLang() {
        return this.lang;
    }
    
    public Info setLang(final Integer lang) {
        this.lang = lang;
        return this;
    }
    
    public boolean isNoWallReplies() {
        return this.noWallReplies == BoolInt.YES;
    }
    
    public BoolInt getNoWallReplies() {
        return this.noWallReplies;
    }
    
    public boolean isOwnPostsDefault() {
        return this.ownPostsDefault == BoolInt.YES;
    }
    
    public BoolInt getOwnPostsDefault() {
        return this.ownPostsDefault;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.intro, this.lang, this.ownPostsDefault, this.noWallReplies, this._2faRequired, this.httpsRequired);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Info info = (Info)o;
        return Objects.equals(this.noWallReplies, info.noWallReplies) && Objects.equals(this.ownPostsDefault, info.ownPostsDefault) && Objects.equals(this.intro, info.intro) && Objects.equals(this.httpsRequired, info.httpsRequired) && Objects.equals(this._2faRequired, info._2faRequired) && Objects.equals(this.lang, info.lang);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Info{");
        sb.append("noWallReplies=").append(this.noWallReplies);
        sb.append(", ownPostsDefault=").append(this.ownPostsDefault);
        sb.append(", intro=").append(this.intro);
        sb.append(", httpsRequired=").append(this.httpsRequired);
        sb.append(", _2faRequired=").append(this._2faRequired);
        sb.append(", lang=").append(this.lang);
        sb.append('}');
        return sb.toString();
    }
}
