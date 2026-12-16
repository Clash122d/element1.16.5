// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xdgf.usermodel.section;

import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.poi.xdgf.usermodel.section.geometry.SplineStart;
import org.apache.poi.xdgf.usermodel.section.geometry.SplineKnot;
import org.apache.poi.xdgf.usermodel.section.geometry.RelQuadBezTo;
import org.apache.poi.xdgf.usermodel.section.geometry.RelMoveTo;
import org.apache.poi.xdgf.usermodel.section.geometry.RelLineTo;
import org.apache.poi.xdgf.usermodel.section.geometry.RelEllipticalArcTo;
import org.apache.poi.xdgf.usermodel.section.geometry.RelCubBezTo;
import org.apache.poi.xdgf.usermodel.section.geometry.PolyLineTo;
import org.apache.poi.xdgf.usermodel.section.geometry.NURBSTo;
import org.apache.poi.xdgf.usermodel.section.geometry.MoveTo;
import org.apache.poi.xdgf.usermodel.section.geometry.LineTo;
import org.apache.poi.xdgf.usermodel.section.geometry.InfiniteLine;
import org.apache.poi.xdgf.usermodel.section.geometry.EllipticalArcTo;
import org.apache.poi.xdgf.usermodel.section.geometry.Ellipse;
import org.apache.poi.xdgf.usermodel.section.geometry.ArcTo;
import org.apache.poi.ooxml.POIXMLException;
import java.util.Map;
import org.apache.poi.xdgf.usermodel.section.geometry.GeometryRow;
import com.microsoft.schemas.office.visio.x2012.main.RowType;
import java.util.function.Function;
import org.apache.poi.util.Internal;

@Internal
enum GeometryRowTypes
{
    ARC_TO("ArcTo", (Function<RowType, ? extends GeometryRow>)ArcTo::new), 
    ELLIPSE("Ellipse", (Function<RowType, ? extends GeometryRow>)Ellipse::new), 
    ELLIPTICAL_ARC_TO("EllipticalArcTo", (Function<RowType, ? extends GeometryRow>)EllipticalArcTo::new), 
    INFINITE_LINE("InfiniteLine", (Function<RowType, ? extends GeometryRow>)InfiniteLine::new), 
    LINE_TO("LineTo", (Function<RowType, ? extends GeometryRow>)LineTo::new), 
    MOVE_TO("MoveTo", (Function<RowType, ? extends GeometryRow>)MoveTo::new), 
    NURBS_TO("NURBSTo", (Function<RowType, ? extends GeometryRow>)NURBSTo::new), 
    POLYLINE_TO("PolylineTo", (Function<RowType, ? extends GeometryRow>)PolyLineTo::new), 
    REL_CUB_BEZ_TO("RelCubBezTo", (Function<RowType, ? extends GeometryRow>)RelCubBezTo::new), 
    REL_ELLIPTICAL_ARC_TO("RelEllipticalArcTo", (Function<RowType, ? extends GeometryRow>)RelEllipticalArcTo::new), 
    REL_LINE_TO("RelLineTo", (Function<RowType, ? extends GeometryRow>)RelLineTo::new), 
    REL_MOVE_TO("RelMoveTo", (Function<RowType, ? extends GeometryRow>)RelMoveTo::new), 
    REL_QUAD_BEZ_TO("RelQuadBezTo", (Function<RowType, ? extends GeometryRow>)RelQuadBezTo::new), 
    SPLINE_KNOT("SplineKnot", (Function<RowType, ? extends GeometryRow>)SplineKnot::new), 
    SPLINE_START("SplineStart", (Function<RowType, ? extends GeometryRow>)SplineStart::new);
    
    private final String rowType;
    private final Function<RowType, ? extends GeometryRow> constructor;
    private static final Map<String, GeometryRowTypes> LOOKUP;
    
    private GeometryRowTypes(final String rowType, final Function<RowType, ? extends GeometryRow> constructor) {
        this.rowType = rowType;
        this.constructor = constructor;
    }
    
    public String getRowType() {
        return this.rowType;
    }
    
    public static GeometryRow load(final RowType row) {
        final String name = row.getT();
        final GeometryRowTypes l = GeometryRowTypes.LOOKUP.get(name);
        if (l == null) {
            final String typeName = row.schemaType().getName().getLocalPart();
            throw new POIXMLException("Invalid '" + typeName + "' name '" + name + "'");
        }
        return (GeometryRow)l.constructor.apply(row);
    }
    
    static {
        LOOKUP = Stream.of(values()).collect(Collectors.toMap((Function<? super GeometryRowTypes, ? extends String>)GeometryRowTypes::getRowType, (Function<? super GeometryRowTypes, ? extends GeometryRowTypes>)Function.identity()));
    }
}
