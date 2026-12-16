// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import org.apache.poi.hssf.record.chart.SeriesIndexRecord;
import org.apache.poi.hssf.record.chart.PlotGrowthRecord;
import org.apache.poi.hssf.record.chart.DatRecord;
import org.apache.poi.hssf.record.chart.AxisOptionsRecord;
import org.apache.poi.hssf.record.chart.FontBasisRecord;
import org.apache.poi.hssf.record.chart.LinkedDataRecord;
import org.apache.poi.hssf.record.chart.ChartTitleFormatRecord;
import org.apache.poi.hssf.record.chart.NumberFormatIndexRecord;
import org.apache.poi.hssf.record.chart.AxisUsedRecord;
import org.apache.poi.hssf.record.chart.SeriesChartGroupIndexRecord;
import org.apache.poi.hssf.record.chart.SheetPropertiesRecord;
import org.apache.poi.hssf.record.chart.AxisParentRecord;
import org.apache.poi.hssf.record.chart.PlotAreaRecord;
import org.apache.poi.hssf.record.chart.EndRecord;
import org.apache.poi.hssf.record.chart.BeginRecord;
import org.apache.poi.hssf.record.chart.FrameRecord;
import org.apache.poi.hssf.record.chart.ObjectLinkRecord;
import org.apache.poi.hssf.record.chart.FontIndexRecord;
import org.apache.poi.hssf.record.chart.TextRecord;
import org.apache.poi.hssf.record.chart.DefaultDataLabelTextPropertiesRecord;
import org.apache.poi.hssf.record.chart.AxisLineFormatRecord;
import org.apache.poi.hssf.record.chart.CategorySeriesAxisRecord;
import org.apache.poi.hssf.record.chart.ValueRangeRecord;
import org.apache.poi.hssf.record.chart.TickRecord;
import org.apache.poi.hssf.record.chart.AxisRecord;
import org.apache.poi.hssf.record.chart.AreaRecord;
import org.apache.poi.hssf.record.chart.BarRecord;
import org.apache.poi.hssf.record.chart.SeriesListRecord;
import org.apache.poi.hssf.record.chart.LegendRecord;
import org.apache.poi.hssf.record.chart.ChartFormatRecord;
import org.apache.poi.hssf.record.chart.SeriesTextRecord;
import org.apache.poi.hssf.record.chart.SeriesLabelsRecord;
import org.apache.poi.hssf.record.chart.AreaFormatRecord;
import org.apache.poi.hssf.record.chart.LineFormatRecord;
import org.apache.poi.hssf.record.chart.DataFormatRecord;
import org.apache.poi.hssf.record.chart.SeriesRecord;
import org.apache.poi.hssf.record.chart.ChartRecord;
import org.apache.poi.hssf.record.chart.UnitsRecord;
import org.apache.poi.hssf.record.chart.DataLabelExtensionRecord;
import org.apache.poi.hssf.record.chart.CatLabRecord;
import org.apache.poi.hssf.record.chart.ChartEndObjectRecord;
import org.apache.poi.hssf.record.chart.ChartStartObjectRecord;
import org.apache.poi.hssf.record.chart.ChartEndBlockRecord;
import org.apache.poi.hssf.record.chart.ChartStartBlockRecord;
import org.apache.poi.hssf.record.chart.ChartFRTInfoRecord;
import org.apache.poi.hssf.record.pivottable.ExtendedPivotTableViewFieldsRecord;
import org.apache.poi.hssf.record.pivottable.ViewSourceRecord;
import org.apache.poi.hssf.record.pivottable.StreamIDRecord;
import org.apache.poi.hssf.record.pivottable.DataItemRecord;
import org.apache.poi.hssf.record.pivottable.PageItemRecord;
import org.apache.poi.hssf.record.pivottable.ViewFieldsRecord;
import org.apache.poi.hssf.record.pivottable.ViewDefinitionRecord;
import java.util.Map;

