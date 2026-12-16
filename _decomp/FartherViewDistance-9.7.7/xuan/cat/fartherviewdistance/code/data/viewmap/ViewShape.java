// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.data.viewmap;

public enum ViewShape
{
    SQUARE((aX, aZ, bX, bZ, viewDistance) -> {
        final int minX = bX - viewDistance;
        final int minZ = bZ - viewDistance;
        final int maxX = bX + viewDistance;
        final int maxZ = bZ + viewDistance;
        return aX >= minX && aZ >= minZ && aX <= maxX && aZ <= maxZ;
    }), 
    ROUND((aX, aZ, bX, bZ, viewDistance) -> {
        final int viewDiameter = viewDistance * viewDistance + viewDistance;
        final int distanceX = aX - bX;
        final int distanceZ = aZ - bZ;
        final int distance = distanceX * distanceX + distanceZ * distanceZ;
        return distance <= viewDiameter;
    }, (aX, aZ, bX, bZ, viewDistance) -> {
        final JudgeInside inside = (_aX, _aZ, _bX, _bZ, viewDiameter) -> {
            final int distanceX2 = _aX - _bX;
            final int distanceZ2 = _aZ - _bZ;
            final int distance2 = distanceX2 * distanceX2 + distanceZ2 * distanceZ2;
            return distance2 <= viewDiameter;
        };
        final int viewDiameter2 = viewDistance * viewDistance + viewDistance;
        return inside.test(aX, aZ, bX, bZ, viewDiameter2) && inside.test(aX + 1, aZ, bX, bZ, viewDiameter2) && inside.test(aX - 1, aZ, bX, bZ, viewDiameter2) && inside.test(aX, aZ + 1, bX, bZ, viewDiameter2) && inside.test(aX, aZ - 1, bX, bZ, viewDiameter2);
    });
    
    private final JudgeInside judgeInside;
    private final JudgeInside judgeInsideEdge;
    
    private ViewShape(final JudgeInside judgeInside) {
        this(judgeInside, judgeInside);
    }
    
    private ViewShape(final JudgeInside judgeInside, final JudgeInside judgeInsideEdge) {
        this.judgeInside = judgeInside;
        this.judgeInsideEdge = judgeInsideEdge;
    }
    
    public boolean isInside(final int aX, final int aZ, final int bX, final int bZ, final int viewDistance) {
        return this.judgeInside.test(aX, aZ, bX, bZ, viewDistance);
    }
    
    public boolean isInsideEdge(final int aX, final int aZ, final int bX, final int bZ, final int viewDistance) {
        return this.judgeInsideEdge.test(aX, aZ, bX, bZ, viewDistance);
    }
    
    interface JudgeInside
    {
        boolean test(final int p0, final int p1, final int p2, final int p3, final int p4);
    }
}
