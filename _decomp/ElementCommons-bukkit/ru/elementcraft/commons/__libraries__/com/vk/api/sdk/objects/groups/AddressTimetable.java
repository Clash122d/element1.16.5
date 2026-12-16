// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddressTimetable implements Validable
{
    @SerializedName("fri")
    private AddressTimetableDay fri;
    @SerializedName("mon")
    private AddressTimetableDay mon;
    @SerializedName("sat")
    private AddressTimetableDay sat;
    @SerializedName("sun")
    private AddressTimetableDay sun;
    @SerializedName("thu")
    private AddressTimetableDay thu;
    @SerializedName("tue")
    private AddressTimetableDay tue;
    @SerializedName("wed")
    private AddressTimetableDay wed;
    
    public AddressTimetableDay getFri() {
        return this.fri;
    }
    
    public AddressTimetable setFri(final AddressTimetableDay fri) {
        this.fri = fri;
        return this;
    }
    
    public AddressTimetableDay getMon() {
        return this.mon;
    }
    
    public AddressTimetable setMon(final AddressTimetableDay mon) {
        this.mon = mon;
        return this;
    }
    
    public AddressTimetableDay getSat() {
        return this.sat;
    }
    
    public AddressTimetable setSat(final AddressTimetableDay sat) {
        this.sat = sat;
        return this;
    }
    
    public AddressTimetableDay getSun() {
        return this.sun;
    }
    
    public AddressTimetable setSun(final AddressTimetableDay sun) {
        this.sun = sun;
        return this;
    }
    
    public AddressTimetableDay getThu() {
        return this.thu;
    }
    
    public AddressTimetable setThu(final AddressTimetableDay thu) {
        this.thu = thu;
        return this;
    }
    
    public AddressTimetableDay getTue() {
        return this.tue;
    }
    
    public AddressTimetable setTue(final AddressTimetableDay tue) {
        this.tue = tue;
        return this;
    }
    
    public AddressTimetableDay getWed() {
        return this.wed;
    }
    
    public AddressTimetable setWed(final AddressTimetableDay wed) {
        this.wed = wed;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.thu, this.tue, this.sat, this.wed, this.fri, this.mon, this.sun);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddressTimetable addressTimetable = (AddressTimetable)o;
        return Objects.equals(this.thu, addressTimetable.thu) && Objects.equals(this.tue, addressTimetable.tue) && Objects.equals(this.sat, addressTimetable.sat) && Objects.equals(this.wed, addressTimetable.wed) && Objects.equals(this.fri, addressTimetable.fri) && Objects.equals(this.mon, addressTimetable.mon) && Objects.equals(this.sun, addressTimetable.sun);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddressTimetable{");
        sb.append("thu=").append(this.thu);
        sb.append(", tue=").append(this.tue);
        sb.append(", sat=").append(this.sat);
        sb.append(", wed=").append(this.wed);
        sb.append(", fri=").append(this.fri);
        sb.append(", mon=").append(this.mon);
        sb.append(", sun=").append(this.sun);
        sb.append('}');
        return sb.toString();
    }
}