public enum HSSFRecordTypes
{
    UNKNOWN(-1, (Class<? extends Record>)UnknownRecord.class, (RecordConstructor<? extends Record>)UnknownRecord::new, false), 
    FORMULA(6, (Class<? extends Record>)FormulaRecord.class, (RecordConstructor<? extends Record>)FormulaRecord::new), 
    EOF(10, (Class<? extends Record>)EOFRecord.class, (RecordConstructor<? extends Record>)EOFRecord::new), 
    CALC_COUNT(12, (Class<? extends Record>)CalcCountRecord.class, (RecordConstructor<? extends Record>)CalcCountRecord::new), 
    CALC_MODE(13, (Class<? extends Record>)CalcModeRecord.class, (RecordConstructor<? extends Record>)CalcModeRecord::new), 
    PRECISION(14, (Class<? extends Record>)PrecisionRecord.class, (RecordConstructor<? extends Record>)PrecisionRecord::new), 
    REF_MODE(15, (Class<? extends Record>)RefModeRecord.class, (RecordConstructor<? extends Record>)RefModeRecord::new), 
    DELTA(16, (Class<? extends Record>)DeltaRecord.class, (RecordConstructor<? extends Record>)DeltaRecord::new), 
    ITERATION(17, (Class<? extends Record>)IterationRecord.class, (RecordConstructor<? extends Record>)IterationRecord::new), 
    PROTECT(18, (Class<? extends Record>)ProtectRecord.class, (RecordConstructor<? extends Record>)ProtectRecord::new), 
    PASSWORD(19, (Class<? extends Record>)PasswordRecord.class, (RecordConstructor<? extends Record>)PasswordRecord::new), 
    HEADER(20, (Class<? extends Record>)HeaderRecord.class, (RecordConstructor<? extends Record>)HeaderRecord::new), 
    FOOTER(21, (Class<? extends Record>)FooterRecord.class, (RecordConstructor<? extends Record>)FooterRecord::new), 
    EXTERN_SHEET(23, (Class<? extends Record>)ExternSheetRecord.class, (RecordConstructor<? extends Record>)ExternSheetRecord::new), 
    NAME(24, (Class<? extends Record>)NameRecord.class, (RecordConstructor<? extends Record>)NameRecord::new), 
    WINDOW_PROTECT(25, (Class<? extends Record>)WindowProtectRecord.class, (RecordConstructor<? extends Record>)WindowProtectRecord::new), 
    VERTICAL_PAGE_BREAK(26, (Class<? extends Record>)VerticalPageBreakRecord.class, (RecordConstructor<? extends Record>)VerticalPageBreakRecord::new), 
    HORIZONTAL_PAGE_BREAK(27, (Class<? extends Record>)HorizontalPageBreakRecord.class, (RecordConstructor<? extends Record>)HorizontalPageBreakRecord::new), 
    NOTE(28, (Class<? extends Record>)NoteRecord.class, (RecordConstructor<? extends Record>)NoteRecord::new), 
    SELECTION(29, (Class<? extends Record>)SelectionRecord.class, (RecordConstructor<? extends Record>)SelectionRecord::new), 
    DATE_WINDOW_1904(34, (Class<? extends Record>)DateWindow1904Record.class, (RecordConstructor<? extends Record>)DateWindow1904Record::new), 
    EXTERNAL_NAME(35, (Class<? extends Record>)ExternalNameRecord.class, (RecordConstructor<? extends Record>)ExternalNameRecord::new), 
    LEFT_MARGIN(38, (Class<? extends Record>)LeftMarginRecord.class, (RecordConstructor<? extends Record>)LeftMarginRecord::new), 
    RIGHT_MARGIN(39, (Class<? extends Record>)RightMarginRecord.class, (RecordConstructor<? extends Record>)RightMarginRecord::new), 
    TOP_MARGIN(40, (Class<? extends Record>)TopMarginRecord.class, (RecordConstructor<? extends Record>)TopMarginRecord::new), 
    BOTTOM_MARGIN(41, (Class<? extends Record>)BottomMarginRecord.class, (RecordConstructor<? extends Record>)BottomMarginRecord::new), 
    PRINT_HEADERS(42, (Class<? extends Record>)PrintHeadersRecord.class, (RecordConstructor<? extends Record>)PrintHeadersRecord::new), 
    PRINT_GRIDLINES(43, (Class<? extends Record>)PrintGridlinesRecord.class, (RecordConstructor<? extends Record>)PrintGridlinesRecord::new), 
    FILE_PASS(47, (Class<? extends Record>)FilePassRecord.class, (RecordConstructor<? extends Record>)FilePassRecord::new), 
    FONT(49, (Class<? extends Record>)FontRecord.class, (RecordConstructor<? extends Record>)FontRecord::new), 
    CONTINUE(60, (Class<? extends Record>)ContinueRecord.class, (RecordConstructor<? extends Record>)ContinueRecord::new), 
    WINDOW_ONE(61, (Class<? extends Record>)WindowOneRecord.class, (RecordConstructor<? extends Record>)WindowOneRecord::new), 
    BACKUP(64, (Class<? extends Record>)BackupRecord.class, (RecordConstructor<? extends Record>)BackupRecord::new), 
    PANE(65, (Class<? extends Record>)PaneRecord.class, (RecordConstructor<? extends Record>)PaneRecord::new), 
    CODEPAGE(66, (Class<? extends Record>)CodepageRecord.class, (RecordConstructor<? extends Record>)CodepageRecord::new), 
    DCON_REF(81, (Class<? extends Record>)DConRefRecord.class, (RecordConstructor<? extends Record>)DConRefRecord::new), 
    DEFAULT_COL_WIDTH(85, (Class<? extends Record>)DefaultColWidthRecord.class, (RecordConstructor<? extends Record>)DefaultColWidthRecord::new), 
    CRN_COUNT(89, (Class<? extends Record>)CRNCountRecord.class, (RecordConstructor<? extends Record>)CRNCountRecord::new), 
    CRN(90, (Class<? extends Record>)CRNRecord.class, (RecordConstructor<? extends Record>)CRNRecord::new), 
    WRITE_ACCESS(92, (Class<? extends Record>)WriteAccessRecord.class, (RecordConstructor<? extends Record>)WriteAccessRecord::new), 
    FILE_SHARING(91, (Class<? extends Record>)FileSharingRecord.class, (RecordConstructor<? extends Record>)FileSharingRecord::new), 
    OBJ(93, (Class<? extends Record>)ObjRecord.class, (RecordConstructor<? extends Record>)ObjRecord::new), 
    UNCALCED(94, (Class<? extends Record>)UncalcedRecord.class, (RecordConstructor<? extends Record>)UncalcedRecord::new), 
    SAVE_RECALC(95, (Class<? extends Record>)SaveRecalcRecord.class, (RecordConstructor<? extends Record>)SaveRecalcRecord::new), 
    OBJECT_PROTECT(99, (Class<? extends Record>)ObjectProtectRecord.class, (RecordConstructor<? extends Record>)ObjectProtectRecord::new), 
    COLUMN_INFO(125, (Class<? extends Record>)ColumnInfoRecord.class, (RecordConstructor<? extends Record>)ColumnInfoRecord::new), 
    GUTS(128, (Class<? extends Record>)GutsRecord.class, (RecordConstructor<? extends Record>)GutsRecord::new), 
    WS_BOOL(129, (Class<? extends Record>)WSBoolRecord.class, (RecordConstructor<? extends Record>)WSBoolRecord::new), 
    GRIDSET(130, (Class<? extends Record>)GridsetRecord.class, (RecordConstructor<? extends Record>)GridsetRecord::new), 
    H_CENTER(131, (Class<? extends Record>)HCenterRecord.class, (RecordConstructor<? extends Record>)HCenterRecord::new), 
    V_CENTER(132, (Class<? extends Record>)VCenterRecord.class, (RecordConstructor<? extends Record>)VCenterRecord::new), 
    BOUND_SHEET(133, (Class<? extends Record>)BoundSheetRecord.class, (RecordConstructor<? extends Record>)BoundSheetRecord::new), 
    WRITE_PROTECT(134, (Class<? extends Record>)WriteProtectRecord.class, (RecordConstructor<? extends Record>)WriteProtectRecord::new), 
    COUNTRY(140, (Class<? extends Record>)CountryRecord.class, (RecordConstructor<? extends Record>)CountryRecord::new), 
    HIDE_OBJ(141, (Class<? extends Record>)HideObjRecord.class, (RecordConstructor<? extends Record>)HideObjRecord::new), 
    PALETTE(146, (Class<? extends Record>)PaletteRecord.class, (RecordConstructor<? extends Record>)PaletteRecord::new), 
    FN_GROUP_COUNT(156, (Class<? extends Record>)FnGroupCountRecord.class, (RecordConstructor<? extends Record>)FnGroupCountRecord::new), 
    AUTO_FILTER_INFO(157, (Class<? extends Record>)AutoFilterInfoRecord.class, (RecordConstructor<? extends Record>)AutoFilterInfoRecord::new), 
    SCL(160, (Class<? extends Record>)SCLRecord.class, (RecordConstructor<? extends Record>)SCLRecord::new, false), 
    PRINT_SETUP(161, (Class<? extends Record>)PrintSetupRecord.class, (RecordConstructor<? extends Record>)PrintSetupRecord::new), 
    VIEW_DEFINITION(176, (Class<? extends Record>)ViewDefinitionRecord.class, (RecordConstructor<? extends Record>)ViewDefinitionRecord::new), 
    VIEW_FIELDS(177, (Class<? extends Record>)ViewFieldsRecord.class, (RecordConstructor<? extends Record>)ViewFieldsRecord::new), 
    PAGE_ITEM(182, (Class<? extends Record>)PageItemRecord.class, (RecordConstructor<? extends Record>)PageItemRecord::new), 
    MUL_BLANK(190, (Class<? extends Record>)MulBlankRecord.class, (RecordConstructor<? extends Record>)MulBlankRecord::new), 
    MUL_RK(189, (Class<? extends Record>)MulRKRecord.class, (RecordConstructor<? extends Record>)MulRKRecord::new), 
    MMS(193, (Class<? extends Record>)MMSRecord.class, (RecordConstructor<? extends Record>)MMSRecord::new), 
    DATA_ITEM(197, (Class<? extends Record>)DataItemRecord.class, (RecordConstructor<? extends Record>)DataItemRecord::new), 
    STREAM_ID(213, (Class<? extends Record>)StreamIDRecord.class, (RecordConstructor<? extends Record>)StreamIDRecord::new), 
    DB_CELL(215, (Class<? extends Record>)DBCellRecord.class, (RecordConstructor<? extends Record>)DBCellRecord::new), 
    BOOK_BOOL(218, (Class<? extends Record>)BookBoolRecord.class, (RecordConstructor<? extends Record>)BookBoolRecord::new), 
    SCENARIO_PROTECT(221, (Class<? extends Record>)ScenarioProtectRecord.class, (RecordConstructor<? extends Record>)ScenarioProtectRecord::new), 
    EXTENDED_FORMAT(224, (Class<? extends Record>)ExtendedFormatRecord.class, (RecordConstructor<? extends Record>)ExtendedFormatRecord::new), 
    INTERFACE_HDR(225, (Class<? extends Record>)InterfaceHdrRecord.class, (RecordConstructor<? extends Record>)InterfaceHdrRecord::new), 
    INTERFACE_END(226, (Class<? extends Record>)InterfaceEndRecord.class, (RecordConstructor<? extends Record>)InterfaceEndRecord::create), 
    VIEW_SOURCE(227, (Class<? extends Record>)ViewSourceRecord.class, (RecordConstructor<? extends Record>)ViewSourceRecord::new), 
    MERGE_CELLS(229, (Class<? extends Record>)MergeCellsRecord.class, (RecordConstructor<? extends Record>)MergeCellsRecord::new), 
    DRAWING_GROUP(235, (Class<? extends Record>)DrawingGroupRecord.class, (RecordConstructor<? extends Record>)DrawingGroupRecord::new), 
    DRAWING(236, (Class<? extends Record>)DrawingRecord.class, (RecordConstructor<? extends Record>)DrawingRecord::new), 
    DRAWING_SELECTION(237, (Class<? extends Record>)DrawingSelectionRecord.class, (RecordConstructor<? extends Record>)DrawingSelectionRecord::new), 
    SST(252, (Class<? extends Record>)SSTRecord.class, (RecordConstructor<? extends Record>)SSTRecord::new), 
    LABEL_SST(253, (Class<? extends Record>)LabelSSTRecord.class, (RecordConstructor<? extends Record>)LabelSSTRecord::new), 
    EXT_SST(255, (Class<? extends Record>)ExtSSTRecord.class, (RecordConstructor<? extends Record>)ExtSSTRecord::new), 
    EXTENDED_PIVOT_TABLE_VIEW_FIELDS(256, (Class<? extends Record>)ExtendedPivotTableViewFieldsRecord.class, (RecordConstructor<? extends Record>)ExtendedPivotTableViewFieldsRecord::new), 
    TAB_ID(317, (Class<? extends Record>)TabIdRecord.class, (RecordConstructor<? extends Record>)TabIdRecord::new), 
    USE_SEL_FS(352, (Class<? extends Record>)UseSelFSRecord.class, (RecordConstructor<? extends Record>)UseSelFSRecord::new), 
    DSF(353, (Class<? extends Record>)DSFRecord.class, (RecordConstructor<? extends Record>)DSFRecord::new), 
    USER_SVIEW_BEGIN(426, (Class<? extends Record>)UserSViewBegin.class, (RecordConstructor<? extends Record>)UserSViewBegin::new), 
    USER_SVIEW_END(427, (Class<? extends Record>)UserSViewEnd.class, (RecordConstructor<? extends Record>)UserSViewEnd::new), 
    SUP_BOOK(430, (Class<? extends Record>)SupBookRecord.class, (RecordConstructor<? extends Record>)SupBookRecord::new), 
    PROTECTION_REV_4(431, (Class<? extends Record>)ProtectionRev4Record.class, (RecordConstructor<? extends Record>)ProtectionRev4Record::new), 
    CF_HEADER(432, (Class<? extends Record>)CFHeaderRecord.class, (RecordConstructor<? extends Record>)CFHeaderRecord::new), 
    CF_RULE(433, (Class<? extends Record>)CFRuleRecord.class, (RecordConstructor<? extends Record>)CFRuleRecord::new), 
    DVAL(434, (Class<? extends Record>)DVALRecord.class, (RecordConstructor<? extends Record>)DVALRecord::new), 
    TEXT_OBJECT(438, (Class<? extends Record>)TextObjectRecord.class, (RecordConstructor<? extends Record>)TextObjectRecord::new), 
    REFRESH_ALL(439, (Class<? extends Record>)RefreshAllRecord.class, (RecordConstructor<? extends Record>)RefreshAllRecord::new), 
    HYPERLINK(440, (Class<? extends Record>)HyperlinkRecord.class, (RecordConstructor<? extends Record>)HyperlinkRecord::new), 
    PASSWORD_REV_4(444, (Class<? extends Record>)PasswordRev4Record.class, (RecordConstructor<? extends Record>)PasswordRev4Record::new), 
    DV(446, (Class<? extends Record>)DVRecord.class, (RecordConstructor<? extends Record>)DVRecord::new), 
    RECALC_ID(449, (Class<? extends Record>)RecalcIdRecord.class, (RecordConstructor<? extends Record>)RecalcIdRecord::new), 
    DIMENSIONS(512, (Class<? extends Record>)DimensionsRecord.class, (RecordConstructor<? extends Record>)DimensionsRecord::new), 
    BLANK(513, (Class<? extends Record>)BlankRecord.class, (RecordConstructor<? extends Record>)BlankRecord::new), 
    NUMBER(515, (Class<? extends Record>)NumberRecord.class, (RecordConstructor<? extends Record>)NumberRecord::new), 
    LABEL(516, (Class<? extends Record>)LabelRecord.class, (RecordConstructor<? extends Record>)LabelRecord::new), 
    BOOL_ERR(517, (Class<? extends Record>)BoolErrRecord.class, (RecordConstructor<? extends Record>)BoolErrRecord::new), 
    STRING(519, (Class<? extends Record>)StringRecord.class, (RecordConstructor<? extends Record>)StringRecord::new), 
    ROW(520, (Class<? extends Record>)RowRecord.class, (RecordConstructor<? extends Record>)RowRecord::new), 
    INDEX(523, (Class<? extends Record>)IndexRecord.class, (RecordConstructor<? extends Record>)IndexRecord::new), 
    ARRAY(545, (Class<? extends Record>)ArrayRecord.class, (RecordConstructor<? extends Record>)ArrayRecord::new), 
    DEFAULT_ROW_HEIGHT(549, (Class<? extends Record>)DefaultRowHeightRecord.class, (RecordConstructor<? extends Record>)DefaultRowHeightRecord::new), 
    TABLE(566, (Class<? extends Record>)TableRecord.class, (RecordConstructor<? extends Record>)TableRecord::new), 
    WINDOW_TWO(574, (Class<? extends Record>)WindowTwoRecord.class, (RecordConstructor<? extends Record>)WindowTwoRecord::new), 
    RK(638, (Class<? extends Record>)RKRecord.class, (RecordConstructor<? extends Record>)RKRecord::new), 
    STYLE(659, (Class<? extends Record>)StyleRecord.class, (RecordConstructor<? extends Record>)StyleRecord::new), 
    FORMAT(1054, (Class<? extends Record>)FormatRecord.class, (RecordConstructor<? extends Record>)FormatRecord::new), 
    SHARED_FORMULA(1212, (Class<? extends Record>)SharedFormulaRecord.class, (RecordConstructor<? extends Record>)SharedFormulaRecord::new), 
    BOF(2057, (Class<? extends Record>)BOFRecord.class, (RecordConstructor<? extends Record>)BOFRecord::new), 
    CHART_FRT_INFO(2128, (Class<? extends Record>)ChartFRTInfoRecord.class, (RecordConstructor<? extends Record>)ChartFRTInfoRecord::new), 
    CHART_START_BLOCK(2130, (Class<? extends Record>)ChartStartBlockRecord.class, (RecordConstructor<? extends Record>)ChartStartBlockRecord::new), 
    CHART_END_BLOCK(2131, (Class<? extends Record>)ChartEndBlockRecord.class, (RecordConstructor<? extends Record>)ChartEndBlockRecord::new), 
    CHART_START_OBJECT(2132, (Class<? extends Record>)ChartStartObjectRecord.class, (RecordConstructor<? extends Record>)ChartStartObjectRecord::new), 
    CHART_END_OBJECT(2133, (Class<? extends Record>)ChartEndObjectRecord.class, (RecordConstructor<? extends Record>)ChartEndObjectRecord::new), 
    CAT_LAB(2134, (Class<? extends Record>)CatLabRecord.class, (RecordConstructor<? extends Record>)CatLabRecord::new), 
    FEAT_HDR(2151, (Class<? extends Record>)FeatHdrRecord.class, (RecordConstructor<? extends Record>)FeatHdrRecord::new), 
    FEAT(2152, (Class<? extends Record>)FeatRecord.class, (RecordConstructor<? extends Record>)FeatRecord::new), 
    DATA_LABEL_EXTENSION(2154, (Class<? extends Record>)DataLabelExtensionRecord.class, (RecordConstructor<? extends Record>)DataLabelExtensionRecord::new, false), 
    CF_HEADER_12(2169, (Class<? extends Record>)CFHeader12Record.class, (RecordConstructor<? extends Record>)CFHeader12Record::new), 
    CF_RULE_12(2170, (Class<? extends Record>)CFRule12Record.class, (RecordConstructor<? extends Record>)CFRule12Record::new), 
    TABLE_STYLES(2190, (Class<? extends Record>)TableStylesRecord.class, (RecordConstructor<? extends Record>)TableStylesRecord::new), 
    NAME_COMMENT(2196, (Class<? extends Record>)NameCommentRecord.class, (RecordConstructor<? extends Record>)NameCommentRecord::new), 
    HEADER_FOOTER(2204, (Class<? extends Record>)HeaderFooterRecord.class, (RecordConstructor<? extends Record>)HeaderFooterRecord::new), 
    UNITS(4097, (Class<? extends Record>)UnitsRecord.class, (RecordConstructor<? extends Record>)UnitsRecord::new, false), 
    CHART(4098, (Class<? extends Record>)ChartRecord.class, (RecordConstructor<? extends Record>)ChartRecord::new), 
    SERIES(4099, (Class<? extends Record>)SeriesRecord.class, (RecordConstructor<? extends Record>)SeriesRecord::new), 
    DATA_FORMAT(4102, (Class<? extends Record>)DataFormatRecord.class, (RecordConstructor<? extends Record>)DataFormatRecord::new), 
    LINE_FORMAT(4103, (Class<? extends Record>)LineFormatRecord.class, (RecordConstructor<? extends Record>)LineFormatRecord::new, false), 
    AREA_FORMAT(4106, (Class<? extends Record>)AreaFormatRecord.class, (RecordConstructor<? extends Record>)AreaFormatRecord::new, false), 
    SERIES_LABELS(4108, (Class<? extends Record>)SeriesLabelsRecord.class, (RecordConstructor<? extends Record>)SeriesLabelsRecord::new, false), 
    SERIES_TEXT(4109, (Class<? extends Record>)SeriesTextRecord.class, (RecordConstructor<? extends Record>)SeriesTextRecord::new), 
    CHART_FORMAT(4116, (Class<? extends Record>)ChartFormatRecord.class, (RecordConstructor<? extends Record>)ChartFormatRecord::new, false), 
    LEGEND(4117, (Class<? extends Record>)LegendRecord.class, (RecordConstructor<? extends Record>)LegendRecord::new), 
    SERIES_LIST(4118, (Class<? extends Record>)SeriesListRecord.class, (RecordConstructor<? extends Record>)SeriesListRecord::new, false), 
    BAR(4119, (Class<? extends Record>)BarRecord.class, (RecordConstructor<? extends Record>)BarRecord::new, false), 
    AREA(4122, (Class<? extends Record>)AreaRecord.class, (RecordConstructor<? extends Record>)AreaRecord::new), 
    AXIS(4125, (Class<? extends Record>)AxisRecord.class, (RecordConstructor<? extends Record>)AxisRecord::new, false), 
    TICK(4126, (Class<? extends Record>)TickRecord.class, (RecordConstructor<? extends Record>)TickRecord::new, false), 
    VALUE_RANGE(4127, (Class<? extends Record>)ValueRangeRecord.class, (RecordConstructor<? extends Record>)ValueRangeRecord::new), 
    CATEGORY_SERIES_AXIS(4128, (Class<? extends Record>)CategorySeriesAxisRecord.class, (RecordConstructor<? extends Record>)CategorySeriesAxisRecord::new, false), 
    AXIS_LINE_FORMAT(4129, (Class<? extends Record>)AxisLineFormatRecord.class, (RecordConstructor<? extends Record>)AxisLineFormatRecord::new, false), 
    DEFAULT_DATA_LABEL_TEXT_PROPERTIES(4132, (Class<? extends Record>)DefaultDataLabelTextPropertiesRecord.class, (RecordConstructor<? extends Record>)DefaultDataLabelTextPropertiesRecord::new, false), 
    TEXT(4133, (Class<? extends Record>)TextRecord.class, (RecordConstructor<? extends Record>)TextRecord::new, false), 
    FONT_INDEX(4134, (Class<? extends Record>)FontIndexRecord.class, (RecordConstructor<? extends Record>)FontIndexRecord::new, false), 
    OBJECT_LINK(4135, (Class<? extends Record>)ObjectLinkRecord.class, (RecordConstructor<? extends Record>)ObjectLinkRecord::new, false), 
    FRAME(4146, (Class<? extends Record>)FrameRecord.class, (RecordConstructor<? extends Record>)FrameRecord::new, false), 
    BEGIN(4147, (Class<? extends Record>)BeginRecord.class, (RecordConstructor<? extends Record>)BeginRecord::new), 
    END(4148, (Class<? extends Record>)EndRecord.class, (RecordConstructor<? extends Record>)EndRecord::new), 
    PLOT_AREA(4149, (Class<? extends Record>)PlotAreaRecord.class, (RecordConstructor<? extends Record>)PlotAreaRecord::new, false), 
    AXIS_PARENT(4161, (Class<? extends Record>)AxisParentRecord.class, (RecordConstructor<? extends Record>)AxisParentRecord::new, false), 
    SHEET_PROPERTIES(4164, (Class<? extends Record>)SheetPropertiesRecord.class, (RecordConstructor<? extends Record>)SheetPropertiesRecord::new, false), 
    SERIES_CHART_GROUP_INDEX(4165, (Class<? extends Record>)SeriesChartGroupIndexRecord.class, (RecordConstructor<? extends Record>)SeriesChartGroupIndexRecord::new), 
    AXIS_USED(4166, (Class<? extends Record>)AxisUsedRecord.class, (RecordConstructor<? extends Record>)AxisUsedRecord::new, false), 
    NUMBER_FORMAT_INDEX(4174, (Class<? extends Record>)NumberFormatIndexRecord.class, (RecordConstructor<? extends Record>)NumberFormatIndexRecord::new, false), 
    CHART_TITLE_FORMAT(4176, (Class<? extends Record>)ChartTitleFormatRecord.class, (RecordConstructor<? extends Record>)ChartTitleFormatRecord::new), 
    LINKED_DATA(4177, (Class<? extends Record>)LinkedDataRecord.class, (RecordConstructor<? extends Record>)LinkedDataRecord::new), 
    FONT_BASIS(4192, (Class<? extends Record>)FontBasisRecord.class, (RecordConstructor<? extends Record>)FontBasisRecord::new, false), 
    AXIS_OPTIONS(4194, (Class<? extends Record>)AxisOptionsRecord.class, (RecordConstructor<? extends Record>)AxisOptionsRecord::new, false), 
    DAT(4195, (Class<? extends Record>)DatRecord.class, (RecordConstructor<? extends Record>)DatRecord::new, false), 
    PLOT_GROWTH(4196, (Class<? extends Record>)PlotGrowthRecord.class, (RecordConstructor<? extends Record>)PlotGrowthRecord::new, false), 
    SERIES_INDEX(4197, (Class<? extends Record>)SeriesIndexRecord.class, (RecordConstructor<? extends Record>)SeriesIndexRecord::new, false), 
    ESCHER_AGGREGATE(9876, (Class<? extends Record>)EscherAggregate.class, in -> new EscherAggregate(true));
    
