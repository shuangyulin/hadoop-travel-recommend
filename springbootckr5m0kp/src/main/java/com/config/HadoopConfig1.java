package com.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.springframework.stereotype.Component;

import java.io.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

/**
 * Hadoop 配置类，用于管理 Hadoop 文件系统相关的配置和操作。
 */
@Component
public class HadoopConfig1 implements Serializable {
    private static final String nameNode = "hdfs://localhost:9000";

    /**
     * 获取HDFS文件系统实例。
     *
     * @return HDFS文件系统实例
     * @throws Exception 如果无法获取文件系统实例
     */
    public static FileSystem getFileSystem() throws Exception {
        Configuration conf = new Configuration();
        conf.set("fs.defaultFS", nameNode);
        return FileSystem.get(new URI(nameNode), conf);
    }

    /**
     * 将数据列表写入本地文件系统。
     *
     * @param list 要写入的数据列表。
     * @throws IOException 如果写入过程中发生 I/O 错误。
     */
    public static void writeLocal(List<?> list, String... fileNames) throws IOException {
        if (list != null && !list.isEmpty()) {
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT); // 可选，用于格式化输出
            String localJsonFilePath = System.getProperty("user.dir") + "/" + String.join("_", fileNames) + ".json";
            Files.deleteIfExists(Paths.get(localJsonFilePath));

            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(localJsonFilePath), StandardCharsets.UTF_8))) {
                String jsonContent = mapper.writeValueAsString(list);
                writer.write(jsonContent);
            }
        }
    }

    /**
     * 将数据列表上传到 HDFS。
     *
     * @param list 要上传的数据列表。
     * @throws IOException 如果上传过程中发生 I/O 错误。
     */
    public static void uploadHdfs(List<?> list, String... paths) throws Exception {
        FileSystem fs = getFileSystem();
        Path outputPath = new Path("/output/value/" + String.join("/", paths)+".json");

        try {
            if (fs.exists(outputPath)) {
                fs.delete(outputPath, true); // 如果文件存在，则删除
            }

            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(fs.create(outputPath)))) {
                for (Object item : list) {
                    String line = convertToLine(item);
                    writer.write(line);
                    writer.newLine();
                }
            }
        } finally {
            fs.close(); // 确保文件系统资源被释放
        }
    }

    /**
     * 将对象转换为字符串行。
     *
     * @param item 对象，可以是 Map 或 List。
     * @return 转换后的字符串行。
     */
    private static String convertToLine(Object item) {
        if (item instanceof Map) {
            return convertMapToLine((Map<String, Object>) item);
        } else if (item instanceof List) {
            return convertListToLine((List<?>) item);
        }
        throw new IllegalArgumentException("不支持的列表项类型: " + item.getClass());
    }

    /**
     * 将 Map 对象转换为字符串行。
     *
     * @param map Map 对象。
     * @return 转换后的字符串行。
     */
    private static String convertMapToLine(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append(entry.getKey()).append("=").append(entry.getValue()).append(",");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1); // 移除最后一个逗号
        }
        return sb.toString();
    }

    /**
     * 将 List 对象转换为字符串行。
     *
     * @param list List 对象。
     * @return 转换后的字符串行。
     */
    private static String convertListToLine(List<?> list) {
        StringBuilder sb = new StringBuilder();
        for (Object item : list) {
            if (item instanceof Map) {
                sb.append(convertMapToLine((Map<String, Object>) item)).append("\n");
            } else {
                throw new IllegalArgumentException("列表中不支持的项类型: " + item.getClass());
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1); // 移除最后一个换行符
        }
        return sb.toString();
    }
}
