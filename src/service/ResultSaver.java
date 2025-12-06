package service;

import model.Exam;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Saves exam results to CSV file.
 */
public class ResultSaver {
    private static final String RESULTS_FILE = "results.csv";
    
    /**
     * Saves exam results to CSV file.
     */
    public static void saveResult(Exam exam) throws IOException {
        File file = new File(RESULTS_FILE);
        boolean isNewFile = !file.exists();
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RESULTS_FILE, true))) {
            // Write header if new file
            if (isNewFile) {
                writer.write("Candidate Name,Date,Time,Total Questions,Correct Answers,Score,Total Marks,Percentage,Time Taken (seconds)");
                writer.newLine();
            }
            
            // Write result
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
            Date now = new Date();
            
            writer.write(String.format("%s,%s,%s,%d,%d,%d,%d,%.2f,%d",
                exam.getCandidateName(),
                dateFormat.format(now),
                timeFormat.format(now),
                exam.getQuestions().size(),
                exam.getCorrectAnswersCount(),
                exam.calculateScore(),
                exam.getTotalMarks(),
                exam.getPercentage(),
                exam.getTimeTaken()
            ));
            writer.newLine();
        }
    }
}
