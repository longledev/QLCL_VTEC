/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.felix.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.text.Normalizer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.faces.context.FacesContext;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.eclipse.jetty.util.StringUtil;
import org.primefaces.model.UploadedFile;

/**
 *
 * @author iesvn17
 */
public class Utility {

    public static final Logger logger = Logger.getLogger(Utility.class);
    public static boolean isLog = logger.isDebugEnabled();
    public final static long SECOND_MILLIS = 1000;
    public final static long MINUTE_MILLIS = SECOND_MILLIS * 60;
    public final static long HOUR_MILLIS = MINUTE_MILLIS * 60;
    public final static long DAY_MILLIS = HOUR_MILLIS * 24;
    public final static long YEAR_MILLIS = DAY_MILLIS * 365;
    private final static char[] numberCharacters = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    public static void printStart(String classes, String method, String argValues) {
        if (isLog) {
            logger.debug("(" + classes + ")\nStart:" + method + ", value(" + argValues + ")");
        }
    }

    public static void printTime(Date startTime, Date endTime) {
        long start = startTime.getTime();
        long end = endTime.getTime();
        if (isLog) {
            logger.debug("Running time=" + (end - start) + " ms" + "\n---------------------------------\n");
        }
    }

    public static void printEnd(String method, Date startTime, Date endTime) {
        long start = startTime.getTime();
        long end = endTime.getTime();
        if (isLog) {
            logger.debug("End: " + method + ",time=" + (end - start) + " ms" + "\n---------------------------------\n");
        }
    }

    public static int minutesDiff(Date earlierDate, Date laterDate) {
        if (earlierDate == null || laterDate == null) {
            return 0;
        }

        long result = ((laterDate.getTime() / MINUTE_MILLIS) - (earlierDate.getTime() / MINUTE_MILLIS));
        return (int) result;
    }

    public static int daysDiff(Date earlierDate, Date laterDate) {
        if (earlierDate == null || laterDate == null) {
            return 0;
        }
        long result = ((laterDate.getTime() / DAY_MILLIS) - (earlierDate.getTime() / DAY_MILLIS));
        return (int) result;
    }

