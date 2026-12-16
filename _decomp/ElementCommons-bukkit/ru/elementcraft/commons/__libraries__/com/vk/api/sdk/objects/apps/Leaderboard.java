// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Leaderboard implements Validable
{
    @SerializedName("level")
    private Integer level;
    @SerializedName("points")
    private Integer points;
    @SerializedName("score")
    private Integer score;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Integer getLevel() {
        return this.level;
    }
    
    public Leaderboard setLevel(final Integer level) {
        this.level = level;
        return this;
    }
    
    public Integer getPoints() {
        return this.points;
    }
    
    public Leaderboard setPoints(final Integer points) {
        this.points = points;
        return this;
    }
    
    public Integer getScore() {
        return this.score;
    }
    
    public Leaderboard setScore(final Integer score) {
        this.score = score;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public Leaderboard setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.score, this.level, this.userId, this.points);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Leaderboard leaderboard = (Leaderboard)o;
        return Objects.equals(this.score, leaderboard.score) && Objects.equals(this.level, leaderboard.level) && Objects.equals(this.userId, leaderboard.userId) && Objects.equals(this.points, leaderboard.points);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Leaderboard{");
        sb.append("score=").append(this.score);
        sb.append(", level=").append(this.level);
        sb.append(", userId=").append(this.userId);
        sb.append(", points=").append(this.points);
        sb.append('}');
        return sb.toString();
    }
}
