package com.example.rag_system.document;

import java.util.regex.Pattern;

public class LegalStructureParser {
    // Điều 15. Quyền nhân thân
    static final Pattern DIEU = Pattern.compile(
            "^Điều\\s+(\\d+)\\.?\\s*(.*)$", Pattern.MULTILINE);

    // 1. Nội dung khoản...
    static final Pattern KHOAN = Pattern.compile(
            "^(\\d+)\\.\\s+", Pattern.MULTILINE);

    // a) Nội dung điểm...
    static final Pattern DIEM = Pattern.compile(
            "^([a-zđ])\\)\\s+", Pattern.MULTILINE);

    // Chương III
    static final Pattern CHUONG = Pattern.compile(
            "^Chương\\s+([IVXLCDM]+)\\s*(.*)$", Pattern.MULTILINE);

    // Mục 2
    static final Pattern MUC = Pattern.compile(
            "^Mục\\s+(\\d+)\\s*(.*)$", Pattern.MULTILINE);
}
