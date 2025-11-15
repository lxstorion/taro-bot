package com.tensei.taro_bot.handler.command.impl;

import com.tensei.taro_bot.handler.command.CommandHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
@RequiredArgsConstructor
public class StartCommandHandler implements CommandHandler {

    private final ResourceLoader resourceLoader;

    @Override
    public List<PartialBotApiMethod<?>> handle(Update update) {

        String message = loadStartMessage();
        InputFile image;

        try {
            image = loadStartImage();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        SendPhoto sendPhoto = SendPhoto.builder()
                .chatId(update.getMessage().getChatId())
                .photo(image)
                .caption(message)
                .build();

        return List.of(sendPhoto);

    }

    @Override
    public String getSupportedCommand() {
        return "/start";
    }

    private String loadStartMessage() {
        ClassPathResource messageResource = new ClassPathResource("messages/start.txt");

        String message = null;

        try (InputStream is = messageResource.getInputStream()) {

            message = new String(is.readAllBytes(), StandardCharsets.UTF_8);

        } catch (IOException e) {

        }

        return message;
    }

    private InputFile loadStartImage() throws IOException {
        ClassPathResource resource = new ClassPathResource("img/start.jpg");

        return new InputFile(resource.getInputStream(), resource.getFilename());
    }
}
