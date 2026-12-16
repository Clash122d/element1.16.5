// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.rtree;

import java.util.Iterator;
import java.util.ArrayList;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.BasicDataType;

public class SpatialDataType extends BasicDataType<Spatial>
{
    private final int dimensions;
    
    public SpatialDataType(final int n) {
        DataUtils.checkArgument(n >= 1 && n < 32, "Dimensions must be between 1 and 31, is {0}", n);
        this.dimensions = n;
    }
    
    protected Spatial create(final long n, final float... array) {
        return new DefaultSpatial(n, array);
    }
    
    @Override
    public Spatial[] createStorage(final int n) {
        return new Spatial[n];
    }
    
    @Override
    public int compare(final Spatial spatial, final Spatial spatial2) {
        if (spatial == spatial2) {
            return 0;
        }
        if (spatial == null) {
            return -1;
        }
        if (spatial2 == null) {
            return 1;
        }
        return Long.compare(spatial.getId(), spatial2.getId());
    }
    
    public boolean equals(final Spatial spatial, final Spatial spatial2) {
        return spatial == spatial2 || (spatial != null && spatial2 != null && spatial.getId() == spatial2.getId());
    }
    
    @Override
    public int getMemory(final Spatial spatial) {
        return 40 + this.dimensions * 4;
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final Spatial spatial) {
        if (spatial.isNull()) {
            writeBuffer.putVarInt(-1);
            writeBuffer.putVarLong(spatial.getId());
            return;
        }
        int n = 0;
        for (int i = 0; i < this.dimensions; ++i) {
            if (spatial.min(i) == spatial.max(i)) {
                n |= 1 << i;
            }
        }
        writeBuffer.putVarInt(n);
        for (int j = 0; j < this.dimensions; ++j) {
            writeBuffer.putFloat(spatial.min(j));
            if ((n & 1 << j) == 0x0) {
                writeBuffer.putFloat(spatial.max(j));
            }
        }
        writeBuffer.putVarLong(spatial.getId());
    }
    
    @Override
    public Spatial read(final ByteBuffer byteBuffer) {
        final int varInt = DataUtils.readVarInt(byteBuffer);
        if (varInt == -1) {
            return this.create(DataUtils.readVarLong(byteBuffer), new float[0]);
        }
        final float[] array = new float[this.dimensions * 2];
        for (int i = 0; i < this.dimensions; ++i) {
            final float float1 = byteBuffer.getFloat();
            float float2;
            if ((varInt & 1 << i) != 0x0) {
                float2 = float1;
            }
            else {
                float2 = byteBuffer.getFloat();
            }
            array[i + i] = float1;
            array[i + i + 1] = float2;
        }
        return this.create(DataUtils.readVarLong(byteBuffer), array);
    }
    
    public boolean isOverlap(final Spatial spatial, final Spatial spatial2) {
        if (spatial.isNull() || spatial2.isNull()) {
            return false;
        }
        for (int i = 0; i < this.dimensions; ++i) {
            if (spatial.max(i) < spatial2.min(i) || spatial.min(i) > spatial2.max(i)) {
                return false;
            }
        }
        return true;
    }
    
    public void increaseBounds(final Spatial spatial, final Spatial spatial2) {
        if (spatial2.isNull() || spatial.isNull()) {
            return;
        }
        for (int i = 0; i < this.dimensions; ++i) {
            final float min = spatial2.min(i);
            if (min < spatial.min(i)) {
                spatial.setMin(i, min);
            }
            final float max = spatial2.max(i);
            if (max > spatial.max(i)) {
                spatial.setMax(i, max);
            }
        }
    }
    
    public float getAreaIncrease(final Spatial spatial, final Spatial spatial2) {
        if (spatial.isNull() || spatial2.isNull()) {
            return 0.0f;
        }
        final float min = spatial.min(0);
        final float max = spatial.max(0);
        float n = max - min;
        float n2 = Math.max(max, spatial2.max(0)) - Math.min(min, spatial2.min(0));
        for (int i = 1; i < this.dimensions; ++i) {
            final float min2 = spatial.min(i);
            final float max2 = spatial.max(i);
            n *= max2 - min2;
            n2 *= Math.max(max2, spatial2.max(i)) - Math.min(min2, spatial2.min(i));
        }
        return n2 - n;
    }
    