    private static final Map<Short, HSSFRecordTypes> LOOKUP;
    public final short sid;
    public final Class<? extends Record> clazz;
    public final RecordConstructor<? extends Record> recordConstructor;
    public final boolean parse;
    
    private HSSFRecordTypes(final int sid, final Class<? extends Record> clazz, final RecordConstructor<? extends Record> recordConstructor) {
        this(sid, clazz, recordConstructor, true);
    }
    
    private HSSFRecordTypes(final int sid, final Class<? extends Record> clazz, final RecordConstructor<? extends Record> recordConstructor, final boolean parse) {
        this.sid = (short)sid;
        this.clazz = clazz;
        this.recordConstructor = recordConstructor;
        this.parse = parse;
    }
    
    public static HSSFRecordTypes forSID(final int sid) {
        return HSSFRecordTypes.LOOKUP.getOrDefault((short)sid, HSSFRecordTypes.UNKNOWN);
    }
    
    public short getSid() {
        return this.sid;
    }
    
    public Class<? extends Record> getClazz() {
        return this.clazz;
    }
    
    public RecordConstructor<? extends Record> getRecordConstructor() {
        return this.recordConstructor;
    }
    
    public boolean isParseable() {
        return this.parse;
    }
    
    static {
        LOOKUP = Arrays.stream(values()).collect(Collectors.toMap((Function<? super HSSFRecordTypes, ? extends Short>)HSSFRecordTypes::getSid, (Function<? super HSSFRecordTypes, ? extends HSSFRecordTypes>)Function.identity()));
    }
    
    @FunctionalInterface
    public interface RecordConstructor<T extends Record>
    {
        T apply(final RecordInputStream p0);
    }
}
