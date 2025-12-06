package service;

import model.Question;
import model.MCQQuestion;
import model.TrueFalseQuestion;
import exception.QuestionLoadException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads questions from JSON file with exception handling.
 */
public class QuestionLoader {
    
    /**
     * Loads questions from a JSON file.
     * Simple JSON parser to avoid external dependencies.
     */
    public static List<Question> loadFromJSON(String filename) throws QuestionLoadException {
        List<Question> questions = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line.trim());
            }
            
            questions = parseJSON(json.toString());
            
            if (questions.isEmpty()) {
                throw new QuestionLoadException("No valid questions found in file: " + filename);
            }
            
        } catch (IOException e) {
            throw new QuestionLoadException("Failed to read questions file: " + filename + 
                ". Please ensure the file exists and is readable.", e);
        } catch (Exception e) {
            throw new QuestionLoadException("Failed to parse questions file: " + filename + 
                ". Please check the file format.", e);
        }
        
        return questions;
    }
    
    private static List<Question> parseJSON(String json) throws QuestionLoadException {
        List<Question> questions = new ArrayList<>();
        
        // Remove outer brackets
        json = json.trim();
        if (!json.startsWith("[") || !json.endsWith("]")) {
            throw new QuestionLoadException("Invalid JSON format: must be an array");
        }
        
        json = json.substring(1, json.length() - 1).trim();
        
        // Split by objects
        List<String> objects = splitJSONObjects(json);
        
        for (String obj : objects) {
            try {
                Question q = parseQuestion(obj);
                questions.add(q);
            } catch (Exception e) {
                System.err.println("Warning: Skipping invalid question: " + e.getMessage());
            }
        }
        
        return questions;
    }
    
    private static List<String> splitJSONObjects(String json) {
        List<String> objects = new ArrayList<>();
        int braceCount = 0;
        int start = -1;
        
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '{') {
                if (braceCount == 0) start = i;
                braceCount++;
            } else if (c == '}') {
                braceCount--;
                if (braceCount == 0 && start != -1) {
                    objects.add(json.substring(start, i + 1));
                    start = -1;
                }
            }
        }
        
        return objects;
    }
    
    private static Question parseQuestion(String obj) throws Exception {
        String type = extractValue(obj, "type");
        String id = extractValue(obj, "id");
        String text = extractValue(obj, "text");
        int marks = Integer.parseInt(extractValue(obj, "marks", "1"));
        
        if ("MCQ".equals(type)) {
            List<String> options = extractArray(obj, "options");
            int correct = Integer.parseInt(extractValue(obj, "correct"));
            return new MCQQuestion(id, text, marks, options, correct);
        } else if ("TF".equals(type)) {
            boolean correct = Boolean.parseBoolean(extractValue(obj, "correct"));
            return new TrueFalseQuestion(id, text, marks, correct);
        } else {
            throw new Exception("Unknown question type: " + type);
        }
    }
    
    private static String extractValue(String json, String key) throws Exception {
        return extractValue(json, key, null);
    }
    
    private static String extractValue(String json, String key, String defaultValue) throws Exception {
        String pattern = "\"" + key + "\"";
        int keyIndex = json.indexOf(pattern);
        if (keyIndex == -1) {
            if (defaultValue != null) return defaultValue;
            throw new Exception("Missing key: " + key);
        }
        
        int colonIndex = json.indexOf(":", keyIndex);
        int valueStart = colonIndex + 1;
        
        // Skip whitespace
        while (valueStart < json.length() && Character.isWhitespace(json.charAt(valueStart))) {
            valueStart++;
        }
        
        if (json.charAt(valueStart) == '"') {
            // String value
            valueStart++;
            int valueEnd = json.indexOf('"', valueStart);
            return json.substring(valueStart, valueEnd);
        } else if (json.charAt(valueStart) == '[') {
            // Array - skip for now
            return "";
        } else {
            // Number or boolean
            int valueEnd = valueStart;
            while (valueEnd < json.length() && 
                   json.charAt(valueEnd) != ',' && 
                   json.charAt(valueEnd) != '}') {
                valueEnd++;
            }
            return json.substring(valueStart, valueEnd).trim();
        }
    }
    
    private static List<String> extractArray(String json, String key) throws Exception {
        List<String> result = new ArrayList<>();
        String pattern = "\"" + key + "\"";
        int keyIndex = json.indexOf(pattern);
        if (keyIndex == -1) {
            throw new Exception("Missing key: " + key);
        }
        
        int colonIndex = json.indexOf(":", keyIndex);
        int arrayStart = json.indexOf("[", colonIndex);
        int arrayEnd = json.indexOf("]", arrayStart);
        
        String arrayContent = json.substring(arrayStart + 1, arrayEnd);
        String[] items = arrayContent.split(",");
        
        for (String item : items) {
            item = item.trim();
            if (item.startsWith("\"") && item.endsWith("\"")) {
                result.add(item.substring(1, item.length() - 1));
            }
        }
        
        return result;
    }
}
