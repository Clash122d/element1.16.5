// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc;

import org.apache.xmlgraphics.ps.dsc.events.DSCCommentEndOfFile;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentTitle;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentDocumentSuppliedResources;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentDocumentNeededResources;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentLanguageLevel;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentPageHiResBoundingBox;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentPageBoundingBox;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentHiResBoundingBox;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentBoundingBox;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentPages;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentPage;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentBeginDocument;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentPageResources;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentIncludeResource;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentBeginResource;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentEndComments;
import java.util.HashMap;
import java.lang.reflect.InvocationTargetException;
import org.apache.xmlgraphics.ps.dsc.events.DSCComment;
import java.util.Map;

public final class DSCCommentFactory
{
    private static final Map DSC_FACTORIES;
    
    private DSCCommentFactory() {
    }
    
    public static DSCComment createDSCCommentFor(final String name) {
        final Class clazz = DSCCommentFactory.DSC_FACTORIES.get(name);
        if (clazz == null) {
            return null;
        }
        try {
            return clazz.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final InstantiationException e) {
            throw new RuntimeException("Error instantiating instance for '" + name + "': " + e.getMessage());
        }
        catch (final IllegalAccessException e2) {
            throw new RuntimeException("Illegal Access error while instantiating instance for '" + name + "': " + e2.getMessage());
        }
        catch (final NoSuchMethodException e3) {
            throw new RuntimeException(e3);
        }
        catch (final InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }
    
    static {
        (DSC_FACTORIES = new HashMap()).put("EndComments", DSCCommentEndComments.class);
        DSCCommentFactory.DSC_FACTORIES.put("BeginResource", DSCCommentBeginResource.class);
        DSCCommentFactory.DSC_FACTORIES.put("IncludeResource", DSCCommentIncludeResource.class);
        DSCCommentFactory.DSC_FACTORIES.put("PageResources", DSCCommentPageResources.class);
        DSCCommentFactory.DSC_FACTORIES.put("BeginDocument", DSCCommentBeginDocument.class);
        DSCCommentFactory.DSC_FACTORIES.put("Page", DSCCommentPage.class);
        DSCCommentFactory.DSC_FACTORIES.put("Pages", DSCCommentPages.class);
        DSCCommentFactory.DSC_FACTORIES.put("BoundingBox", DSCCommentBoundingBox.class);
        DSCCommentFactory.DSC_FACTORIES.put("HiResBoundingBox", DSCCommentHiResBoundingBox.class);
        DSCCommentFactory.DSC_FACTORIES.put("PageBoundingBox", DSCCommentPageBoundingBox.class);
        DSCCommentFactory.DSC_FACTORIES.put("PageHiResBoundingBox", DSCCommentPageHiResBoundingBox.class);
        DSCCommentFactory.DSC_FACTORIES.put("LanguageLevel", DSCCommentLanguageLevel.class);
        DSCCommentFactory.DSC_FACTORIES.put("DocumentNeededResources", DSCCommentDocumentNeededResources.class);
        DSCCommentFactory.DSC_FACTORIES.put("DocumentSuppliedResources", DSCCommentDocumentSuppliedResources.class);
        DSCCommentFactory.DSC_FACTORIES.put("Title", DSCCommentTitle.class);
        DSCCommentFactory.DSC_FACTORIES.put("EOF", DSCCommentEndOfFile.class);
    }
}