    float getCombinedArea(final Spatial spatial, final Spatial spatial2) {
        if (spatial.isNull()) {
            return this.getArea(spatial2);
        }
        if (spatial2.isNull()) {
            return this.getArea(spatial);
        }
        float n = 1.0f;
        for (int i = 0; i < this.dimensions; ++i) {
            n *= Math.max(spatial.max(i), spatial2.max(i)) - Math.min(spatial.min(i), spatial2.min(i));
        }
        return n;
    }
    
    private float getArea(final Spatial spatial) {
        if (spatial.isNull()) {
            return 0.0f;
        }
        float n = 1.0f;
        for (int i = 0; i < this.dimensions; ++i) {
            n *= spatial.max(i) - spatial.min(i);
        }
        return n;
    }
    
    public boolean contains(final Spatial spatial, final Spatial spatial2) {
        if (spatial.isNull() || spatial2.isNull()) {
            return false;
        }
        for (int i = 0; i < this.dimensions; ++i) {
            if (spatial.min(i) > spatial2.min(i) || spatial.max(i) < spatial2.max(i)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean isInside(final Spatial spatial, final Spatial spatial2) {
        if (spatial.isNull() || spatial2.isNull()) {
            return false;
        }
        for (int i = 0; i < this.dimensions; ++i) {
            if (spatial.min(i) <= spatial2.min(i) || spatial.max(i) >= spatial2.max(i)) {
                return false;
            }
        }
        return true;
    }
    
    Spatial createBoundingBox(final Spatial spatial) {
        if (spatial.isNull()) {
            return spatial;
        }
        return spatial.clone(0L);
    }
    
    public int[] getExtremes(final ArrayList<Spatial> list) {
        final ArrayList<Spatial> notNull = getNotNull(list);
        if (notNull.isEmpty()) {
            return null;
        }
        final Spatial boundingBox = this.createBoundingBox(notNull.get(0));
        final Spatial boundingBox2 = this.createBoundingBox(boundingBox);
        for (int i = 0; i < this.dimensions; ++i) {
            final float min = boundingBox2.min(i);
            boundingBox2.setMin(i, boundingBox2.max(i));
            boundingBox2.setMax(i, min);
        }
        for (final Spatial spatial : notNull) {
            this.increaseBounds(boundingBox, spatial);
            this.increaseMaxInnerBounds(boundingBox2, spatial);
        }
        double n = 0.0;
        int n2 = 0;
        for (int j = 0; j < this.dimensions; ++j) {
            final float n3 = boundingBox2.max(j) - boundingBox2.min(j);
            if (n3 >= 0.0f) {
                final float n4 = n3 / (boundingBox.max(j) - boundingBox.min(j));
                if (n4 > n) {
                    n = n4;
                    n2 = j;
                }
            }
        }
        if (n <= 0.0) {
            return null;
        }
        final float min2 = boundingBox2.min(n2);
        final float max = boundingBox2.max(n2);
        int n5 = -1;
        int n6 = -1;
        for (int index = 0; index < notNull.size() && (n5 < 0 || n6 < 0); ++index) {
            final Spatial spatial2 = notNull.get(index);
            if (n5 < 0 && spatial2.max(n2) == min2) {
                n5 = index;
            }
            else if (n6 < 0 && spatial2.min(n2) == max) {
                n6 = index;
            }
        }
        return new int[] { n5, n6 };
    }
    
    private static ArrayList<Spatial> getNotNull(final ArrayList<Spatial> list) {
        boolean b = false;
        final Iterator<Spatial> iterator = list.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().isNull()) {
                b = true;
                break;
            }
        }
        if (!b) {
            return list;
        }
        final ArrayList<Spatial> list2 = new ArrayList<Spatial>();
        for (final Spatial e : list) {
            if (!e.isNull()) {
                list2.add(e);
            }
        }
        return list2;
    }
    
    private void increaseMaxInnerBounds(final Spatial spatial, final Spatial spatial2) {
        for (int i = 0; i < this.dimensions; ++i) {
            spatial.setMin(i, Math.min(spatial.min(i), spatial2.max(i)));
            spatial.setMax(i, Math.max(spatial.max(i), spatial2.min(i)));
        }
    }
}
