package com.felix.utils;

import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    public static final Logger logger = Logger.getLogger(ExcelUtil.class);
    public static boolean isLog = logger.isInfoEnabled();

    public static final String CELL_NORMAL = "CELL_NORMAL";
    public static final String CELL_RIGHT = "CELL_RIGHT";
    public static final String CELL_CENTER = "CELL_CENTER";
    public static final String CELL_TITLE = "CELL_TITLE";
    public static final String CELL_SUB_TITLE = "CELL_SUBTITLE";
    public static final String CELL_HEADER = "CELL_HEADER";
    public static final String CELL_FOOTER = "CELL_FOOTER";

    public static Long getCellLongValue(Cell cell) {
        if (cell != null && cell.getCellTypeEnum() == CellType.NUMERIC) {
            return new Double(cell.getNumericCellValue()).longValue();
        }
        return null;
    }

    public static Integer getCellIntegerValue(Cell cell) {
        if (cell != null && cell.getCellTypeEnum() == CellType.NUMERIC) {
            return new Double(cell.getNumericCellValue()).intValue();
        }
        return null;
    }

    public static Boolean getCellBooleanValue(Cell cell) {
        if (cell != null && cell.getCellTypeEnum() == CellType.BOOLEAN) {
            return cell.getBooleanCellValue();
        }
        return null;
    }

    public static String getCellStringValue(Cell cell) {
        if (cell != null && cell.getCellTypeEnum() == CellType.STRING) {
            return cell.getStringCellValue().trim();
        } else if (cell != null && cell.getCellTypeEnum() == CellType.NUMERIC) {
            return NumberToTextConverter.toText(cell.getNumericCellValue());
        }
        return null;
    }

    public static Double getCellDoubleValue(Cell cell) {
        if (cell != null && cell.getCellTypeEnum() == CellType.NUMERIC) {
            return cell.getNumericCellValue();
        }
        return null;
    }

    public static Double getCellDoubleValue(Cell cell, Double defaul) {
        if (cell != null && cell.getCellTypeEnum() == CellType.NUMERIC) {
            return cell.getNumericCellValue();
        } else {
            return defaul;
        }
    }

    public static Date getCellDateValue(Cell cell) {
        if (cell != null && cell.getCellTypeEnum() == CellType.NUMERIC) {
            double dateValue = cell.getNumericCellValue();
            return HSSFDateUtil.getJavaDate(dateValue);
        }
        return null;
    }

    public static Map<String, CellStyle> createNormalCellStyles(SXSSFWorkbook wb) {
        Map<String, CellStyle> result = new HashMap<>();

        CellStyle normal = wb.createCellStyle();
        result.put(CELL_NORMAL, normal);

        CellStyle cellRight = wb.createCellStyle();
        cellRight.setAlignment(HorizontalAlignment.RIGHT);
        result.put(CELL_RIGHT, cellRight);

        CellStyle cellCenter = wb.createCellStyle();
        cellCenter.setAlignment(HorizontalAlignment.CENTER);
        result.put(CELL_CENTER, cellCenter);

        return result;
    }

    public static Map<String, CellStyle> createBorderCellStyles(XSSFWorkbook wb) {
        Map<String, CellStyle> result = new HashMap<>();

        CellStyle cellTitle = wb.createCellStyle();
        Font titleFont = wb.createFont();
        titleFont.setBold(true);
        titleFont.setFontHeightInPoints((short) 14);
        cellTitle.setFont(titleFont);
        cellTitle.setAlignment(HorizontalAlignment.CENTER);

        CellStyle cellSubTitle = wb.createCellStyle();
        Font stitleFont = wb.createFont();
        stitleFont.setItalic(true);
        stitleFont.setFontHeightInPoints((short) 10);
        cellSubTitle.setFont(stitleFont);
        cellSubTitle.setAlignment(HorizontalAlignment.CENTER);
        cellSubTitle.setVerticalAlignment(VerticalAlignment.TOP);

        CellStyle cellHeader = wb.createCellStyle();
        Font headFont = wb.createFont();
        headFont.setBold(true);
        cellHeader.setFont(headFont);
        cellHeader.setBorderTop(BorderStyle.THIN);
        cellHeader.setBorderLeft(BorderStyle.THIN);
        cellHeader.setBorderRight(BorderStyle.THIN);
        cellHeader.setBorderBottom(BorderStyle.THIN);
        cellHeader.setAlignment(HorizontalAlignment.CENTER);

        CellStyle cellFooter = wb.createCellStyle();
        cellFooter.setAlignment(HorizontalAlignment.CENTER);

        CellStyle cellNormal = wb.createCellStyle();
        cellNormal.setBorderLeft(BorderStyle.THIN);
        cellNormal.setBorderRight(BorderStyle.THIN);
        cellNormal.setBorderBottom(BorderStyle.THIN);

        CellStyle cellRight = wb.createCellStyle();
        cellRight.setBorderLeft(BorderStyle.THIN);
        cellRight.setBorderRight(BorderStyle.THIN);
        cellRight.setBorderBottom(BorderStyle.THIN);
        cellRight.setAlignment(HorizontalAlignment.RIGHT);

        CellStyle cellCenter = wb.createCellStyle();
        cellCenter.setBorderLeft(BorderStyle.THIN);
        cellCenter.setBorderRight(BorderStyle.THIN);
        cellCenter.setBorderBottom(BorderStyle.THIN);
        cellCenter.setAlignment(HorizontalAlignment.CENTER);

        result.put(CELL_NORMAL, cellNormal);
        result.put(CELL_RIGHT, cellRight);
        result.put(CELL_CENTER, cellCenter);
        result.put(CELL_TITLE, cellTitle);
        result.put(CELL_SUB_TITLE, cellSubTitle);
        result.put(CELL_HEADER, cellHeader);
        result.put(CELL_FOOTER, cellFooter);

        return result;
    }

    public static Map<String, CellStyle> createFullBorderCellStyles(SXSSFWorkbook wb) {
        Map<String, CellStyle> result = new HashMap<>();

        CellStyle cellNormal = wb.createCellStyle();
        cellNormal.setBorderLeft(BorderStyle.THIN);
        cellNormal.setBorderRight(BorderStyle.THIN);
        cellNormal.setBorderTop(BorderStyle.THIN);
        cellNormal.setBorderBottom(BorderStyle.THIN);

        CellStyle cellRight = wb.createCellStyle();
        cellRight.setBorderLeft(BorderStyle.THIN);
        cellRight.setBorderRight(BorderStyle.THIN);
        cellRight.setBorderTop(BorderStyle.THIN);
        cellRight.setBorderBottom(BorderStyle.THIN);
        cellRight.setAlignment(HorizontalAlignment.RIGHT);

        CellStyle cellCenter = wb.createCellStyle();
        cellCenter.setBorderLeft(BorderStyle.THIN);
        cellCenter.setBorderRight(BorderStyle.THIN);
        cellCenter.setBorderTop(BorderStyle.THIN);
        cellCenter.setBorderBottom(BorderStyle.THIN);
        cellCenter.setAlignment(HorizontalAlignment.CENTER);

        result.put(CELL_NORMAL, cellNormal);
        result.put(CELL_RIGHT, cellRight);
        result.put(CELL_CENTER, cellCenter);

        return result;
    }

    public static XSSFWorkbook cearteWorkBook(String templateFilePath) {
        try {
            File excel = new File(templateFilePath);
            FileInputStream fis = new FileInputStream(excel);
            return new XSSFWorkbook(fis);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public static XSSFSheet createSheet(XSSFWorkbook wb, int rowDataBegin, int rows, int cols) {
        XSSFSheet sheet = wb.getSheetAt(0);
        for (int i = 0; i < rows; i++) {
            XSSFRow rowDetail = sheet.createRow(rowDataBegin + i);
            for (int j = 0; j < cols; j++) {
                rowDetail.createCell(j);
            }
        }
        return sheet;
    }

    public static void increate(int a) {
        System.out.println(a);
    }

    public static void main(String[] args) {
        int index = 0;
        increate(index++);
        increate(index++);
        System.err.println("=>" + index);

        double d = 100.675;
        double e = 100.400;
        float f = 100;
        float g = 90f;

        System.out.println(Math.round(d));
        System.out.println(Math.round(e));
        System.out.println(Math.round(f));
        System.out.println(Math.round(g));
        System.out.println(new SimpleDateFormat("...,'Ngày ' dd ' tháng 'MM' năm 'yyyy").format(new Date()));
    }
}
