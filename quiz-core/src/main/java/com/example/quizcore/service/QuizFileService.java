package quizcore.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class QuizFileService {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static void saveQuiz(Object quiz, String filePath) throws Exception {
        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(new File(filePath), quiz);
    }

    public static <T> T loadQuiz(String filePath, Class<T> clazz) throws Exception {
        return mapper.readValue(new File(filePath), clazz);
    }
}
