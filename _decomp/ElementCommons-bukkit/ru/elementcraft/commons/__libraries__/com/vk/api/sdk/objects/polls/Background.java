// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.GradientPoint;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Image;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Background implements Validable
{
    @SerializedName("angle")
    private Integer angle;
    @SerializedName("color")
    private String color;
    @SerializedName("height")
    private Integer height;
    @SerializedName("id")
    private Integer id;
    @SerializedName("images")
    private List<Image> images;
    @SerializedName("name")
    private String name;
    @SerializedName("points")
    private List<GradientPoint> points;
    @SerializedName("type")
    private BackgroundType type;
    @SerializedName("width")
    private Integer width;
    
    public Integer getAngle() {
        return this.angle;
    }
    
    public Background setAngle(final Integer angle) {
        this.angle = angle;
        return this;
    }
    
    public String getColor() {
        return this.color;
    }
    
    public Background setColor(final String color) {
        this.color = color;
        return this;
    }
    
    public Integer getHeight() {
        return this.height;
    }
    
    public Background setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Background setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public List<Image> getImages() {
        return this.images;
    }
    
    public Background setImages(final List<Image> images) {
        this.images = images;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Background setName(final String name) {
        this.name = name;
        return this;
    }
    
    public List<GradientPoint> getPoints() {
        return this.points;
    }
    
    public Background setPoints(final List<GradientPoint> points) {
        this.points = points;
        return this;
    }
    
    public BackgroundType getType() {
        return this.type;
    }
    
    public Background setType(final BackgroundType type) {
        this.type = type;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public Background setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.images, this.color, this.name, this.width, this.angle, this.id, this.type, this.height, this.points);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Background background = (Background)o;
        return Objects.equals(this.images, background.images) && Objects.equals(this.color, background.color) && Objects.equals(this.name, background.name) && Objects.equals(this.width, background.width) && Objects.equals(this.angle, background.angle) && Objects.equals(this.id, background.id) && Objects.equals(this.type, background.type) && Objects.equals(this.height, background.height) && Objects.equals(this.points, background.points);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Background{");
        sb.append("images=").append(this.images);
        sb.append(", color='").append(this.color).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", width=").append(this.width);
        sb.append(", angle=").append(this.angle);
        sb.append(", id=").append(this.id);
        sb.append(", type='").append(this.type).append("'");
        sb.append(", height=").append(this.height);
        sb.append(", points=").append(this.points);
        sb.append('}');
        return sb.toString();
    }
}
