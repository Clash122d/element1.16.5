// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.io.Serializable;

public class Size implements Serializable
{
    public static final long DEFAULT_LENGTH = 255L;
    public static final long LONG_LENGTH = 32600L;
    public static final long DEFAULT_LOB_LENGTH = 1048576L;
    public static final int DEFAULT_PRECISION = 19;
    public static final int DEFAULT_SCALE = 2;
    private Integer precision;
    private Integer scale;
    private Long length;
    private Integer arrayLength;
    private LobMultiplier lobMultiplier;
    
    public Size() {
    }
    
    @Deprecated(forRemoval = true)
    public Size(final Integer precision, final Integer scale, final Long length, final LobMultiplier lobMultiplier) {
        this.precision = precision;
        this.scale = scale;
        this.length = length;
        this.lobMultiplier = lobMultiplier;
    }
    
    @Deprecated(forRemoval = true)
    public Size(final Integer precision, final Integer scale, final Integer length, final LobMultiplier lobMultiplier) {
        this.precision = precision;
        this.scale = scale;
        this.length = ((length == null) ? null : Long.valueOf(length));
        this.lobMultiplier = lobMultiplier;
    }
    
    public Size(final Integer precision, final Integer scale, final Long length) {
        this(precision, scale, length, LobMultiplier.NONE);
    }
    
    public static Size nil() {
        return new Size();
    }
    
    public static Size precision(final int precision) {
        return new Size(precision, -1, -1L, null);
    }
    
    public static Size precision(final int precision, final int scale) {
        return new Size(precision, scale, -1L, null);
    }
    
    public static Size length(final long length) {
        return new Size(-1, -1, length, null);
    }
    
    public static Size length(final long length, final LobMultiplier lobMultiplier) {
        return new Size(-1, -1, length, lobMultiplier);
    }
    
    public Integer getPrecision() {
        return this.precision;
    }
    
    public Integer getScale() {
        return this.scale;
    }
    
    public Long getLength() {
        return this.length;
    }
    
    public Integer getArrayLength() {
        return this.arrayLength;
    }
    
    @Deprecated(forRemoval = true)
    public LobMultiplier getLobMultiplier() {
        return this.lobMultiplier;
    }
    
    public void initialize(final Size size) {
        this.precision = size.precision;
        this.scale = size.scale;
        this.length = size.length;
    }
    
    public Size setPrecision(final Integer precision) {
        this.precision = precision;
        return this;
    }
    
    public Size setScale(final Integer scale) {
        this.scale = scale;
        return this;
    }
    
    public Size setLength(final Long length) {
        this.length = length;
        return this;
    }
    
    public Size setArrayLength(final Integer arrayLength) {
        this.arrayLength = arrayLength;
        return this;
    }
    
    @Deprecated(forRemoval = true)
    public Size setLobMultiplier(final LobMultiplier lobMultiplier) {
        this.lobMultiplier = lobMultiplier;
        return this;
    }
    
    @Deprecated(forRemoval = true)
    public enum LobMultiplier
    {
        NONE(1L), 
        K(LobMultiplier.NONE.factor * 1024L), 
        M(LobMultiplier.K.factor * 1024L), 
        G(LobMultiplier.M.factor * 1024L);
        
        private final long factor;
        
        private LobMultiplier(final long factor) {
            this.factor = factor;
        }
        
        public long getFactor() {
            return this.factor;
        }
    }
}