    public static String copyFile(String path, UploadedFile file) {
        String result = null;
        if (file != null && file.getFileName() != null && !file.getFileName().trim().isEmpty()) {
            try {
                String filename = FilenameUtils.getName(file.getFileName());
                InputStream input = file.getInputstream();
                String basename = FilenameUtils.getBaseName(filename) + "_";
                String extension = "." + FilenameUtils.getExtension(filename);
                File newFile = File.createTempFile(basename, extension, new File(path));
                FileOutputStream output = new FileOutputStream(newFile);
                try {
                    IOUtils.copy(input, output);
                } finally {
                    IOUtils.closeQuietly(input);
                    IOUtils.closeQuietly(output);
                }
                result = FilenameUtils.getName(newFile.getName());
            } catch (IOException e) {
                e.printStackTrace();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return result;
    }

    public static String copyFile(String path, UploadedFile file, String name) {
        String result = null;
        if (file != null && file.getFileName() != null && !file.getFileName().trim().isEmpty()) {
            try {
                String filename = FilenameUtils.getName(file.getFileName());
                InputStream input = file.getInputstream();
                String basename = FilenameUtils.getBaseName(filename);
                String extension = "." + FilenameUtils.getExtension(filename);
                File filePath = new File(path);
                if (!filePath.exists()) {
                    filePath.mkdirs();
                }
                File newFile = new File(path + (StringUtil.isNotBlank(name) ? name : basename + extension));
                FileOutputStream output = new FileOutputStream(newFile);
                try {
                    IOUtils.copy(input, output);
                } finally {
                    IOUtils.closeQuietly(input);
                    IOUtils.closeQuietly(output);
                }
                result = FilenameUtils.getName(newFile.getName());
            } catch (IOException e) {
                e.printStackTrace();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return result;
    }

    public static Date getEndOfDay(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTime();
    }

    public static Date getStartOfDay(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    public static Long getCellLongValue(Cell cell) {
        if (cell != null && cell.getCellType() == XSSFCell.CELL_TYPE_NUMERIC) {
            return new Double(cell.getNumericCellValue()).longValue();
        }
        return null;
    }

    public static Integer getCellIntegerValue(Cell cell) {
        if (cell != null && cell.getCellType() == XSSFCell.CELL_TYPE_NUMERIC) {
            return new Double(cell.getNumericCellValue()).intValue();
        }
        return null;
    }

    public static Boolean getCellBooleanValue(Cell cell) {
        if (cell != null && cell.getCellType() == XSSFCell.CELL_TYPE_BOOLEAN) {
            return cell.getBooleanCellValue();
        }
        return null;
    }

    public static String getCellStringValue(Cell cell) {
        if (cell != null && cell.getCellType() == XSSFCell.CELL_TYPE_STRING) {
            return cell.getStringCellValue().trim();
        } else if (cell != null && cell.getCellType() == XSSFCell.CELL_TYPE_NUMERIC) {
            return cell.getNumericCellValue() + "";
        }
        return null;
    }

    public static Double getCellDoubleValue(Cell cell) {
        if (cell != null && cell.getCellType() == XSSFCell.CELL_TYPE_NUMERIC) {
            return cell.getNumericCellValue();
        }
        return null;
    }

    public static Date getCellDateValue(Cell cell) {
        if (cell != null && cell.getCellType() == XSSFCell.CELL_TYPE_NUMERIC) {
            double dateValue = cell.getNumericCellValue();
            System.out.println("dateValue = " + dateValue);
            Date date = HSSFDateUtil.getJavaDate(dateValue);
            System.out.println("date = " + date);
            return date;
        }
        return null;
    }

    public static String stripVN(String string) {
        if (string == null) {
            return "";
        }
        String nfdNormalizedString = Normalizer.normalize(string, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        string = pattern.matcher(nfdNormalizedString).replaceAll("").replaceAll("Đ", "D").replaceAll("đ", "d");
        return string;
    }

    public static String formatDate(Date datetime, String pattern) {
        if (datetime == null) {
            return "";
        }
        try {
            SimpleDateFormat formatter = new SimpleDateFormat(pattern);
            return formatter.format(datetime);
        } catch (Exception ex) {
            ex.printStackTrace();
            return "";
        }
    }

    public static String generaraOrderCode(Integer currentNumber, int length) {
        return String.format("%" + length + "s", currentNumber).replaceAll(" ", "0");
    }

    public static String generateRandomNumber(int length) {
        String generateString = "";
        try {
            //SecureRandom number = SecureRandom.getInstance("SHA1PRNG");
            SecureRandom number = new SecureRandom();
            // Generate 10 integers 0..9
            for (int i = 0; i < length; i++) {
                int index = number.nextInt(10);
                generateString += numberCharacters[index];
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return generateString;
    }

    public static void main(String[] args) {
//    	 System.out.println(java.util.TimeZone.getDefault().getID());
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
//    	 System.out.println(sdf.format(new Date()));
//    	 System.out.println(distance(32.9697, -96.80322, 29.46786, -98.53506, "M") + " Miles\n");
// 		System.out.println(distance(32.9697, -96.80322, 29.46786, -98.53506, "K") + " Kilometers\n");
// 		System.out.println(distance(32.9697, -96.80322, 29.46786, -98.53506, "N") + " Nautical Miles\n");
        Calendar cal = Calendar.getInstance();
//    	 cal.setTimeInMillis(1633250819813L);
//    	 cal.add(Calendar.MONTH, 12);
//    	 cal.add(Calendar.MONTH, -8);
        cal.add(Calendar.DATE, -30);
        System.out.println(cal.getTimeInMillis());
        cal.add(Calendar.DATE, 44);
        System.out.println(cal.getTimeInMillis());

    }

    private static double distance(double lat1, double lon1, double lat2, double lon2, String unit) {
        if ((lat1 == lat2) && (lon1 == lon2)) {
            return 0;
        } else {
            double theta = lon1 - lon2;
            double dist = Math.sin(Math.toRadians(lat1)) * Math.sin(Math.toRadians(lat2)) + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) * Math.cos(Math.toRadians(theta));
            dist = Math.acos(dist);
            dist = Math.toDegrees(dist);
            dist = dist * 60 * 1.1515;
            if (unit == "K") {
                dist = dist * 1.609344;
            } else if (unit == "N") {
                dist = dist * 0.8684;
            }
            return (double) Math.round(dist * 100) / 100;
        }
    }

    public static String getRequestParam(String key) {
        try {
            FacesContext.getCurrentInstance().getExternalContext().setRequestCharacterEncoding("UTF-8");
            return FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(key);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public static List<Integer> createPageList(int listSize, int pageSize, int viewPage, int numberOfPage, int pageNeedLoadMore, int pagePreCurrent, int loadMorePage) {
        System.out.println("@@@@ Begin createPageList, listSize = " + listSize + ", viewPage = " + viewPage + " pageSize = " + pageSize + ", numberOfPage = " + numberOfPage + ", pageNeedLoadMore = " + pageNeedLoadMore + ", pagePreCurrent = " + pagePreCurrent);
        List<Integer> pageList = new ArrayList<>();
        try {

            int mod = listSize % pageSize;
            int pages = listSize / pageSize;

            if (viewPage < pageNeedLoadMore) {
                for (int i = 1; i <= pages; i++) {
                    pageList.add(i);
                }
            } else {
//                if(mod == 0 && listSize < (pageSize * loadMorePage)) {
//                    for (int i = (viewPage - pagePreCurrent); i <= (viewPage+pages) ; i++) {
//                        pageList.add(i);
//                    }
//                } else {
//                    for (int i = (viewPage - pagePreCurrent); i <= (viewPage + pages); i++) {
//                        pageList.add(i);
//                    }
//                }
                for (int i = (viewPage - pagePreCurrent); i <= (viewPage + pages); i++) {
                    pageList.add(i);
                }
            }
            //System.out.println("mod = " + mod + ", pages = " + pages);
            if (mod > 0) {
                if (pageList.isEmpty()) {
                    pageList.add(1);
                } else if (!pageList.isEmpty()) {
                    pageList.add(pageList.get(pageList.size() - 1) + 1);
                }
            }
            System.out.println("pageList 1 = " + pageList);
            if (viewPage >= pageNeedLoadMore && pageList.size() < numberOfPage) {
                if (pageList.isEmpty()) {
                    pageList.add(viewPage);
                    for (int i = 1; i < numberOfPage; i++) {
                        if ((pageList.get(0) - 1) > 0) {
                            pageList.add(0, pageList.get(0) - 1);
                        }
                    }
                } else {
                    int count = pageList.size();
                    for (int i = 1; i <= (numberOfPage - count); i++) {
                        if ((pageList.get(0) - 1) > 0) {
                            pageList.add(0, pageList.get(0) - 1);
                        }
                    }
                }
            }
            System.out.println("pageList 2 = " + pageList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pageList;

    }

    public static String encodeDecode(String value, String charset, boolean encode) {
        String result = null;
        try {
            if (encode) {
                result = URLEncoder.encode(value, charset);
            } else {
                result = URLDecoder.decode(value, charset);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public static void zipMultipleFiles(File[] files, String pathZipFile) {
        try {
            final FileOutputStream fos = new FileOutputStream(pathZipFile);
            ZipOutputStream zipOut = new ZipOutputStream(fos);

            for (File f : files) {
                FileInputStream fis = new FileInputStream(f);
                ZipEntry zipEntry = new ZipEntry(f.getName());
                zipOut.putNextEntry(zipEntry);

                byte[] bytes = new byte[1024];
                int length;
                while ((length = fis.read(bytes)) >= 0) {
                    zipOut.write(bytes, 0, length);
                }
                fis.close();
            }

            zipOut.close();
            fos.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static String toUnsigned(String input) {
        if (input == null) {
            return null;
        }

        // Bước 1: Loại bỏ dấu tiếng Việt
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        String noDiacritics = normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

        // Bước 2: Chuyển thường
        String lower = noDiacritics.toLowerCase();

        // Bước 3: Loại bỏ ký tự đặc biệt, chỉ giữ chữ cái, số, và khoảng trắng
        String alphanum = lower.replaceAll("[^a-z0-9\\s]", "");

        // Bước 4: Rút gọn khoảng trắng dư thừa
        return alphanum.trim().replaceAll("\\s+", " ");
    }

}
