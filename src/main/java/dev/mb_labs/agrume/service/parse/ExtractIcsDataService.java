package dev.mb_labs.agrume.service.parse;


import dev.mb_labs.agrume.service.parse.ics_data.DescriptionData;
import dev.mb_labs.agrume.service.parse.ics_data.IcsData;
import dev.mb_labs.agrume.service.parse.ics_files_handler.IcsFilesHandler;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.util.*;

@Service
public class ExtractIcsDataService {

    public ExtractIcsDataService() {
    }

    public ArrayList<String> extractIcs(IcsFilesHandler icsFilesHandler) throws IOException {

        ArrayList<String> result = new ArrayList<>();

        boolean inBlock = false;
        StringBuilder currentBlock = new StringBuilder();

        for (String line : Files.readAllLines(icsFilesHandler.getPath())) {
            if (line.startsWith("CREATED")) {
                inBlock = true;
                currentBlock.setLength(0); // reset
            }
            if (inBlock) {
                currentBlock.append(line).append(System.lineSeparator());
            }
            if (inBlock && line.startsWith("UID")) {
                result.add(normalizeIcsBlock(currentBlock.toString().trim()));
                inBlock = false;
            }
        }
        return result;
    }

    public Set<IcsData> findData(List<String> icsExtrait){
        Set<IcsData> icsDataSet = new HashSet<>();
        for (String str:icsExtrait){
            IcsData tmpIcsData = new IcsData();
            String[] tabString = str.split("\\r?\\n");
            for (String subString : tabString){
                setElement(tmpIcsData,subString);
            }
            icsDataSet.add(tmpIcsData);
        }
        return icsDataSet;
    }

    //
    private void setElement(IcsData icsData, String linesOfBlocks){
        //ics_data icsData = new ics_data();
        if (linesOfBlocks.startsWith("DTSTART:")){
            String[] subString = linesOfBlocks.split(":",2);
            icsData.setStart(subString[1]);
        }
        if (linesOfBlocks.startsWith("DTEND:")){
            String[] subString = linesOfBlocks.split(":",2);
            icsData.setEnd(subString[1]);
        }
        if (linesOfBlocks.startsWith("SUMMARY:")){
            String[] subString = linesOfBlocks.split(":",2);
            icsData.setCodeUE(subString[1]);
        }
        if (linesOfBlocks.startsWith("LOCATION")){
            String[] subString = linesOfBlocks.split(":",2);
            icsData.setLocation(subString[1]);
        }
        if (linesOfBlocks.startsWith("DESCRIPTION")) {
            String[] subString = linesOfBlocks.split(":",2);
            icsData.setDescription(new DescriptionData(subString[1]));
        }
    }

    private static String normalizeIcsBlock(String rawBlock) {
        return rawBlock
                .replaceAll("\\r?\\n[ \\t]+", "")
                .replace("\r\n", "\n");
    }





}
