// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.args.SortingOrder;
import me.yic.xc_libs.redis.jedis.args.GeoUnit;
import me.yic.xc_libs.redis.jedis.GeoCoordinate;

public class GeoSearchParam implements IParams
{
    private boolean fromMember;
    private boolean fromLonLat;
    private String member;
    private GeoCoordinate coord;
    private boolean byRadius;
    private boolean byBox;
    private double radius;
    private double width;
    private double height;
    private GeoUnit unit;
    private boolean withCoord;
    private boolean withDist;
    private boolean withHash;
    private Integer count;
    private boolean any;
    private SortingOrder sortingOrder;
    
    public GeoSearchParam() {
        this.fromMember = false;
        this.fromLonLat = false;
        this.byRadius = false;
        this.byBox = false;
        this.withCoord = false;
        this.withDist = false;
        this.withHash = false;
        this.count = null;
        this.any = false;
        this.sortingOrder = null;
    }
    
    public static GeoSearchParam geoSearchParam() {
        return new GeoSearchParam();
    }
    
    public GeoSearchParam fromMember(final String member) {
        this.fromMember = true;
        this.member = member;
        return this;
    }
    
    public GeoSearchParam fromLonLat(final double longitude, final double latitude) {
        this.fromLonLat = true;
        this.coord = new GeoCoordinate(longitude, latitude);
        return this;
    }
    
    public GeoSearchParam fromLonLat(final GeoCoordinate coord) {
        this.fromLonLat = true;
        this.coord = coord;
        return this;
    }
    
    public GeoSearchParam byRadius(final double radius, final GeoUnit unit) {
        this.byRadius = true;
        this.radius = radius;
        this.unit = unit;
        return this;
    }
    
    public GeoSearchParam byBox(final double width, final double height, final GeoUnit unit) {
        this.byBox = true;
        this.width = width;
        this.height = height;
        this.unit = unit;
        return this;
    }
    
    public GeoSearchParam withCoord() {
        this.withCoord = true;
        return this;
    }
    
    public GeoSearchParam withDist() {
        this.withDist = true;
        return this;
    }
    
    public GeoSearchParam withHash() {
        this.withHash = true;
        return this;
    }
    
    public GeoSearchParam asc() {
        return this.sortingOrder(SortingOrder.ASC);
    }
    
    public GeoSearchParam desc() {
        return this.sortingOrder(SortingOrder.DESC);
    }
    
    public GeoSearchParam sortingOrder(final SortingOrder order) {
        this.sortingOrder = order;
        return this;
    }
    
    public GeoSearchParam count(final int count) {
        return this.count(count, false);
    }
    
    public GeoSearchParam count(final int count, final boolean any) {
        if (count > 0) {
            this.count = count;
            if (any) {
                this.any = true;
            }
        }
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.fromMember) {
            args.add(Protocol.Keyword.FROMMEMBER);
            args.add(this.member);
        }
        else if (this.fromLonLat) {
            args.add(Protocol.Keyword.FROMLONLAT);
            args.add(this.coord.getLongitude());
            args.add(this.coord.getLatitude());
        }
        if (this.byRadius) {
            args.add(Protocol.Keyword.BYRADIUS);
            args.add(this.radius);
        }
        else if (this.byBox) {
            args.add(Protocol.Keyword.BYBOX);
            args.add(this.width);
            args.add(this.height);
        }
        args.add(this.unit);
        if (this.withCoord) {
            args.add(Protocol.Keyword.WITHCOORD);
        }
        if (this.withDist) {
            args.add(Protocol.Keyword.WITHDIST);
        }
        if (this.withHash) {
            args.add(Protocol.Keyword.WITHHASH);
        }
        if (this.count != null) {
            args.add(Protocol.Keyword.COUNT).add(this.count);
            if (this.any) {
                args.add(Protocol.Keyword.ANY);
            }
        }
        if (this.sortingOrder != null) {
            args.add(this.sortingOrder);
        }
    }
}
