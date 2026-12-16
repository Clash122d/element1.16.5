// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import javax.imageio.stream.ImageInputStream;
import org.apache.pdfbox.cos.COSDictionary;
import java.awt.geom.Point2D;
import java.io.EOFException;
import java.io.InputStream;
import javax.imageio.stream.MemoryCacheImageInputStream;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.common.PDRange;
import java.util.Collections;
import org.apache.pdfbox.cos.COSStream;
import java.util.List;
import java.io.IOException;
import java.awt.Rectangle;
import org.apache.pdfbox.util.Matrix;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

class Type5ShadingContext extends GouraudShadingContext
{
    private static final Log LOG;
    
    Type5ShadingContext(final PDShadingType5 shading, final ColorModel cm, final AffineTransform xform, final Matrix matrix, final Rectangle deviceBounds) throws IOException {
        super(shading, cm, xform, matrix);
        Type5ShadingContext.LOG.debug("Type5ShadingContext");
        this.setTriangleList(this.collectTriangles(shading, xform, matrix));
        this.createPixelTable(deviceBounds);
    }
    
    private List<ShadedTriangle> collectTriangles(final PDShadingType5 latticeTriangleShadingType, final AffineTransform xform, final Matrix matrix) throws IOException {
        final COSDictionary dict = latticeTriangleShadingType.getCOSObject();
        if (!(dict instanceof COSStream)) {
            return Collections.emptyList();
        }
        final PDRange rangeX = latticeTriangleShadingType.getDecodeForParameter(0);
        final PDRange rangeY = latticeTriangleShadingType.getDecodeForParameter(1);
        if (Float.compare(rangeX.getMin(), rangeX.getMax()) == 0 || Float.compare(rangeY.getMin(), rangeY.getMax()) == 0) {
            return Collections.emptyList();
        }
        final int numPerRow = latticeTriangleShadingType.getVerticesPerRow();
        final PDRange[] colRange = new PDRange[this.numberOfColorComponents];
        for (int i = 0; i < this.numberOfColorComponents; ++i) {
            colRange[i] = latticeTriangleShadingType.getDecodeForParameter(2 + i);
        }
        final List<Vertex> vlist = new ArrayList<Vertex>();
        final long maxSrcCoord = (long)Math.pow(2.0, this.bitsPerCoordinate) - 1L;
        final long maxSrcColor = (long)Math.pow(2.0, this.bitsPerColorComponent) - 1L;
        final COSStream cosStream = (COSStream)dict;
        final ImageInputStream mciis = new MemoryCacheImageInputStream(cosStream.createInputStream());
        try {
            boolean eof = false;
            while (!eof) {
                try {
                    final Vertex p = this.readVertex(mciis, maxSrcCoord, maxSrcColor, rangeX, rangeY, colRange, matrix, xform);
                    vlist.add(p);
                }
                catch (final EOFException ex) {
                    eof = true;
                }
            }
        }
        finally {
            mciis.close();
        }
        final int rowNum = vlist.size() / numPerRow;
        final Vertex[][] latticeArray = new Vertex[rowNum][numPerRow];
        final List<ShadedTriangle> list = new ArrayList<ShadedTriangle>();
        if (rowNum < 2) {
            return list;
        }
        for (int j = 0; j < rowNum; ++j) {
            for (int k = 0; k < numPerRow; ++k) {
                latticeArray[j][k] = vlist.get(j * numPerRow + k);
            }
        }
        for (int j = 0; j < rowNum - 1; ++j) {
            for (int k = 0; k < numPerRow - 1; ++k) {
                Point2D[] ps = { latticeArray[j][k].point, latticeArray[j][k + 1].point, latticeArray[j + 1][k].point };
                float[][] cs = { latticeArray[j][k].color, latticeArray[j][k + 1].color, latticeArray[j + 1][k].color };
                list.add(new ShadedTriangle(ps, cs));
                ps = new Point2D[] { latticeArray[j][k + 1].point, latticeArray[j + 1][k].point, latticeArray[j + 1][k + 1].point };
                cs = new float[][] { latticeArray[j][k + 1].color, latticeArray[j + 1][k].color, latticeArray[j + 1][k + 1].color };
                list.add(new ShadedTriangle(ps, cs));
            }
        }
        return list;
    }
    
    static {
        LOG = LogFactory.getLog(Type5ShadingContext.class);
    }
}
