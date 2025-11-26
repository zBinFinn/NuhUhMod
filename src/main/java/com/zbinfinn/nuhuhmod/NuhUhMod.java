package com.zbinfinn.nuhuhmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class NuhUhMod implements ClientModInitializer {
    public static final Set<String> BAD_WORDS = new HashSet<>();
    private static final Logger log = LogManager.getLogger(NuhUhMod.class);

    @Override
    public void onInitializeClient() {
        File file = new File(FabricLoader.getInstance().getConfigDir() + "/nuhuhmod/", "bad_words.txt");
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
                log.info("Created new bad_words.txt file at {}", file.getAbsolutePath());
            } catch (IOException e) {
                log.fatal("Could not create file {}", file.getAbsolutePath(), e);
            }
        }

        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            bufferedReader.lines().forEach(line -> {
                String[] words = line.split(",");
                BAD_WORDS.addAll(Arrays.asList(words));
            });
        } catch (FileNotFoundException e) {
            log.fatal("Could not open file {}", file.getAbsolutePath(), e);
        }
    }
}
