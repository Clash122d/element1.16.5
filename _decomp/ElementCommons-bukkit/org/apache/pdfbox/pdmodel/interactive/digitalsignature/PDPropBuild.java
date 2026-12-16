// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDPropBuild implements COSObjectable
{
    private COSDictionary dictionary;
    
    public PDPropBuild() {
        (this.dictionary = new COSDictionary()).setDirect(true);
    }
    
    public PDPropBuild(final COSDictionary dict) {
        (this.dictionary = dict).setDirect(true);
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public PDPropBuildDataDict getFilter() {
        PDPropBuildDataDict filter = null;
        final COSDictionary filterDic = this.dictionary.getCOSDictionary(COSName.FILTER);
        if (filterDic != null) {
            filter = new PDPropBuildDataDict(filterDic);
        }
        return filter;
    }
    
    public void setPDPropBuildFilter(final PDPropBuildDataDict filter) {
        this.dictionary.setItem(COSName.FILTER, filter);
    }
    
    public PDPropBuildDataDict getPubSec() {
        PDPropBuildDataDict pubSec = null;
        final COSDictionary pubSecDic = this.dictionary.getCOSDictionary(COSName.PUB_SEC);
        if (pubSecDic != null) {
            pubSec = new PDPropBuildDataDict(pubSecDic);
        }
        return pubSec;
    }
    
    public void setPDPropBuildPubSec(final PDPropBuildDataDict pubSec) {
        this.dictionary.setItem(COSName.PUB_SEC, pubSec);
    }
    
    public PDPropBuildDataDict getApp() {
        PDPropBuildDataDict app = null;
        final COSDictionary appDic = this.dictionary.getCOSDictionary(COSName.APP);
        if (appDic != null) {
            app = new PDPropBuildDataDict(appDic);
        }
        return app;
    }
    
    public void setPDPropBuildApp(final PDPropBuildDataDict app) {
        this.dictionary.setItem(COSName.APP, app);
    }
}
