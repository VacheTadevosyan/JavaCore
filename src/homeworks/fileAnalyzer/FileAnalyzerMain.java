package homeworks.fileAnalyzer;

import java.io.FileNotFoundException;
import java.io.IOException;

public class FileAnalyzerMain {

    private static final String PATH = "/Users/dev/IdeaProjects/JavaCore/src/homeworks/fileAnalyzer/sample.txt";
    private static final String OUTPUT_PATH = "/Users/dev/IdeaProjects/JavaCore/src/homeworks/fileAnalyzer/analysis_report.txt";

    public static void main(String[] args) {

        FileAnalyzer fileAnalyzer = new FileAnalyzer();

        try {
            System.out.println(fileAnalyzer.readFile(PATH));
            System.out.println("File words count is " + fileAnalyzer.countWords(PATH));
            System.out.println("File characters count is " + fileAnalyzer.countCharacters(PATH));
            System.out.println("File lines count is " + fileAnalyzer.countLines(PATH));
            System.out.println("File has that word " + fileAnalyzer.countWordOccurrences(PATH, "java") + " times");
            System.out.println("File longest word is " + fileAnalyzer.findLongestWord(PATH));
            System.out.println("File has that character " + fileAnalyzer.countCharacter(PATH, 'a') + " times");
            System.out.println("File longest line is '" + fileAnalyzer.findLongestLine(PATH) + "'");
            System.out.println("File sentences count is " + fileAnalyzer.countSentences(PATH));
            System.out.println("Text after replacing 'Java' with 'Python':");
            System.out.println(fileAnalyzer.replaceWord(PATH, "Java", "Python"));
            fileAnalyzer.writeAnalysisToFile(PATH, OUTPUT_PATH);
            System.out.println("Analysis report written to " + OUTPUT_PATH);
        } catch (FileNotFoundException e) {
            System.out.println("Error: file not found: " + PATH);
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }
}
