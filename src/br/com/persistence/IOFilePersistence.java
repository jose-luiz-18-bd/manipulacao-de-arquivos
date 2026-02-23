package br.com.persistence;

import java.io.*;
import java.util.ArrayList;
import java.util.stream.Stream;

public class IOFilePersistence implements FilePersistence {

    private final String currentDir = System.getProperty("user.dir");

    private final String storedDir = File.separator + "managedFiles" + File.separator + "IO" + File.separator;

    private final String fileName;

    public IOFilePersistence(String fileName) throws IOException {
        this.fileName = fileName;
        var file = new File(currentDir + storedDir);
        if (!file.exists() && !file.mkdirs()) throw new IOException("Cannot create directory");

        // clearFile(); // Removido para não apagar o arquivo a cada instância, ou mantido se for o desejo do usuário. 
        // No contexto de persistência, normalmente queremos manter os dados.
    }
    /// /////////////////////////////////////////////DO CURSO////////////////////////////////////////////////////////
    @Override
    public String write(String data) {
        try (
                var fileWriter = new FileWriter(currentDir + storedDir + fileName, true);
                var bufferedWrite = new BufferedWriter(fileWriter);
                var printWriter = new PrintWriter(bufferedWrite);
        ) {
            printWriter.println(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }
    /// ////////////////////////////////////////////DO CURSO////////////////////////////////////////////////////////////
    @Override
    public boolean remove(String sentence) {
        var contentlist = toListStrings();
        if(contentlist.stream().noneMatch(c -> c.contains(sentence))) return false;

        clearFile();
        contentlist.stream()
                .filter(c -> !c.contains(sentence))
                .forEach(this::write);
        return true;
   }

    /// ////////////////////////////////////////////IA GENERATOR////////////////////////////////////////////////////////
//    @Override
//    public boolean remove(String sentence) {
//        var content = new StringBuilder();
//        boolean found = false;
//        try (var reader = new BufferedReader(new FileReader(currentDir + storedDir + fileName))) {
//            String line;
//            while ((line = reader.readLine()) != null) {
//                if (!line.contains(sentence)) {
//                    content.append(line).append(System.lineSeparator());
//                } else {
//                    found = true;
//                }
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//            return false;
//        }
//
//        if (found) {
//            try (var writer = new FileWriter(currentDir + storedDir + fileName)) {
//                writer.write(content.toString());
//            } catch (IOException e) {
//                e.printStackTrace();
//                return false;
//            }
//        }
//        return found;
//    }

   /// ////////////////////////////////////////////IA GENERATOR/////////////////////////////////////////////////////////
//    @Override
//    public String replace(String oldContent, String newContent) {
//        var content = new StringBuilder();
//        boolean found = false;
//        try (var reader = new BufferedReader(new FileReader(currentDir + storedDir + fileName))) {
//            String line;
//            while ((line = reader.readLine()) != null) {
//                if (line.contains(oldContent)) {
//                    content.append(line.replace(oldContent, newContent)).append(System.lineSeparator());
//                    found = true;
//                } else {
//                    content.append(line).append(System.lineSeparator());
//                }
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        if (found) {
//            try (var writer = new FileWriter(currentDir + storedDir + fileName)) {
//                writer.write(content.toString());
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//        return found ? newContent : "";
//    }

   /// /////////////////////////////////////////DO CURSO////////////////////////////////////////////////////////////////
   @Override
   public String replace(String oldContent, String newContent) {
       var contentList = toListStrings();
       if(contentList.stream().noneMatch(c -> c.contains(oldContent))) return "";

       clearFile();
       contentList.stream()
               .map(c -> c.replace(oldContent, newContent))
               .forEach(this::write);
       return newContent;
   }


    /// //////////////////////////////////////////////IA GENERATOR//////////////////////////////////////////////////////
    @Override
    public String findAll() {
        var content = new StringBuilder();
        File file = new File(currentDir + storedDir + fileName);
        if (!file.exists()) return "";

        try (var reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content.toString();
    }
    /// ///////////////////////////////////////////////DO CURSO/////////////////////////////////////////////////////////
//    @Override
//    public String findBy(String sentence) {
//        String found = "";
//        try (var reader = new BufferedReader(new FileReader(currentDir + storedDir + fileName))) {
//            String line = reader.readLine();
//            while (line != null) {
//                if ((line.contains(sentence))) {
//                    found = line;
//                    break;
//                }
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        return found;
//    }

    /// /////////////////////////////////////////////IA GENERATOR///////////////////////////////////////////////////////
    @Override
    public String findBy(String sentence) {
        String found = "";
        try (var reader = new BufferedReader(new FileReader(currentDir + storedDir + fileName))) {
            while ((found = reader.readLine()) != null) {
                if (found.contains(sentence)) {
                    return found;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return found;
    }
    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private ArrayList<String> toListStrings() {
        var content = findAll();
        return new ArrayList<>(Stream.of(content.split(System.lineSeparator())).toList());
    }

    private void clearFile() {
        try (OutputStream outputStream = new FileOutputStream(currentDir + storedDir + fileName)) {
            System.out.printf("Initializing resources: %s \n", currentDir + storedDir + fileName);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
