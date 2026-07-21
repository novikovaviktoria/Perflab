import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.util.*;

// Не забудьте подключить библиотеку org.json
public class Task3 {

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Ошибка: нужно передать 3 пути к файлам!");
            return;
        }

        String valuesPath = args[0];
        String testsPath = args[1];
        String reportPath = args[2];

        String valuesJsonStr = readFile(valuesPath);
        String testsJsonStr = readFile(testsPath);

        if (valuesJsonStr.isEmpty() || testsJsonStr.isEmpty()) {
            System.out.println("Не удалось прочитать файлы. Проверьте содержание.");
            return;
        }

        // строки в JSON объекты
        JSONObject valuesObj = new JSONObject(valuesJsonStr);
        JSONObject testsObj = new JSONObject(testsJsonStr);

        // 3. словарь для быстрого поиска значения по id
        HashMap<Integer, String> valuesMap = new HashMap<Integer, String>();
        JSONArray valuesArray = valuesObj.getJSONArray("values");

        for (int i = 0; i < valuesArray.length(); i++) {
            JSONObject item = valuesArray.getJSONObject(i);
            int id = item.getInt("id");
            String value = item.getString("value");
            valuesMap.put(id, value);
        }

        JSONArray testsArray = testsObj.getJSONArray("tests");
        fillValuesRecursively(testsArray, valuesMap);

        try {
            FileWriter writer = new FileWriter(reportPath);
            writer.write(testsObj.toString(4));
            writer.close();
            System.out.println("Успех! Отчет сохранен в " + reportPath);
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла " + e.getMessage());
        }
    }

    public static void fillValuesRecursively(JSONArray array, HashMap<Integer, String> map) {
        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);

            if (obj.has("id")) {
                int id = obj.getInt("id");
                if (map.containsKey(id)) {
                    obj.put("value", map.get(id));
                }
            }

            JSONArray keys = obj.names();
            if (keys != null) {
                for (int j = 0; j < keys.length(); j++) {
                    String key = keys.getString(j);
                    Object innerValue = obj.get(key);

                    if (innerValue instanceof JSONArray) {
                        fillValuesRecursively((JSONArray) innerValue, map);
                    }
                }
            }
        }
    }

    public static String readFile(String path) {
        String result = "";
        try {
            File file = new File(path);
            Scanner scanner = new Scanner(file);
            scanner.useDelimiter("\\Z");
            if (scanner.hasNext()) {
                result = scanner.next();
            }
            scanner.close();
        } catch (Exception e) {
            System.out.println("Ошибка чтения файла " + path + e.getMessage());
        }
        return result;
    }
}