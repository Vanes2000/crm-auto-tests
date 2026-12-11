package crm.utils;

import lombok.Getter;

@Getter
public enum TestFile {

    JPG("file.jpg"),
    JPG1("file2.jpg"),
    TXT("file.txt"),
    PDF("file.pdf"),
    XLSX("file.xlsx"),
    XLS("file.xls"),
    DOCX("file.docx"),
    DOC("file.doc"),
    CSV("file.csv");

    private final String fileName;

    private static final String BASE_URL = "TestFile/";

    TestFile(String fileName) {
        this.fileName = BASE_URL + fileName;
    }

}
