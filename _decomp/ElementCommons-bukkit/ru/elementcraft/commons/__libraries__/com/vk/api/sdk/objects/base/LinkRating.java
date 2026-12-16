// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinkRating implements Validable
{
    @SerializedName("reviews_count")
    private Integer reviewsCount;
    @SerializedName("stars")
    private Number stars;
    @SerializedName("type")
    private LinkRatingType type;
    
    public Integer getReviewsCount() {
        return this.reviewsCount;
    }
    
    public LinkRating setReviewsCount(final Integer reviewsCount) {
        this.reviewsCount = reviewsCount;
        return this;
    }
    
    public Number getStars() {
        return this.stars;
    }
    
    public LinkRating setStars(final Number stars) {
        this.stars = stars;
        return this;
    }
    
    public LinkRatingType getType() {
        return this.type;
    }
    
    public LinkRating setType(final LinkRatingType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.stars, this.reviewsCount, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkRating linkRating = (LinkRating)o;
        return Objects.equals(this.stars, linkRating.stars) && Objects.equals(this.type, linkRating.type) && Objects.equals(this.reviewsCount, linkRating.reviewsCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkRating{");
        sb.append("stars=").append(this.stars);
        sb.append(", type='").append(this.type).append("'");
        sb.append(", reviewsCount=").append(this.reviewsCount);
        sb.append('}');
        return sb.toString();
    }
}
