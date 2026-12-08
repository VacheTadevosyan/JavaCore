package homeworks.fileAnalyzer;

import java.io.*;

public class FileAnalyzer {

    public String readFile(String path) throws IOException {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String text = "";
            String line = "";
            while ((line = bufferedReader.readLine()) != null) {
                text += line + " \n";
            }
            return text;
        } catch (IOException e) {
            return e.toString();
        }
    }

    public int countWords(String path) throws IOException {
        int count = 0;

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                String[] words = line.trim().split("\\s+");

                if (!line.trim().isEmpty()) {
                    count += words.length;
                }
            }

            return count;
        }
    }

    // Հաշվել ֆայլում բոլոր սիմվոլների քանակը՝
    // ներառյալ բացատները և տողադարձերը։
    public int countCharacters(String path) throws IOException {
        int count = 0;

        try (BufferedReader bufferedReader =
                     new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                count += line.length();
            }

        }

        return count;
    }

    // Հաշվել ֆայլում տողերի քանակը։
    public int countLines(String path) throws IOException {
        int count = 0;

        try (BufferedReader bufferedReader =
                     new BufferedReader(new FileReader(path))) {

            while (bufferedReader.readLine() != null) {
                count++;
            }
        }

        return count;
    }

    public int countWordOccurrences(String path, String word) throws IOException {
        int count = 0;

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                String[] words = line.trim().split("\\s+");
                for (String currentWord : words) {
                    if (currentWord.equalsIgnoreCase(word)) {
                        count++;
                    }
                }
            }
            return count;
        }
    }

    public String findLongestWord(String path) throws IOException {
        int count = 0;

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {

            String line;
            String word = "";
            while ((line = bufferedReader.readLine()) != null) {
                String[] words = line.trim().split("\\s+");
                for (String currentWord : words) {
                    if (currentWord.length() > count) {
                        count = currentWord.length();
                        word = currentWord;
                    }
                }
            }
            return word;
        }
    }

    public int countCharacter(String path, char c) throws IOException {
        int count = 0;
        int currentChar;

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            while ((currentChar = bufferedReader.read()) != -1) {
                if (currentChar == c) {
                    count++;
                }
            }
        }

        return count;
    }

    public String findLongestLine(String path) throws IOException {

        int maxLength = 0;
        String longestLine = "";

        try (BufferedReader bufferedReader =
                     new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                if (line.length() > maxLength) {
                    maxLength = line.length();
                    longestLine = line;
                }
            }
        }

        return longestLine;
    }

    public int countSentences(String path) throws IOException {
        int count = 0;
        boolean previousWasEnd = false;

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int currentChar;
            while ((currentChar = bufferedReader.read()) != -1) {
                boolean isEnd = currentChar == '.' || currentChar == '!' || currentChar == '?';
                if (isEnd && !previousWasEnd) {
                    count++;
                }
                previousWasEnd = isEnd;
            }
        }

        return count;
    }

    public String replaceWord(String path, String oldWord, String newWord) throws IOException {
        StringBuilder result = new StringBuilder();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                result.append(replaceWordInLine(line, oldWord, newWord)).append("\n");
            }
        }

        return result.toString();
    }


    private String replaceWordInLine(String line, String oldWord, String newWord) {
        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < line.length()) {
            if (Character.isLetterOrDigit(line.charAt(i))) {
                int start = i;
                while (i < line.length() && Character.isLetterOrDigit(line.charAt(i))) {
                    i++;
                }
                String word = line.substring(start, i);
                result.append(word.equals(oldWord) ? newWord : word);
            } else {
                result.append(line.charAt(i));
                i++;
            }
        }

        return result.toString();
    }

    public void writeAnalysisToFile(String path, String outputPath) throws IOException {
        int words = countWords(path);
        int characters = countCharacters(path);
        int lines = countLines(path);
        String longestWord = findLongestWord(path);
        String longestLine = findLongestLine(path);

        File outputFile = new File(outputPath);
        if (!outputFile.exists()) {
            outputFile.createNewFile();
        }

        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(outputFile))) {
            bufferedWriter.write("File Analysis Report");
            bufferedWriter.newLine();
            bufferedWriter.newLine();
            bufferedWriter.write("Total words: " + words);
            bufferedWriter.newLine();
            bufferedWriter.write("Total characters: " + characters);
            bufferedWriter.newLine();
            bufferedWriter.write("Total lines: " + lines);
            bufferedWriter.newLine();
            bufferedWriter.write("Longest word: " + longestWord);
            bufferedWriter.newLine();
            bufferedWriter.write("Longest line: " + longestLine);
            bufferedWriter.newLine();
        }
    }

}
