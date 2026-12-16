// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.Objects;
import com.google.common.base.Preconditions;

public class IdAndData
{
    private int id;
    private byte data;
    
    public IdAndData(final int id) {
        this.id = id;
        this.data = -1;
    }
    
    public IdAndData(final int id, final int data) {
        Preconditions.checkArgument(data >= 0 && data <= 15, "Data has to be between 0 and 15: (id: " + id + " data: " + data);
        this.id = id;
        this.data = (byte)data;
    }
    
    public static int getId(final int rawData) {
        return rawData >> 4;
    }
    
    public static int getData(final int rawData) {
        return rawData & 0xF;
    }
    
    public static int toRawData(final int id) {
        return id << 4;
    }
    
    public static int removeData(final int data) {
        return data & 0xFFFFFFF0;
    }
    
    public static IdAndData fromRawData(final int rawData) {
        return new IdAndData(rawData >> 4, rawData & 0xF);
    }
    
    public static int toRawData(final int id, final int data) {
        return id << 4 | (data & 0xF);
    }
    
    public int toRawData() {
        return toRawData(this.id, this.data);
    }
    
    public IdAndData withData(final int data) {
        return new IdAndData(this.id, data);
    }
    
    public int getId() {
        return this.id;
    }
    
    public void setId(final int id) {
        this.id = id;
    }
    
    public byte getData() {
        return this.data;
    }
    
    public void setData(final int data) {
        this.data = (byte)data;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IdAndData idAndData = (IdAndData)o;
        return this.id == idAndData.id && this.data == idAndData.data;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.data);
    }
    
    @Override
    public String toString() {
        return "IdAndData{id=" + this.id + ", data=" + this.data;
    }
}
