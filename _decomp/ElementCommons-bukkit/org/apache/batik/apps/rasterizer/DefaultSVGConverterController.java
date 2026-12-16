// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.rasterizer;

import java.io.File;
import java.util.List;
import java.util.Map;
import org.apache.batik.transcoder.Transcoder;

public class DefaultSVGConverterController implements SVGConverterController
{
    @Override
    public boolean proceedWithComputedTask(final Transcoder transcoder, final Map hints, final List sources, final List dest) {
        return true;
    }
    
    @Override
    public boolean proceedWithSourceTranscoding(final SVGConverterSource source, final File dest) {
        System.out.println("About to transcoder source of type: " + source.getClass().getName());
        return true;
    }
    
    @Override
    public boolean proceedOnSourceTranscodingFailure(final SVGConverterSource source, final File dest, final String errorCode) {
        return true;
    }
    
    @Override
    public void onSourceTranscodingSuccess(final SVGConverterSource source, final File dest) {
    }
}
