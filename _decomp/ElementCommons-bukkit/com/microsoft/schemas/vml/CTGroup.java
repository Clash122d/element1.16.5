// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STColorType;
import com.microsoft.schemas.office.office.STInsetMode;
import com.microsoft.schemas.office.office.STDiagramLayout;
import com.microsoft.schemas.office.office.STHrAlign;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlInteger;
import java.math.BigInteger;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import com.microsoft.schemas.office.office.CTDiagram;
import com.microsoft.schemas.office.powerpoint.CTRel;
import com.microsoft.schemas.office.excel.CTClientData;
import com.microsoft.schemas.office.word.CTBorder;
import com.microsoft.schemas.office.word.CTAnchorLock;
import com.microsoft.schemas.office.word.CTWrap;
import com.microsoft.schemas.office.office.CTSignatureLine;
import com.microsoft.schemas.office.office.CTClipPath;
import com.microsoft.schemas.office.office.CTLock;
import com.microsoft.schemas.office.office.CTCallout;
import com.microsoft.schemas.office.office.CTExtrusion;
import com.microsoft.schemas.office.office.CTSkew;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTGroup extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgroup2b13type");
    
    List<CTPath> getPathList();
    
    CTPath[] getPathArray();
    
    CTPath getPathArray(final int p0);
    
    int sizeOfPathArray();
    
    void setPathArray(final CTPath[] p0);
    
    void setPathArray(final int p0, final CTPath p1);
    
    CTPath insertNewPath(final int p0);
    
    CTPath addNewPath();
    
    void removePath(final int p0);
    
    List<CTFormulas> getFormulasList();
    
    CTFormulas[] getFormulasArray();
    
    CTFormulas getFormulasArray(final int p0);
    
    int sizeOfFormulasArray();
    
    void setFormulasArray(final CTFormulas[] p0);
    
    void setFormulasArray(final int p0, final CTFormulas p1);
    
    CTFormulas insertNewFormulas(final int p0);
    
    CTFormulas addNewFormulas();
    
    void removeFormulas(final int p0);
    
    List<CTHandles> getHandlesList();
    
    CTHandles[] getHandlesArray();
    
    CTHandles getHandlesArray(final int p0);
    
    int sizeOfHandlesArray();
    
    void setHandlesArray(final CTHandles[] p0);
    
    void setHandlesArray(final int p0, final CTHandles p1);
    
    CTHandles insertNewHandles(final int p0);
    
    CTHandles addNewHandles();
    
    void removeHandles(final int p0);
    
    List<CTFill> getFillList();
    
    CTFill[] getFillArray();
    
    CTFill getFillArray(final int p0);
    
    int sizeOfFillArray();
    
    void setFillArray(final CTFill[] p0);
    
    void setFillArray(final int p0, final CTFill p1);
    
    CTFill insertNewFill(final int p0);
    
    CTFill addNewFill();
    
    void removeFill(final int p0);
    
    List<CTStroke> getStrokeList();
    
    CTStroke[] getStrokeArray();
    
    CTStroke getStrokeArray(final int p0);
    
    int sizeOfStrokeArray();
    
    void setStrokeArray(final CTStroke[] p0);
    
    void setStrokeArray(final int p0, final CTStroke p1);
    
    CTStroke insertNewStroke(final int p0);
    
    CTStroke addNewStroke();
    
    void removeStroke(final int p0);
    
    List<CTShadow> getShadowList();
    
    CTShadow[] getShadowArray();
    
    CTShadow getShadowArray(final int p0);
    
    int sizeOfShadowArray();
    
    void setShadowArray(final CTShadow[] p0);
    
    void setShadowArray(final int p0, final CTShadow p1);
    
    CTShadow insertNewShadow(final int p0);
    
    CTShadow addNewShadow();
    
    void removeShadow(final int p0);
    
    List<CTTextbox> getTextboxList();
    
    CTTextbox[] getTextboxArray();
    
    CTTextbox getTextboxArray(final int p0);
    
    int sizeOfTextboxArray();
    
    void setTextboxArray(final CTTextbox[] p0);
    
    void setTextboxArray(final int p0, final CTTextbox p1);
    
    CTTextbox insertNewTextbox(final int p0);
    
    CTTextbox addNewTextbox();
    
    void removeTextbox(final int p0);
    
    List<CTTextPath> getTextpathList();
    
    CTTextPath[] getTextpathArray();
    
    CTTextPath getTextpathArray(final int p0);
    
    int sizeOfTextpathArray();
    
    void setTextpathArray(final CTTextPath[] p0);
    
    void setTextpathArray(final int p0, final CTTextPath p1);
    
    CTTextPath insertNewTextpath(final int p0);
    
    CTTextPath addNewTextpath();
    
    void removeTextpath(final int p0);
    
    List<CTImageData> getImagedataList();
    
    CTImageData[] getImagedataArray();
    
    CTImageData getImagedataArray(final int p0);
    
    int sizeOfImagedataArray();
    
    void setImagedataArray(final CTImageData[] p0);
    
    void setImagedataArray(final int p0, final CTImageData p1);
    
    CTImageData insertNewImagedata(final int p0);
    
    CTImageData addNewImagedata();
    
    void removeImagedata(final int p0);
    
    List<CTSkew> getSkewList();
    
    CTSkew[] getSkewArray();
    
    CTSkew getSkewArray(final int p0);
    
    int sizeOfSkewArray();
    
    void setSkewArray(final CTSkew[] p0);
    
    void setSkewArray(final int p0, final CTSkew p1);
    
    CTSkew insertNewSkew(final int p0);
    
    CTSkew addNewSkew();
    
    void removeSkew(final int p0);
    
    List<CTExtrusion> getExtrusionList();
    
    CTExtrusion[] getExtrusionArray();
    
    CTExtrusion getExtrusionArray(final int p0);
    
    int sizeOfExtrusionArray();
    
    void setExtrusionArray(final CTExtrusion[] p0);
    
    void setExtrusionArray(final int p0, final CTExtrusion p1);
    
    CTExtrusion insertNewExtrusion(final int p0);
    
    CTExtrusion addNewExtrusion();
    
    void removeExtrusion(final int p0);
    
    List<CTCallout> getCalloutList();
    
    CTCallout[] getCalloutArray();
    
    CTCallout getCalloutArray(final int p0);
    
    int sizeOfCalloutArray();
    
    void setCalloutArray(final CTCallout[] p0);
    
    void setCalloutArray(final int p0, final CTCallout p1);
    
    CTCallout insertNewCallout(final int p0);
    
    CTCallout addNewCallout();
    
    void removeCallout(final int p0);
    
    List<CTLock> getLockList();
    
    CTLock[] getLockArray();
    
    CTLock getLockArray(final int p0);
    
    int sizeOfLockArray();
    
    void setLockArray(final CTLock[] p0);
    
    void setLockArray(final int p0, final CTLock p1);
    
    CTLock insertNewLock(final int p0);
    
    CTLock addNewLock();
    
    void removeLock(final int p0);
    
    List<CTClipPath> getClippathList();
    
    CTClipPath[] getClippathArray();
    
    CTClipPath getClippathArray(final int p0);
    
    int sizeOfClippathArray();
    
    void setClippathArray(final CTClipPath[] p0);
    
    void setClippathArray(final int p0, final CTClipPath p1);
    
    CTClipPath insertNewClippath(final int p0);
    
    CTClipPath addNewClippath();
    
    void removeClippath(final int p0);
    
    List<CTSignatureLine> getSignaturelineList();
    
    CTSignatureLine[] getSignaturelineArray();
    
    CTSignatureLine getSignaturelineArray(final int p0);
    
    int sizeOfSignaturelineArray();
    
    void setSignaturelineArray(final CTSignatureLine[] p0);
    
    void setSignaturelineArray(final int p0, final CTSignatureLine p1);
    
    CTSignatureLine insertNewSignatureline(final int p0);
    
    CTSignatureLine addNewSignatureline();
    
    void removeSignatureline(final int p0);
    
    List<CTWrap> getWrapList();
    
    CTWrap[] getWrapArray();
    
    CTWrap getWrapArray(final int p0);
    
    int sizeOfWrapArray();
    
    void setWrapArray(final CTWrap[] p0);
    
    void setWrapArray(final int p0, final CTWrap p1);
    
    CTWrap insertNewWrap(final int p0);
    
    CTWrap addNewWrap();
    
    void removeWrap(final int p0);
    
    List<CTAnchorLock> getAnchorlockList();
    
    CTAnchorLock[] getAnchorlockArray();
    
    CTAnchorLock getAnchorlockArray(final int p0);
    
    int sizeOfAnchorlockArray();
    
    void setAnchorlockArray(final CTAnchorLock[] p0);
    
    void setAnchorlockArray(final int p0, final CTAnchorLock p1);
    
    CTAnchorLock insertNewAnchorlock(final int p0);
    
    CTAnchorLock addNewAnchorlock();
    
    void removeAnchorlock(final int p0);
    
    List<CTBorder> getBordertopList();
    
    CTBorder[] getBordertopArray();
    
    CTBorder getBordertopArray(final int p0);
    
    int sizeOfBordertopArray();
    
    void setBordertopArray(final CTBorder[] p0);
    
    void setBordertopArray(final int p0, final CTBorder p1);
    
    CTBorder insertNewBordertop(final int p0);
    
    CTBorder addNewBordertop();
    
    void removeBordertop(final int p0);
    
    List<CTBorder> getBorderbottomList();
    
    CTBorder[] getBorderbottomArray();
    
    CTBorder getBorderbottomArray(final int p0);
    
    int sizeOfBorderbottomArray();
    
    void setBorderbottomArray(final CTBorder[] p0);
    
    void setBorderbottomArray(final int p0, final CTBorder p1);
    
    CTBorder insertNewBorderbottom(final int p0);
    
    CTBorder addNewBorderbottom();
    
    void removeBorderbottom(final int p0);
    
    List<CTBorder> getBorderleftList();
    
    CTBorder[] getBorderleftArray();
    
    CTBorder getBorderleftArray(final int p0);
    
    int sizeOfBorderleftArray();
    
    void setBorderleftArray(final CTBorder[] p0);
    
    void setBorderleftArray(final int p0, final CTBorder p1);
    
    CTBorder insertNewBorderleft(final int p0);
    
    CTBorder addNewBorderleft();
    
    void removeBorderleft(final int p0);
    
    List<CTBorder> getBorderrightList();
    
    CTBorder[] getBorderrightArray();
    
    CTBorder getBorderrightArray(final int p0);
    
    int sizeOfBorderrightArray();
    
    void setBorderrightArray(final CTBorder[] p0);
    
    void setBorderrightArray(final int p0, final CTBorder p1);
    
    CTBorder insertNewBorderright(final int p0);
    
    CTBorder addNewBorderright();
    
    void removeBorderright(final int p0);
    
    List<CTClientData> getClientDataList();
    
    CTClientData[] getClientDataArray();
    
    CTClientData getClientDataArray(final int p0);
    
    int sizeOfClientDataArray();
    
    void setClientDataArray(final CTClientData[] p0);
    
    void setClientDataArray(final int p0, final CTClientData p1);
    
    CTClientData insertNewClientData(final int p0);
    
    CTClientData addNewClientData();
    
    void removeClientData(final int p0);
    
    List<CTRel> getTextdataList();
    
    CTRel[] getTextdataArray();
    
    CTRel getTextdataArray(final int p0);
    
    int sizeOfTextdataArray();
    
    void setTextdataArray(final CTRel[] p0);
    
    void setTextdataArray(final int p0, final CTRel p1);
    
    CTRel insertNewTextdata(final int p0);
    
    CTRel addNewTextdata();
    
    void removeTextdata(final int p0);
    
    List<CTGroup> getGroupList();
    
    CTGroup[] getGroupArray();
    
    CTGroup getGroupArray(final int p0);
    
    int sizeOfGroupArray();
    
    void setGroupArray(final CTGroup[] p0);
    
    void setGroupArray(final int p0, final CTGroup p1);
    
    CTGroup insertNewGroup(final int p0);
    
    CTGroup addNewGroup();
    
    void removeGroup(final int p0);
    
    List<CTShape> getShapeList();
    
    CTShape[] getShapeArray();
    
    CTShape getShapeArray(final int p0);
    
    int sizeOfShapeArray();
    
    void setShapeArray(final CTShape[] p0);
    
    void setShapeArray(final int p0, final CTShape p1);
    
    CTShape insertNewShape(final int p0);
    
    CTShape addNewShape();
    
    void removeShape(final int p0);
    
    List<CTShapetype> getShapetypeList();
    
    CTShapetype[] getShapetypeArray();
    
    CTShapetype getShapetypeArray(final int p0);
    
    int sizeOfShapetypeArray();
    
    void setShapetypeArray(final CTShapetype[] p0);
    
    void setShapetypeArray(final int p0, final CTShapetype p1);
    
    CTShapetype insertNewShapetype(final int p0);
    
    CTShapetype addNewShapetype();
    
    void removeShapetype(final int p0);
    
    List<CTArc> getArcList();
    
    CTArc[] getArcArray();
    
    CTArc getArcArray(final int p0);
    
    int sizeOfArcArray();
    
    void setArcArray(final CTArc[] p0);
    
    void setArcArray(final int p0, final CTArc p1);
    
    CTArc insertNewArc(final int p0);
    
    CTArc addNewArc();
    
    void removeArc(final int p0);
    
    List<CTCurve> getCurveList();
    
    CTCurve[] getCurveArray();
    
    CTCurve getCurveArray(final int p0);
    
    int sizeOfCurveArray();
    
    void setCurveArray(final CTCurve[] p0);
    
    void setCurveArray(final int p0, final CTCurve p1);
    
    CTCurve insertNewCurve(final int p0);
    
    CTCurve addNewCurve();
    
    void removeCurve(final int p0);
    
    List<CTImage> getImageList();
    
    CTImage[] getImageArray();
    
    CTImage getImageArray(final int p0);
    
    int sizeOfImageArray();
    
    void setImageArray(final CTImage[] p0);
    
    void setImageArray(final int p0, final CTImage p1);
    
    CTImage insertNewImage(final int p0);
    
    CTImage addNewImage();
    
    void removeImage(final int p0);
    
    List<CTLine> getLineList();
    
    CTLine[] getLineArray();
    
    CTLine getLineArray(final int p0);
    
    int sizeOfLineArray();
    
    void setLineArray(final CTLine[] p0);
    
    void setLineArray(final int p0, final CTLine p1);
    
    CTLine insertNewLine(final int p0);
    
    CTLine addNewLine();
    
    void removeLine(final int p0);
    
    List<CTOval> getOvalList();
    
    CTOval[] getOvalArray();
    
    CTOval getOvalArray(final int p0);
    
    int sizeOfOvalArray();
    
    void setOvalArray(final CTOval[] p0);
    
    void setOvalArray(final int p0, final CTOval p1);
    
    CTOval insertNewOval(final int p0);
    
    CTOval addNewOval();
    
    void removeOval(final int p0);
    
    List<CTPolyLine> getPolylineList();
    
    CTPolyLine[] getPolylineArray();
    
    CTPolyLine getPolylineArray(final int p0);
    
    int sizeOfPolylineArray();
    
    void setPolylineArray(final CTPolyLine[] p0);
    
    void setPolylineArray(final int p0, final CTPolyLine p1);
    
    CTPolyLine insertNewPolyline(final int p0);
    
    CTPolyLine addNewPolyline();
    
    void removePolyline(final int p0);
    
    List<CTRect> getRectList();
    
    CTRect[] getRectArray();
    
    CTRect getRectArray(final int p0);
    
    int sizeOfRectArray();
    
    void setRectArray(final CTRect[] p0);
    
    void setRectArray(final int p0, final CTRect p1);
    
    CTRect insertNewRect(final int p0);
    
    CTRect addNewRect();
    
    void removeRect(final int p0);
    
    List<CTRoundRect> getRoundrectList();
    
    CTRoundRect[] getRoundrectArray();
    
    CTRoundRect getRoundrectArray(final int p0);
    
    int sizeOfRoundrectArray();
    
    void setRoundrectArray(final CTRoundRect[] p0);
    
    void setRoundrectArray(final int p0, final CTRoundRect p1);
    
    CTRoundRect insertNewRoundrect(final int p0);
    
    CTRoundRect addNewRoundrect();
    
    void removeRoundrect(final int p0);
    
    List<CTDiagram> getDiagramList();
    
    CTDiagram[] getDiagramArray();
    
    CTDiagram getDiagramArray(final int p0);
    
    int sizeOfDiagramArray();
    
    void setDiagramArray(final CTDiagram[] p0);
    
    void setDiagramArray(final int p0, final CTDiagram p1);
    
    CTDiagram insertNewDiagram(final int p0);
    
    CTDiagram addNewDiagram();
    
    void removeDiagram(final int p0);
    
    String getId();
    
    XmlString xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlString p0);
    
    void unsetId();
    
    String getStyle();
    
    XmlString xgetStyle();
    
    boolean isSetStyle();
    
    void setStyle(final String p0);
    
    void xsetStyle(final XmlString p0);
    
    void unsetStyle();
    
    String getHref();
    
    XmlString xgetHref();
    
    boolean isSetHref();
    
    void setHref(final String p0);
    
    void xsetHref(final XmlString p0);
    
    void unsetHref();
    
    String getTarget();
    
    XmlString xgetTarget();
    
    boolean isSetTarget();
    
    void setTarget(final String p0);
    
    void xsetTarget(final XmlString p0);
    
    void unsetTarget();
    
    String getClass1();
    
    XmlString xgetClass1();
    
    boolean isSetClass1();
    
    void setClass1(final String p0);
    
    void xsetClass1(final XmlString p0);
    
    void unsetClass1();
    
    String getTitle();
    
    XmlString xgetTitle();
    
    boolean isSetTitle();
    
    void setTitle(final String p0);
    
    void xsetTitle(final XmlString p0);
    
    void unsetTitle();
    
    String getAlt();
    
    XmlString xgetAlt();
    
    boolean isSetAlt();
    
    void setAlt(final String p0);
    
    void xsetAlt(final XmlString p0);
    
    void unsetAlt();
    
    String getCoordsize();
    
    XmlString xgetCoordsize();
    
    boolean isSetCoordsize();
    
    void setCoordsize(final String p0);
    
    void xsetCoordsize(final XmlString p0);
    
    void unsetCoordsize();
    
    String getCoordorigin();
    
    XmlString xgetCoordorigin();
    
    boolean isSetCoordorigin();
    
    void setCoordorigin(final String p0);
    
    void xsetCoordorigin(final XmlString p0);
    
    void unsetCoordorigin();
    
    String getWrapcoords();
    
    XmlString xgetWrapcoords();
    
    boolean isSetWrapcoords();
    
    void setWrapcoords(final String p0);
    
    void xsetWrapcoords(final XmlString p0);
    
    void unsetWrapcoords();
    
    STTrueFalse.Enum getPrint();
    
    STTrueFalse xgetPrint();
    
    boolean isSetPrint();
    
    void setPrint(final STTrueFalse.Enum p0);
    
    void xsetPrint(final STTrueFalse p0);
    
    void unsetPrint();
    
    String getSpid();
    
    XmlString xgetSpid();
    
    boolean isSetSpid();
    
    void setSpid(final String p0);
    
    void xsetSpid(final XmlString p0);
    
    void unsetSpid();
    
    STTrueFalse.Enum getOned();
    
    STTrueFalse xgetOned();
    
    boolean isSetOned();
    
    void setOned(final STTrueFalse.Enum p0);
    
    void xsetOned(final STTrueFalse p0);
    
    void unsetOned();
    
    BigInteger getRegroupid();
    
    XmlInteger xgetRegroupid();
    
    boolean isSetRegroupid();
    
    void setRegroupid(final BigInteger p0);
    
    void xsetRegroupid(final XmlInteger p0);
    
    void unsetRegroupid();
    
    STTrueFalse.Enum getDoubleclicknotify();
    
    STTrueFalse xgetDoubleclicknotify();
    
    boolean isSetDoubleclicknotify();
    
    void setDoubleclicknotify(final STTrueFalse.Enum p0);
    
    void xsetDoubleclicknotify(final STTrueFalse p0);
    
    void unsetDoubleclicknotify();
    
    STTrueFalse.Enum getButton();
    
    STTrueFalse xgetButton();
    
    boolean isSetButton();
    
    void setButton(final STTrueFalse.Enum p0);
    
    void xsetButton(final STTrueFalse p0);
    
    void unsetButton();
    
    STTrueFalse.Enum getUserhidden();
    
    STTrueFalse xgetUserhidden();
    
    boolean isSetUserhidden();
    
    void setUserhidden(final STTrueFalse.Enum p0);
    
    void xsetUserhidden(final STTrueFalse p0);
    
    void unsetUserhidden();
    
    STTrueFalse.Enum getBullet();
    
    STTrueFalse xgetBullet();
    
    boolean isSetBullet();
    
    void setBullet(final STTrueFalse.Enum p0);
    
    void xsetBullet(final STTrueFalse p0);
    
    void unsetBullet();
    
    STTrueFalse.Enum getHr();
    
    STTrueFalse xgetHr();
    
    boolean isSetHr();
    
    void setHr(final STTrueFalse.Enum p0);
    
    void xsetHr(final STTrueFalse p0);
    
    void unsetHr();
    
    STTrueFalse.Enum getHrstd();
    
    STTrueFalse xgetHrstd();
    
    boolean isSetHrstd();
    
    void setHrstd(final STTrueFalse.Enum p0);
    
    void xsetHrstd(final STTrueFalse p0);
    
    void unsetHrstd();
    
    STTrueFalse.Enum getHrnoshade();
    
    STTrueFalse xgetHrnoshade();
    
    boolean isSetHrnoshade();
    
    void setHrnoshade(final STTrueFalse.Enum p0);
    
    void xsetHrnoshade(final STTrueFalse p0);
    
    void unsetHrnoshade();
    
    float getHrpct();
    
    XmlFloat xgetHrpct();
    
    boolean isSetHrpct();
    
    void setHrpct(final float p0);
    
    void xsetHrpct(final XmlFloat p0);
    
    void unsetHrpct();
    
    STHrAlign.Enum getHralign();
    
    STHrAlign xgetHralign();
    
    boolean isSetHralign();
    
    void setHralign(final STHrAlign.Enum p0);
    
    void xsetHralign(final STHrAlign p0);
    
    void unsetHralign();
    
    STTrueFalse.Enum getAllowincell();
    
    STTrueFalse xgetAllowincell();
    
    boolean isSetAllowincell();
    
    void setAllowincell(final STTrueFalse.Enum p0);
    
    void xsetAllowincell(final STTrueFalse p0);
    
    void unsetAllowincell();
    
    STTrueFalse.Enum getAllowoverlap();
    
    STTrueFalse xgetAllowoverlap();
    
    boolean isSetAllowoverlap();
    
    void setAllowoverlap(final STTrueFalse.Enum p0);
    
    void xsetAllowoverlap(final STTrueFalse p0);
    
    void unsetAllowoverlap();
    
    STTrueFalse.Enum getUserdrawn();
    
    STTrueFalse xgetUserdrawn();
    
    boolean isSetUserdrawn();
    
    void setUserdrawn(final STTrueFalse.Enum p0);
    
    void xsetUserdrawn(final STTrueFalse p0);
    
    void unsetUserdrawn();
    
    String getBordertopcolor();
    
    XmlString xgetBordertopcolor();
    
    boolean isSetBordertopcolor();
    
    void setBordertopcolor(final String p0);
    
    void xsetBordertopcolor(final XmlString p0);
    
    void unsetBordertopcolor();
    
    String getBorderleftcolor();
    
    XmlString xgetBorderleftcolor();
    
    boolean isSetBorderleftcolor();
    
    void setBorderleftcolor(final String p0);
    
    void xsetBorderleftcolor(final XmlString p0);
    
    void unsetBorderleftcolor();
    
    String getBorderbottomcolor();
    
    XmlString xgetBorderbottomcolor();
    
    boolean isSetBorderbottomcolor();
    
    void setBorderbottomcolor(final String p0);
    
    void xsetBorderbottomcolor(final XmlString p0);
    
    void unsetBorderbottomcolor();
    
    String getBorderrightcolor();
    
    XmlString xgetBorderrightcolor();
    
    boolean isSetBorderrightcolor();
    
    void setBorderrightcolor(final String p0);
    
    void xsetBorderrightcolor(final XmlString p0);
    
    void unsetBorderrightcolor();
    
    BigInteger getDgmlayout();
    
    STDiagramLayout xgetDgmlayout();
    
    boolean isSetDgmlayout();
    
    void setDgmlayout(final BigInteger p0);
    
    void xsetDgmlayout(final STDiagramLayout p0);
    
    void unsetDgmlayout();
    
    BigInteger getDgmnodekind();
    
    XmlInteger xgetDgmnodekind();
    
    boolean isSetDgmnodekind();
    
    void setDgmnodekind(final BigInteger p0);
    
    void xsetDgmnodekind(final XmlInteger p0);
    
    void unsetDgmnodekind();
    
    BigInteger getDgmlayoutmru();
    
    STDiagramLayout xgetDgmlayoutmru();
    
    boolean isSetDgmlayoutmru();
    
    void setDgmlayoutmru(final BigInteger p0);
    
    void xsetDgmlayoutmru(final STDiagramLayout p0);
    
    void unsetDgmlayoutmru();
    
    STInsetMode.Enum getInsetmode();
    
    STInsetMode xgetInsetmode();
    
    boolean isSetInsetmode();
    
    void setInsetmode(final STInsetMode.Enum p0);
    
    void xsetInsetmode(final STInsetMode p0);
    
    void unsetInsetmode();
    
    STTrueFalse.Enum getFilled();
    
    STTrueFalse xgetFilled();
    
    boolean isSetFilled();
    
    void setFilled(final STTrueFalse.Enum p0);
    
    void xsetFilled(final STTrueFalse p0);
    
    void unsetFilled();
    
    String getFillcolor();
    
    STColorType xgetFillcolor();
    
    boolean isSetFillcolor();
    
    void setFillcolor(final String p0);
    
    void xsetFillcolor(final STColorType p0);
    
    void unsetFillcolor();
    
    STEditAs.Enum getEditas();
    
    STEditAs xgetEditas();
    
    boolean isSetEditas();
    
    void setEditas(final STEditAs.Enum p0);
    
    void xsetEditas(final STEditAs p0);
    
    void unsetEditas();
    
    String getTableproperties();
    
    XmlString xgetTableproperties();
    
    boolean isSetTableproperties();
    
    void setTableproperties(final String p0);
    
    void xsetTableproperties(final XmlString p0);
    
    void unsetTableproperties();
    
    String getTablelimits();
    
    XmlString xgetTablelimits();
    
    boolean isSetTablelimits();
    
    void setTablelimits(final String p0);
    
    void xsetTablelimits(final XmlString p0);
    
    void unsetTablelimits();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGroup newInstance() {
            return (CTGroup)getTypeLoader().newInstance(CTGroup.type, null);
        }
        
        public static CTGroup newInstance(final XmlOptions options) {
            return (CTGroup)getTypeLoader().newInstance(CTGroup.type, options);
        }
        
        public static CTGroup parse(final String xmlAsString) throws XmlException {
            return (CTGroup)getTypeLoader().parse(xmlAsString, CTGroup.type, null);
        }
        
        public static CTGroup parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGroup)getTypeLoader().parse(xmlAsString, CTGroup.type, options);
        }
        
        public static CTGroup parse(final File file) throws XmlException, IOException {
            return (CTGroup)getTypeLoader().parse(file, CTGroup.type, null);
        }
        
        public static CTGroup parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGroup)getTypeLoader().parse(file, CTGroup.type, options);
        }
        
        public static CTGroup parse(final URL u) throws XmlException, IOException {
            return (CTGroup)getTypeLoader().parse(u, CTGroup.type, null);
        }
        
        public static CTGroup parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGroup)getTypeLoader().parse(u, CTGroup.type, options);
        }
        
        public static CTGroup parse(final InputStream is) throws XmlException, IOException {
            return (CTGroup)getTypeLoader().parse(is, CTGroup.type, null);
        }
        
        public static CTGroup parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGroup)getTypeLoader().parse(is, CTGroup.type, options);
        }
        
        public static CTGroup parse(final Reader r) throws XmlException, IOException {
            return (CTGroup)getTypeLoader().parse(r, CTGroup.type, null);
        }
        
        public static CTGroup parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGroup)getTypeLoader().parse(r, CTGroup.type, options);
        }
        
        public static CTGroup parse(final XMLStreamReader sr) throws XmlException {
            return (CTGroup)getTypeLoader().parse(sr, CTGroup.type, null);
        }
        
        public static CTGroup parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGroup)getTypeLoader().parse(sr, CTGroup.type, options);
        }
        
        public static CTGroup parse(final Node node) throws XmlException {
            return (CTGroup)getTypeLoader().parse(node, CTGroup.type, null);
        }
        
        public static CTGroup parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGroup)getTypeLoader().parse(node, CTGroup.type, options);
        }
        
        private Factory() {
        }
    }
}
